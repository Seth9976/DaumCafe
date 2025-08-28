package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

class Shorts.ShortArrayAsList extends AbstractList implements Serializable, RandomAccess {
    final short[] array;
    final int end;
    private static final long serialVersionUID;
    final int start;

    public Shorts.ShortArrayAsList(short[] arr_v) {
        this(arr_v, 0, arr_v.length);
    }

    public Shorts.ShortArrayAsList(short[] arr_v, int v, int v1) {
        super();
        this.array = arr_v;
        this.start = v;
        this.end = v1;
    }

    @Override
    public boolean contains(Object object0) {
        return object0 instanceof Short && q.a(this.array, ((short)(((Short)object0))), this.start, this.end) != -1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof Shorts.ShortArrayAsList) {
            int v = this.size();
            if(((Shorts.ShortArrayAsList)object0).size() != v) {
                return false;
            }
            for(int v1 = 0; v1 < v; ++v1) {
                if(this.array[this.start + v1] != ((Shorts.ShortArrayAsList)object0).array[((Shorts.ShortArrayAsList)object0).start + v1]) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(object0);
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public Short get(int v) {
        j0.checkElementIndex(v, this.size());
        return (short)this.array[this.start + v];
    }

    @Override
    public int hashCode() {
        int v = this.start;
        int v1 = 1;
        while(v < this.end) {
            v1 = v1 * 0x1F + q.hashCode(this.array[v]);
            ++v;
        }
        return v1;
    }

    @Override
    public int indexOf(Object object0) {
        if(object0 instanceof Short) {
            int v = q.a(this.array, ((short)(((Short)object0))), this.start, this.end);
            return v < 0 ? -1 : v - this.start;
        }
        return -1;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public int lastIndexOf(Object object0) {
        if(object0 instanceof Short) {
            short[] arr_v = this.array;
            int v = (short)(((Short)object0));
            int v1 = this.start;
            int v2;
            for(v2 = this.end - 1; true; --v2) {
                if(v2 < v1) {
                    v2 = -1;
                    break;
                }
                if(arr_v[v2] == v) {
                    break;
                }
            }
            return v2 < 0 ? -1 : v2 - this.start;
        }
        return -1;
    }

    @Override
    public Object set(int v, Object object0) {
        return this.set(v, ((Short)object0));
    }

    public Short set(int v, Short short0) {
        j0.checkElementIndex(v, this.size());
        int v1 = this.array[this.start + v];
        this.array[this.start + v] = (short)(((Short)j0.checkNotNull(short0)));
        return (short)v1;
    }

    @Override
    public int size() {
        return this.end - this.start;
    }

    @Override
    public List subList(int v, int v1) {
        j0.checkPositionIndexes(v, v1, this.size());
        return v == v1 ? Collections.emptyList() : new Shorts.ShortArrayAsList(this.array, v + this.start, this.start + v1);
    }

    public short[] toShortArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(this.size() * 6);
        stringBuilder0.append('[');
        stringBuilder0.append(((int)this.array[this.start]));
        int v = this.start;
        while(true) {
            ++v;
            if(v >= this.end) {
                break;
            }
            stringBuilder0.append(", ");
            stringBuilder0.append(((int)this.array[v]));
        }
        stringBuilder0.append(']');
        return stringBuilder0.toString();
    }
}

