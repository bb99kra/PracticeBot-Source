package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BlockNBTComponentImpl extends NBTComponentImpl<BlockNBTComponent, BlockNBTComponent$Builder> implements BlockNBTComponent {
   private final BlockNBTComponent$Pos pos;

   static BlockNBTComponent create(
      @NotNull List<? extends ComponentLike> var0,
      @NotNull Style var1,
      String var2,
      boolean var3,
      @Nullable ComponentLike var4,
      @NotNull BlockNBTComponent$Pos var5
   ) {
      return new BlockNBTComponentImpl(
         ComponentLike.asComponents(var0, IS_NOT_EMPTY),
         Objects.requireNonNull(var1, "style"),
         Objects.requireNonNull(var2, "nbtPath"),
         var3,
         ComponentLike.unbox(var4),
         Objects.requireNonNull(var5, "pos")
      );
   }

   BlockNBTComponentImpl(
      @NotNull List<Component> var1, @NotNull Style var2, String var3, boolean var4, @Nullable Component var5, @NotNull BlockNBTComponent$Pos var6
   ) {
      super(var1, var2, var3, var4, var5);
      this.pos = var6;
   }

   @NotNull
   public BlockNBTComponent nbtPath(@NotNull String var1) {
      return (BlockNBTComponent)(Objects.equals(this.nbtPath, var1) ? this : create(this.children, this.style, var1, this.interpret, this.separator, this.pos));
   }

   @NotNull
   public BlockNBTComponent interpret(boolean var1) {
      return (BlockNBTComponent)(this.interpret == var1 ? this : create(this.children, this.style, this.nbtPath, var1, this.separator, this.pos));
   }

   @Nullable
   @Override
   public Component separator() {
      return this.separator;
   }

   @NotNull
   public BlockNBTComponent separator(@Nullable ComponentLike var1) {
      return create(this.children, this.style, this.nbtPath, this.interpret, var1, this.pos);
   }

   @NotNull
   @Override
   public BlockNBTComponent$Pos pos() {
      return this.pos;
   }

   @NotNull
   @Override
   public BlockNBTComponent pos(@NotNull BlockNBTComponent$Pos var1) {
      return create(this.children, this.style, this.nbtPath, this.interpret, this.separator, var1);
   }

   @NotNull
   public BlockNBTComponent children(@NotNull List<? extends ComponentLike> var1) {
      return create(var1, this.style, this.nbtPath, this.interpret, this.separator, this.pos);
   }

   @NotNull
   public BlockNBTComponent style(@NotNull Style var1) {
      return create(this.children, var1, this.nbtPath, this.interpret, this.separator, this.pos);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof BlockNBTComponent)) {
         return false;
      } else if (!super.equals(var1)) {
         return false;
      } else {
         BlockNBTComponent var2 = (BlockNBTComponent)var1;
         return Objects.equals(this.pos, var2.pos());
      }
   }

   @Override
   public int hashCode() {
      int var1 = super.hashCode();
      return 31 * var1 + this.pos.hashCode();
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }

   public BlockNBTComponent$Builder toBuilder() {
      return new BlockNBTComponentImpl$BuilderImpl(this);
   }
}
