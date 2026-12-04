package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class StorageNBTComponentImpl$BuilderImpl
   extends AbstractNBTComponentBuilder<StorageNBTComponent, StorageNBTComponent$Builder>
   implements StorageNBTComponent$Builder {
   @Nullable
   private Key storage;

   StorageNBTComponentImpl$BuilderImpl() {
   }

   StorageNBTComponentImpl$BuilderImpl(@NotNull StorageNBTComponent var1) {
      super(var1);
      this.storage = var1.storage();
   }

   @Override
   public StorageNBTComponent$Builder storage(@NotNull Key var1) {
      this.storage = Objects.requireNonNull(var1, "storage");
      return this;
   }

   @NotNull
   public StorageNBTComponent build() {
      if (this.nbtPath == null) {
         throw new IllegalStateException("nbt path must be set");
      } else if (this.storage == null) {
         throw new IllegalStateException("storage must be set");
      } else {
         return StorageNBTComponentImpl.create(this.children, this.buildStyle(), this.nbtPath, this.interpret, this.separator, this.storage);
      }
   }
}
