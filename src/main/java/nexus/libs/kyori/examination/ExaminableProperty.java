package nexus.libs.kyori.examination;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ExaminableProperty {
   private ExaminableProperty() {
   }

   @NotNull
   public abstract String name();

   @NotNull
   public abstract <R> R examine(@NotNull Examiner<? extends R> var1);

   @Override
   public String toString() {
      return "ExaminableProperty{" + this.name() + "}";
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, @Nullable Object var1) {
      return new ExaminableProperty$1(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, @Nullable String var1) {
      return new ExaminableProperty$2(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, boolean var1) {
      return new ExaminableProperty$3(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, boolean[] var1) {
      return new ExaminableProperty$4(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, byte var1) {
      return new ExaminableProperty$5(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, byte[] var1) {
      return new ExaminableProperty$6(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, char var1) {
      return new ExaminableProperty$7(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, char[] var1) {
      return new ExaminableProperty$8(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, double var1) {
      return new ExaminableProperty$9(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, double[] var1) {
      return new ExaminableProperty$10(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, float var1) {
      return new ExaminableProperty$11(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, float[] var1) {
      return new ExaminableProperty$12(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, int var1) {
      return new ExaminableProperty$13(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, int[] var1) {
      return new ExaminableProperty$14(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, long var1) {
      return new ExaminableProperty$15(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, long[] var1) {
      return new ExaminableProperty$16(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, short var1) {
      return new ExaminableProperty$17(var0, var1);
   }

   @NotNull
   public static ExaminableProperty of(@NotNull String var0, short[] var1) {
      return new ExaminableProperty$18(var0, var1);
   }
}
