package com.sheldera.practicebot.x;

import java.util.Iterator;
import java.util.List;

public class c1 extends bt {
   public final Object bS = new Object();
   private final ac<Object> bT;

   public c1(int var1) {
      this.bT = ac.d(var1);
   }

   public c1(ac<Object> var1) {
      this.bT = var1;
   }

   @Override
   public int size() {
      return this.bT.size();
   }

   @Override
   public D y1() {
      return this.bT.bk();
   }

   @Override
   public boolean b(long... var1) {
      return this.bT.a(var1, this.bS) != null;
   }

   @Override
   public boolean c(long... var1) {
      return this.bT.c(var1);
   }

   @Override
   public boolean f(long... var1) {
      return this.bT.e(var1) != null;
   }

   @Override
   public String bl() {
      return this.bT.bl();
   }

   @Override
   public String u() {
      return this.bT.u();
   }

   @Override
   public Iterator<long[]> z0() {
      return new d1(this.bT.bm(), null);
   }

   @Override
   public bu m(long[] var1, long[] var2) {
      return new d1(this.bT.c(var1, var2), null);
   }

   @Override
   public String toString() {
      return this.bT.toString();
   }

   @Override
   public int z1() {
      return this.bT.bn();
   }

   @Override
   public int A() {
      return this.bT.bo();
   }

   @Override
   public af<long[]> b(int var1, long... var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean n(long[] var1, long[] var2) {
      return this.bT.d(var1, var2) != null;
   }

   @Override
   public List<t<Object>> e(long[] var1, long[] var2) {
      return this.bT.e(var1, var2);
   }

   @Override
   public <R> List<R> a(long[] var1, long[] var2, int var3, y var4, B<R> var5) {
      return var5 != null ? this.bT.a(var1, var2, var3, var4, var1x -> (R)var5.map(var1x.ae())) : this.bT.a(var1, var2, var3, null, null);
   }
}
