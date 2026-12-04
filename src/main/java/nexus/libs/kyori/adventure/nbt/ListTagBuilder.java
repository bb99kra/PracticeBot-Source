package nexus.libs.kyori.adventure.nbt;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ListTagBuilder<T extends BinaryTag> implements ListBinaryTag$Builder<T> {
   private static final int DEFAULT_CAPACITY = -1;
   @Nullable
   private List<BinaryTag> tags;
   private final boolean permitsHeterogeneity;
   private BinaryTagType<? extends BinaryTag> elementType;
   private final int initialCapacity;

   ListTagBuilder(boolean var1) {
      this(var1, BinaryTagTypes.END);
   }

   ListTagBuilder(boolean var1, int var2) {
      this(var1, BinaryTagTypes.END, var2);
   }

   ListTagBuilder(boolean var1, BinaryTagType<? extends BinaryTag> var2) {
      this(var1, var2, -1);
   }

   ListTagBuilder(boolean var1, BinaryTagType<? extends BinaryTag> var2, int var3) {
      this.permitsHeterogeneity = var1;
      this.elementType = var2;
      this.initialCapacity = var3;
   }

   public ListBinaryTag$Builder<T> add(BinaryTag var1) {
      this.elementType = (BinaryTagType<? extends BinaryTag>)ListBinaryTagImpl.validateTagType(var1, this.elementType, this.permitsHeterogeneity);
      if (this.tags == null) {
         if (this.initialCapacity != -1) {
            if (this.initialCapacity < 0) {
               throw new IllegalArgumentException("initialCapacity cannot be less than 0, was " + this.initialCapacity);
            }

            this.tags = new ArrayList<>(this.initialCapacity);
         } else {
            this.tags = new ArrayList<>();
         }
      }

      this.tags.add(var1);
      return this;
   }

   public ListBinaryTag$Builder<T> add(Iterable<? extends T> var1) {
      for (BinaryTag var3 : var1) {
         this.add(var3);
      }

      return this;
   }

   @NotNull
   @Override
   public ListBinaryTag build() {
      return (ListBinaryTag)(this.tags == null
         ? ListBinaryTag.empty()
         : new ListBinaryTagImpl(this.elementType, this.permitsHeterogeneity, new ArrayList<>(this.tags)));
   }
}
