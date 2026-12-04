package com.sheldera.practicebot.x;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public abstract class bM<T, R> implements List<R> {
   abstract t<T> ct();

   abstract void v(t<T> var1);

   abstract void w(t<T> var1);

   abstract boolean m(long[] var1, int var2);

   @Override
   public boolean isEmpty() {
      return this.size() == 0;
   }

   @Override
   public boolean contains(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public Iterator<R> iterator() {
      throw new UnsupportedOperationException();
   }

   @Override
   public Object[] toArray() {
      throw new UnsupportedOperationException();
   }

   @Override
   public <U> U[] toArray(U[] var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean add(R var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean remove(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean containsAll(Collection<?> var1) {
      Iterator var2 = var1.iterator();
      if (var2.hasNext()) {
         Object var3 = var2.next();
         return this.contains(var3);
      } else {
         return false;
      }
   }

   @Override
   public boolean addAll(Collection<? extends R> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean addAll(int var1, Collection<? extends R> var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean removeAll(Collection<?> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean retainAll(Collection<?> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public R set(int var1, R var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void add(int var1, R var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public R remove(int var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public int indexOf(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public int lastIndexOf(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public ListIterator<R> listIterator() {
      throw new UnsupportedOperationException();
   }

   @Override
   public ListIterator<R> listIterator(int var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public List<R> subList(int var1, int var2) {
      throw new UnsupportedOperationException();
   }
}
