package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.Collections;
import java.util.PrimitiveIterator.OfInt;
import java.util.function.Consumer;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.VirtualComponent;
import nexus.libs.kyori.adventure.text.VirtualComponentRenderer;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.TagNode;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.ValueNode;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.Inserting;
import nexus.libs.kyori.adventure.text.minimessage.tag.Modifying;
import nexus.libs.kyori.adventure.text.minimessage.tree.Node;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

abstract class AbstractColorChangingTag implements Modifying, Examinable {
   private static final ComponentFlattener LENGTH_CALCULATOR = ComponentFlattener.builder()
      .mapper(TextComponent.class, TextComponent::content)
      .unknownMapper(var0 -> "_")
      .build();
   private boolean visited;
   private int size = 0;
   private int disableApplyingColorDepth = -1;
   private final boolean emitVirtuals;

   AbstractColorChangingTag(Context var1) {
      this.emitVirtuals = var1.emitVirtuals();
   }

   protected final int size() {
      return this.size;
   }

   @Override
   public final void visit(@NotNull Node var1, int var2) {
      if (this.visited) {
         throw new IllegalStateException("Color changing tag instances cannot be re-used, return a new one for each resolve");
      } else {
         if (var1 instanceof ValueNode) {
            String var3 = ((ValueNode)var1).value();
            this.size = this.size + var3.codePointCount(0, var3.length());
         } else if (var1 instanceof TagNode) {
            TagNode var4 = (TagNode)var1;
            if (var4.tag() instanceof Inserting) {
               LENGTH_CALCULATOR.flatten(((Inserting)var4.tag()).value(), var1x -> this.size = this.size + var1x.codePointCount(0, var1x.length()));
            }
         }
      }
   }

   @Override
   public final void postVisit() {
      this.visited = true;
      this.init();
   }

   @Override
   public final Component apply(@NotNull Component var1, int var2) {
      if (this.emitVirtuals && var2 == 0) {
         return Component.virtual(Void.class, new AbstractColorChangingTag$TagInfoHolder(this.preserveData(), var1), var1.style());
      } else if ((this.disableApplyingColorDepth == -1 || var2 <= this.disableApplyingColorDepth) && var1.style().color() == null) {
         this.disableApplyingColorDepth = -1;
         if (var1 instanceof VirtualComponent) {
            this.skipColorForLengthOf(((VirtualComponent)var1).content());
            return var1.children(Collections.emptyList());
         } else if (var1 instanceof TextComponent && ((TextComponent)var1).content().length() > 0) {
            TextComponent var9 = (TextComponent)var1;
            String var4 = var9.content();
            TextComponent$Builder var5 = Component.text();
            int[] var6 = new int[1];
            OfInt var7 = var4.codePoints().iterator();

            while (var7.hasNext()) {
               var6[0] = var7.nextInt();
               TextComponent var8 = Component.text(new String(var6, 0, 1), var1.style().color(this.color()));
               this.advanceColor();
               var5.append(var8);
            }

            return var5.build();
         } else if (!(var1 instanceof TextComponent)) {
            Component var3 = var1.children(Collections.emptyList()).colorIfAbsent(this.color());
            this.advanceColor();
            return var3;
         } else {
            return Component.empty().mergeStyle(var1);
         }
      } else {
         if (this.disableApplyingColorDepth == -1 || var2 < this.disableApplyingColorDepth) {
            this.disableApplyingColorDepth = var2;
         }

         if (var1 instanceof TextComponent) {
            this.skipColorForLengthOf(((TextComponent)var1).content());
         }

         return var1.children(Collections.emptyList());
      }
   }

   private void skipColorForLengthOf(String var1) {
      int var2 = var1.codePointCount(0, var1.length());

      for (int var3 = 0; var3 < var2; var3++) {
         this.advanceColor();
      }
   }

   protected abstract void init();

   protected abstract void advanceColor();

   protected abstract TextColor color();

   @NotNull
   protected abstract Consumer<TokenEmitter> preserveData();

   @NotNull
   @Override
   public abstract Stream<? extends ExaminableProperty> examinableProperties();

   @NotNull
   @Override
   public final String toString() {
      return Internals.toString(this);
   }

   @Override
   public abstract boolean equals(@Nullable Object var1);

   @Override
   public abstract int hashCode();

   @Nullable
   static Emitable claimComponent(Component var0) {
      if (!(var0 instanceof VirtualComponent)) {
         return null;
      } else {
         VirtualComponentRenderer var1 = ((VirtualComponent)var0).renderer();
         return !(var1 instanceof AbstractColorChangingTag$TagInfoHolder) ? null : (AbstractColorChangingTag$TagInfoHolder)var1;
      }
   }
}
