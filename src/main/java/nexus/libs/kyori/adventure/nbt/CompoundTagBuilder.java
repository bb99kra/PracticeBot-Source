package nexus.libs.kyori.adventure.nbt;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class CompoundTagBuilder implements CompoundBinaryTag$Builder {
   private static final int DEFAULT_CAPACITY = -1;
   @Nullable
   private Map<String, BinaryTag> tags;
   private final int initialCapacity;

   CompoundTagBuilder() {
      this(-1);
   }

   CompoundTagBuilder(int var1) {
      this.initialCapacity = var1;
   }

   private Map<String, BinaryTag> tags() {
      if (this.tags == null) {
         if (this.initialCapacity != -1) {
            if (this.initialCapacity < 0) {
               throw new IllegalArgumentException("initialCapacity cannot be less than 0, was " + this.initialCapacity);
            }

            this.tags = new HashMap<>(this.initialCapacity);
         } else {
            this.tags = new HashMap<>();
         }
      }

      return this.tags;
   }

   public CompoundBinaryTag$Builder put(@NotNull String var1, @NotNull BinaryTag var2) {
      this.tags().put(var1, var2);
      return this;
   }

   public CompoundBinaryTag$Builder put(@NotNull CompoundBinaryTag var1) {
      Map var2 = this.tags();

      for (String var4 : var1.keySet()) {
         var2.put(var4, var1.get(var4));
      }

      return this;
   }

   public CompoundBinaryTag$Builder put(@NotNull Map<String, ? extends BinaryTag> var1) {
      this.tags().putAll(var1);
      return this;
   }

   public CompoundBinaryTag$Builder remove(@NotNull String var1, @Nullable Consumer<? super BinaryTag> var2) {
      if (this.tags != null) {
         BinaryTag var3 = this.tags.remove(var1);
         if (var2 != null) {
            var2.accept(var3);
         }
      }

      return this;
   }

   @NotNull
   @Override
   public CompoundBinaryTag build() {
      return (CompoundBinaryTag)(this.tags == null ? CompoundBinaryTag.empty() : new CompoundBinaryTagImpl(new HashMap<>(this.tags)));
   }
}
