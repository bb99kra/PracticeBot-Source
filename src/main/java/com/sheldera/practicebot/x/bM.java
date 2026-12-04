/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.t;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public abstract class bM<T, R>
implements List<R> {
    abstract t<T> ct();

    abstract void v(t<T> var1);

    abstract void w(t<T> var1);

    abstract boolean m(long[] var1, int var2);

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    @Override
    public boolean contains(Object object) {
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
    public <U> U[] toArray(U[] UArray) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean add(R r2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean remove(Object object) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> iterator = collection.iterator();
        if (iterator.hasNext()) {
            Object obj = iterator.next();
            return this.contains(obj);
        }
        return false;
    }

    @Override
    public boolean addAll(Collection<? extends R> collection) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean addAll(int n2, Collection<? extends R> collection) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override
    public R set(int n2, R r2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void add(int n2, R r2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public R remove(int n2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public int indexOf(Object object) {
        throw new UnsupportedOperationException();
    }

    @Override
    public int lastIndexOf(Object object) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ListIterator<R> listIterator() {
        throw new UnsupportedOperationException();
    }

    @Override
    public ListIterator<R> listIterator(int n2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<R> subList(int n2, int n3) {
        throw new UnsupportedOperationException();
    }
}

