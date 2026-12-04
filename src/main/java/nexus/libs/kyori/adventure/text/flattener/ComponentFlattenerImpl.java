package nexus.libs.kyori.adventure.text.flattener;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.KeybindComponent;
import nexus.libs.kyori.adventure.text.ObjectComponent;
import nexus.libs.kyori.adventure.text.ScoreComponent;
import nexus.libs.kyori.adventure.text.SelectorComponent;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;
import nexus.libs.kyori.adventure.text.object.SpriteObjectContents;
import nexus.libs.kyori.adventure.util.InheritanceAwareMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ComponentFlattenerImpl implements ComponentFlattener {
   static final ComponentFlattener BASIC = new ComponentFlattenerImpl$BuilderImpl()
      .mapper(KeybindComponent.class, var0 -> var0.keybind())
      .mapper(ScoreComponent.class, var0 -> {
         String var1 = var0.value();
         return var1 != null ? var1 : "";
      })
      .mapper(SelectorComponent.class, SelectorComponent::pattern)
      .mapper(TextComponent.class, TextComponent::content)
      .mapper(TranslatableComponent.class, var0 -> {
         String var1 = var0.fallback();
         return var1 != null ? var1 : var0.key();
      })
      .mapper(ObjectComponent.class, var0 -> {
         ObjectContents var1 = var0.contents();
         if (var1 instanceof SpriteObjectContents) {
            SpriteObjectContents var4 = (SpriteObjectContents)var1;
            Key var3 = var4.atlas();
            return "[" + var4.sprite().asMinimalString() + (!var3.equals(SpriteObjectContents.DEFAULT_ATLAS) ? "@" + var3.asMinimalString() : "") + "]";
         } else if (var1 instanceof PlayerHeadObjectContents) {
            PlayerHeadObjectContents var2 = (PlayerHeadObjectContents)var1;
            return "[" + (var2.name() != null ? var2.name() : "unknown player") + " head]";
         } else {
            return "";
         }
      })
      .build();
   static final ComponentFlattener TEXT_ONLY = new ComponentFlattenerImpl$BuilderImpl().mapper(TextComponent.class, TextComponent::content).build();
   private static final int MAX_DEPTH = 512;
   private final InheritanceAwareMap<Component, ComponentFlattenerImpl$Handler> flatteners;
   private final Function<Component, String> unknownHandler;
   private final int maxNestedDepth;

   ComponentFlattenerImpl(InheritanceAwareMap<Component, ComponentFlattenerImpl$Handler> var1, @Nullable Function<Component, String> var2, int var3) {
      this.flatteners = var1;
      this.unknownHandler = var2;
      this.maxNestedDepth = var3;
   }

   @Override
   public void flatten(@NotNull Component var1, @NotNull FlattenerListener var2) {
      this.flatten0(var1, var2, 0, 0);
   }

   private void flatten0(@NotNull Component var1, @NotNull FlattenerListener var2, int var3, int var4) {
      Objects.requireNonNull(var1, "input");
      Objects.requireNonNull(var2, "listener");
      if (var1 != Component.empty()) {
         if (this.maxNestedDepth != -1 && var4 > this.maxNestedDepth) {
            throw new IllegalStateException("Exceeded maximum nesting depth of " + this.maxNestedDepth + " while attempting to flatten components!");
         } else {
            ArrayDeque var5 = new ArrayDeque();
            ArrayDeque var6 = new ArrayDeque();
            var5.push(new ComponentFlattenerImpl$StackEntry(var1, var3, 1));

            while (!var5.isEmpty()) {
               ComponentFlattenerImpl$StackEntry var7 = (ComponentFlattenerImpl$StackEntry)var5.pop();
               int var8 = var7.depth;
               if (var8 > 512) {
                  throw new IllegalStateException("Exceeded maximum depth of 512 while attempting to flatten components!");
               }

               Component var9 = var7.component;
               ComponentFlattenerImpl$Handler var10 = this.flattener(var9);
               Style var11 = var9.style();
               var2.pushStyle(var11);
               var6.push(var11);
               if (var10 != null) {
                  var10.handle(this, var9, var2, var8, var4);
               }

               if (!var9.children().isEmpty() && var2.shouldContinue()) {
                  List var15 = var9.children();

                  for (int var16 = var15.size() - 1; var16 >= 0; var16--) {
                     if (var16 == var15.size() - 1) {
                        var5.push(new ComponentFlattenerImpl$StackEntry((Component)var15.get(var16), var8 + 1, var7.stylesToPop + 1));
                     } else {
                        var5.push(new ComponentFlattenerImpl$StackEntry((Component)var15.get(var16), var8 + 1, 1));
                     }
                  }
               } else {
                  for (int var12 = var7.stylesToPop; var12 > 0; var12--) {
                     Style var13 = (Style)var6.pop();
                     var2.popStyle(var13);
                  }
               }
            }

            while (!var6.isEmpty()) {
               Style var14 = (Style)var6.pop();
               var2.popStyle(var14);
            }
         }
      }
   }

   @Nullable
   private <T extends Component> ComponentFlattenerImpl$Handler flattener(T var1) {
      ComponentFlattenerImpl$Handler var2 = this.flatteners.get((Class<? extends Component>)var1.getClass());
      return var2 == null && this.unknownHandler != null ? (var1x, var2x, var3, var4, var5) -> var3.component(this.unknownHandler.apply(var2x)) : var2;
   }

   public ComponentFlattener$Builder toBuilder() {
      return new ComponentFlattenerImpl$BuilderImpl(this.flatteners, this.unknownHandler, this.maxNestedDepth);
   }
}
