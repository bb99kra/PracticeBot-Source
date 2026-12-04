package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class StorageNBTComponentImpl extends NBTComponentImpl<StorageNBTComponent, StorageNBTComponent$Builder> implements StorageNBTComponent {
   private final Key storage;

   @NotNull
   static StorageNBTComponent create(
      @NotNull List<? extends ComponentLike> var0, @NotNull Style var1, String var2, boolean var3, @Nullable ComponentLike var4, @NotNull Key var5
   ) {
      return new StorageNBTComponentImpl(
         ComponentLike.asComponents(var0, IS_NOT_EMPTY),
         Objects.requireNonNull(var1, "style"),
         Objects.requireNonNull(var2, "nbtPath"),
         var3,
         ComponentLike.unbox(var4),
         Objects.requireNonNull(var5, "storage")
      );
   }

   StorageNBTComponentImpl(@NotNull List<Component> var1, @NotNull Style var2, String var3, boolean var4, @Nullable Component var5, Key var6) {
      super(var1, var2, var3, var4, var5);
      this.storage = var6;
   }

   @NotNull
   public StorageNBTComponent nbtPath(@NotNull String var1) {
      return (StorageNBTComponent)(Objects.equals(this.nbtPath, var1)
         ? this
         : create(this.children, this.style, var1, this.interpret, this.separator, this.storage));
   }

   @NotNull
   public StorageNBTComponent interpret(boolean var1) {
      return (StorageNBTComponent)(this.interpret == var1 ? this : create(this.children, this.style, this.nbtPath, var1, this.separator, this.storage));
   }

   @Nullable
   @Override
   public Component separator() {
      return this.separator;
   }

   @NotNull
   public StorageNBTComponent separator(@Nullable ComponentLike var1) {
      return create(this.children, this.style, this.nbtPath, this.interpret, var1, this.storage);
   }

   @NotNull
   @Override
   public Key storage() {
      return this.storage;
   }

   @NotNull
   @Override
   public StorageNBTComponent storage(@NotNull Key var1) {
      return (StorageNBTComponent)(Objects.equals(this.storage, var1)
         ? this
         : create(this.children, this.style, this.nbtPath, this.interpret, this.separator, var1));
   }

   @NotNull
   public StorageNBTComponent children(@NotNull List<? extends ComponentLike> var1) {
      return create(var1, this.style, this.nbtPath, this.interpret, this.separator, this.storage);
   }

   @NotNull
   public StorageNBTComponent style(@NotNull Style var1) {
      return create(this.children, var1, this.nbtPath, this.interpret, this.separator, this.storage);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof StorageNBTComponent)) {
         return false;
      } else if (!super.equals(var1)) {
         return false;
      } else {
         StorageNBTComponentImpl var2 = (StorageNBTComponentImpl)var1;
         return Objects.equals(this.storage, var2.storage());
      }
   }

   @Override
   public int hashCode() {
      int var1 = super.hashCode();
      return 31 * var1 + this.storage.hashCode();
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }

   public StorageNBTComponent$Builder toBuilder() {
      return new StorageNBTComponentImpl$BuilderImpl(this);
   }
}
