package com.sheldera.practicebot.x;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public interface ac<T> {
   int size();

   D bk();

   T a(long[] var1, T var2);

   boolean c(long... var1);

   T d(long... var1);

   T e(long... var1);

   String bl();

   String u();

   ad<T> bm();

   ag<T> c(long[] var1, long[] var2);

   default ag<T> a(long[] var1, long[] var2, y var3) {
      throw new UnsupportedOperationException("This is only supported in V13, V16 and V16HD.");
   }

   int bn();

   int bo();

   af<T> b(int var1, long... var2);

   af<T> a(int var1, k var2, y var3, long... var4);

   ab<T> b(double var1, long... var3);

   ab<T> a(double var1, k var3, long... var4);

   T d(long[] var1, long[] var2);

   List<t<T>> e(long[] var1, long[] var2);

   <R> List<R> a(long[] var1, long[] var2, int var3, y var4, z1<T, R> var5);

   static <T> ac<T> d(int var0) {
      if (var0 > 60) {
         return new dT<>(var0);
      } else {
         return (ac<T>)(var0 >= 8 ? new dh<>(var0) : new bR<>(var0));
      }
   }

   static <T> ac<T> a(ah var0) {
      if (var0.bn() > 60) {
         return new dT<>(var0);
      } else {
         return (ac<T>)(var0.bn() >= 8 ? new dh<>(var0) : new bR<>(var0));
      }
   }

   void clear();

   default T c(long[] var1, T var2) {
      Object var3 = this.d(var1);
      return (T)(var3 == null ? var2 : var3);
   }

   default T d(long[] var1, T var2) {
      throw new UnsupportedOperationException();
   }

   default boolean e(long[] var1, T var2) {
      throw new UnsupportedOperationException();
   }

   default boolean a(long[] var1, T var2, T var3) {
      throw new UnsupportedOperationException();
   }

   default T f(long[] var1, T var2) {
      throw new UnsupportedOperationException();
   }

   default T a(long[] var1, Function<long[], ? extends T> var2) {
      throw new UnsupportedOperationException();
   }

   default T a(long[] var1, BiFunction<long[], ? super T, ? extends T> var2) {
      throw new UnsupportedOperationException();
   }

   default T b(long[] var1, BiFunction<long[], ? super T, ? extends T> var2) {
      throw new UnsupportedOperationException();
   }
}
