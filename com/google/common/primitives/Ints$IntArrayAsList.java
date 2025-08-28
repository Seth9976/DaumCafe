package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

class Ints.IntArrayAsList extends AbstractList implements Serializable, RandomAccess {
    final int[] array;
    final int end;
    private static final long serialVersionUID;
    final int start;

    public Ints.IntArrayAsList(int[] arr_v) {
        this(arr_v, 0, arr_v.length);
    }

    public Ints.IntArrayAsList(int[] arr_v, int v, int v1) {
        super();
        this.array = arr_v;
        this.start = v;
        this.end = v1;
    }

    @Override
    public boolean contains(Object object0) {
        return object0 instanceof Integer && l.a(this.array, ((int)(((Integer)object0))), this.start, this.end) != -1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof Ints.IntArrayAsList) {
            int v = this.size();
            if(((Ints.IntArrayAsList)object0).size() != v) {
                return false;
            }
            for(int v1 = 0; v1 < v; ++v1) {
                if(this.array[this.start + v1] != ((Ints.IntArrayAsList)object0).array[((Ints.IntArrayAsList)object0).start + v1]) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(object0);
    }

    public Integer get(int v) {
        j0.checkElementIndex(v, this.size());
        return (int)this.array[this.start + v];
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    @Override
    public int hashCode() {
        int v = this.start;
        int v1 = 1;
        while(v < this.end) {
            v1 = v1 * 0x1F + l.hashCode(this.array[v]);
            ++v;
        }
        return v1;
    }

    @Override
    public int indexOf(Object object0) {
        if(object0 instanceof Integer) {
            int v = l.a(this.array, ((int)(((Integer)object0))), this.start, this.end);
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
        if(object0 instanceof Integer) {
            int[] arr_v = this.array;
            int v = (int)(((Integer)object0));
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

    public Integer set(int v, Integer integer0) {
        j0.checkElementIndex(v, this.size());
        int v1 = this.array[this.start + v];
        this.array[this.start + v] = (int)(((Integer)j0.checkNotNull(integer0)));
        return v1;
    }

    @Override
    public Object set(int v, Object object0) {
        return this.set(v, ((Integer)object0));
    }

    @Override
    public int size() {
        return this.end - this.start;
    }

    @Override
    public List subList(int v, int v1) {
        j0.checkPositionIndexes(v, v1, this.size());
        return v == v1 ? Collections.emptyList() : new Ints.IntArrayAsList(this.array, v + this.start, this.start + v1);
    }

    public int[] toIntArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(this.size() * 5);
        stringBuilder0.append('[');
        stringBuilder0.append(this.array[this.start]);
        int v = this.start;
        while(true) {
            ++v;
            if(v >= this.end) {
                break;
            }
            stringBuilder0.append(", ");
            stringBuilder0.append(this.array[v]);
        }
        stringBuilder0.append(']');
        return stringBuilder0.toString();
    }
}

