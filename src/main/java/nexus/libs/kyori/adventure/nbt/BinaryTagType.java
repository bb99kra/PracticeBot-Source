package nexus.libs.kyori.adventure.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public abstract class BinaryTagType<T extends BinaryTag> implements Predicate<BinaryTagType<? extends BinaryTag>> {
   private static final List<BinaryTagType<? extends BinaryTag>> TYPES = new ArrayList<>();

   public abstract byte id();

   abstract boolean numeric();

   @NotNull
   public abstract T read(@NotNull DataInput var1);

   public abstract void write(@NotNull T var1, @NotNull DataOutput var2);

   static <T extends BinaryTag> void writeUntyped(BinaryTagType<? extends BinaryTag> var0, T var1, DataOutput var2) {
      var0.write(var1, var2);
   }

   @NotNull
   static BinaryTagType<? extends BinaryTag> binaryTagType(byte var0) {
      for (int var1 = 0; var1 < TYPES.size(); var1++) {
         BinaryTagType var2 = TYPES.get(var1);
         if (var2.id() == var0) {
            return var2;
         }
      }

      throw new IllegalArgumentException(String.valueOf((int)var0));
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static BinaryTagType<? extends BinaryTag> of(byte var0) {
      return binaryTagType(var0);
   }

   @NotNull
   static <T extends BinaryTag> BinaryTagType<T> register(Class<T> var0, byte var1, BinaryTagType$Reader<T> var2, @Nullable BinaryTagType$Writer<T> var3) {
      return register(new BinaryTagType$Impl<>(var0, var1, var2, var3));
   }

   @NotNull
   static <T extends NumberBinaryTag> BinaryTagType<T> registerNumeric(Class<T> var0, byte var1, BinaryTagType$Reader<T> var2, BinaryTagType$Writer<T> var3) {
      return register(new BinaryTagType$Impl$Numeric<>(var0, var1, var2, var3));
   }

   private static <T extends BinaryTag, Y extends BinaryTagType<T>> Y register(Y var0) {
      TYPES.add(var0);
      return (Y)var0;
   }

   public boolean test(BinaryTagType<? extends BinaryTag> var1) {
      return this == var1 || this.numeric() && var1.numeric();
   }
}
