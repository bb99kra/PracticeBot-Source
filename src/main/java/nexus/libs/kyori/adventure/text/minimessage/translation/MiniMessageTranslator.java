package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.TranslationArgument;
import nexus.libs.kyori.adventure.text.TranslationArgumentLike;
import nexus.libs.kyori.adventure.text.VirtualComponent;
import nexus.libs.kyori.adventure.text.VirtualComponentRenderer;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$Builder;
import nexus.libs.kyori.adventure.translation.Translator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class MiniMessageTranslator implements Translator {
   private final MiniMessage miniMessage;

   public MiniMessageTranslator() {
      this(MiniMessage.miniMessage());
   }

   public MiniMessageTranslator(@NotNull MiniMessage var1) {
      this.miniMessage = Objects.requireNonNull(var1, "miniMessage");
   }

   @Nullable
   protected abstract String getMiniMessageString(@NotNull String var1, @NotNull Locale var2);

   @Nullable
   @Override
   public final MessageFormat translate(@NotNull String var1, @NotNull Locale var2) {
      return null;
   }

   @Nullable
   @Override
   public final Component translate(@NotNull TranslatableComponent var1, @NotNull Locale var2) {
      String var3 = this.getMiniMessageString(var1.key(), var2);
      if (var3 == null) {
         return null;
      } else {
         Object var5 = new LocalePointered(var2);
         List var6 = var1.arguments();
         Component var4;
         if (var6.isEmpty()) {
            var4 = this.miniMessage.deserialize(var3, (Pointered)var5);
         } else {
            TagResolver$Builder var7 = TagResolver.builder();
            ArrayList var8 = new ArrayList(var6.size());
            boolean var9 = false;

            for (TranslationArgument var11 : var6) {
               Object var12 = var11.value();
               if (var12 instanceof VirtualComponent) {
                  VirtualComponentRenderer var13 = ((VirtualComponent)var12).renderer();
                  if (var13 instanceof MiniMessageTranslatorTarget) {
                     if (var9) {
                        throw new IllegalArgumentException("Multiple Argument.target() translation arguments have been set!");
                     }

                     var5 = ((MiniMessageTranslatorTarget)var13).pointered();
                     var9 = true;
                     continue;
                  }

                  if (var13 instanceof MiniMessageTranslatorArgument) {
                     MiniMessageTranslatorArgument var14 = (MiniMessageTranslatorArgument)var13;
                     Object var15 = var14.data();
                     if (var15 instanceof TranslationArgumentLike) {
                        Tag var18 = Tag.selfClosingInserting((TranslationArgumentLike)var15);
                        var7.tag(var14.name(), var18);
                        var8.add(var18);
                        continue;
                     }

                     if (var15 instanceof Tag) {
                        Tag var16 = (Tag)var15;
                        var7.tag(var14.name(), var16);
                        var8.add(var16);
                        continue;
                     }

                     if (!(var15 instanceof TagResolver)) {
                        throw new IllegalArgumentException("Unknown translator argument type: " + var15.getClass());
                     }

                     var7.resolvers((TagResolver)var15);
                  }
               }

               var8.add(Tag.selfClosingInserting(var11));
            }

            var4 = this.miniMessage.deserialize(var3, (Pointered)var5, new ArgumentTag(var8, var7.build()));
         }

         Style var17 = var1.style();
         if (!var17.isEmpty()) {
            var4 = var4.applyFallbackStyle(var17);
         }

         return var4.append(var1.children());
      }
   }
}
