package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

public abstract class ImmutableCollection extends AbstractCollection implements Serializable {
    private static final Object[] EMPTY_ARRAY;

    static {
        ImmutableCollection.EMPTY_ARRAY = new Object[0];
    }

    public ImmutableCollection() {
        super();
    }

    @Override
    @Deprecated
    public final boolean add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    @Deprecated
    public final boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException();
    }

    // 去混淆评级： 低(20)
    public ImmutableList asList() {
        return this.isEmpty() ? ImmutableList.of() : ImmutableList.asImmutableList(this.toArray());
    }

    @Override
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override
    public abstract boolean contains(Object arg1);

    public int copyIntoArray(Object[] arr_object, int v) {
        for(Object object0: this) {
            arr_object[v] = object0;
            ++v;
        }
        return v;
    }

    public Object[] internalArray() {
        return null;
    }

    public int internalArrayEnd() {
        throw new UnsupportedOperationException();
    }

    public int internalArrayStart() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean isPartialView();

    public abstract x7 iterator();

    @Override
    public Iterator iterator() {
        return this.iterator();
    }

    @Override
    @Deprecated
    public final boolean remove(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    @Deprecated
    public final boolean removeAll(Collection collection0) {
        throw new UnsupportedOperationException();
    }

    @Override
    @Deprecated
    public final boolean retainAll(Collection collection0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object[] toArray() {
        return this.toArray(ImmutableCollection.EMPTY_ARRAY);
    }

    @Override
    public final Object[] toArray(Object[] arr_object) {
        j0.checkNotNull(arr_object);
        int v = this.size();
        if(arr_object.length < v) {
            Object[] arr_object1 = this.internalArray();
            if(arr_object1 != null) {
                return Arrays.copyOfRange(arr_object1, this.internalArrayStart(), this.internalArrayEnd(), arr_object.getClass());
            }
            arr_object = B5.newArray(arr_object, v);
        }
        else if(arr_object.length > v) {
            arr_object[v] = null;
        }
        this.copyIntoArray(arr_object, 0);
        return arr_object;
    }

    public Object writeReplace() {
        return new SerializedForm(this.toArray());
    }
}

