package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BlockNBTComponentImpl$BuilderImpl
   extends AbstractNBTComponentBuilder<BlockNBTComponent, BlockNBTComponent$Builder>
   implements BlockNBTComponent$Builder {
   @Nullable
   private BlockNBTComponent$Pos pos;

   BlockNBTComponentImpl$BuilderImpl() {
   }

   BlockNBTComponentImpl$BuilderImpl(@NotNull BlockNBTComponent var1) {
      super(var1);
      this.pos = var1.pos();
   }

   @Override
   public BlockNBTComponent$Builder pos(@NotNull BlockNBTComponent$Pos var1) {
      this.pos = Objects.requireNonNull(var1, "pos");
      return this;
   }

   @NotNull
   public BlockNBTComponent build() {
      if (this.nbtPath == null) {
         throw new IllegalStateException("nbt path must be set");
      } else if (this.pos == null) {
         throw new IllegalStateException("pos must be set");
      } else {
         return BlockNBTComponentImpl.create(this.children, this.buildStyle(), this.nbtPath, this.interpret, this.separator, this.pos);
      }
   }
}
