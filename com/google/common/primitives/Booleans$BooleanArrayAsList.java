package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

class Booleans.BooleanArrayAsList extends AbstractList implements Serializable, RandomAccess {
    final boolean[] array;
    final int end;
    private static final long serialVersionUID;
    final int start;

    public Booleans.BooleanArrayAsList(boolean[] arr_z) {
        this(arr_z, 0, arr_z.length);
    }

    public Booleans.BooleanArrayAsList(boolean[] arr_z, int v, int v1) {
        super();
        this.array = arr_z;
        this.start = v;
        this.end = v1;
    }

    @Override
    public boolean contains(Object object0) {
        return object0 instanceof Boolean && a.a(this.array, ((Boolean)object0).booleanValue(), this.start, this.end) != -1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof Booleans.BooleanArrayAsList) {
            int v = this.size();
            if(((Booleans.BooleanArrayAsList)object0).size() != v) {
                return false;
            }
            for(int v1 = 0; v1 < v; ++v1) {
                if(this.array[this.start + v1] != ((Booleans.BooleanArrayAsList)object0).array[((Booleans.BooleanArrayAsList)object0).start + v1]) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(object0);
    }

    public Boolean get(int v) {
        j0.checkElementIndex(v, this.size());
        return Boolean.valueOf(this.array[this.start + v]);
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
            v1 = v1 * 0x1F + a.hashCode(this.array[v]);
            ++v;
        }
        return v1;
    }

    @Override
    public int indexOf(Object object0) {
        if(object0 instanceof Boolean) {
            int v = a.a(this.array, ((Boolean)object0).booleanValue(), this.start, this.end);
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
        if(object0 instanceof Boolean) {
            boolean[] arr_z = this.array;
            boolean z = ((Boolean)object0).booleanValue();
            int v = this.start;
            int v1;
            for(v1 = this.end - 1; true; --v1) {
                if(v1 < v) {
                    v1 = -1;
                    break;
                }
                if(arr_z[v1] == z) {
                    break;
                }
            }
            return v1 < 0 ? -1 : v1 - this.start;
        }
        return -1;
    }

    public Boolean set(int v, Boolean boolean0) {
        j0.checkElementIndex(v, this.size());
        boolean z = this.array[this.start + v];
        this.array[this.start + v] = ((Boolean)j0.checkNotNull(boolean0)).booleanValue();
        return Boolean.valueOf(z);
    }

    @Override
    public Object set(int v, Object object0) {
        return this.set(v, ((Boolean)object0));
    }

    @Override
    public int size() {
        return this.end - this.start;
    }

    @Override
    public List subList(int v, int v1) {
        j0.checkPositionIndexes(v, v1, this.size());
        return v == v1 ? Collections.emptyList() : new Booleans.BooleanArrayAsList(this.array, v + this.start, this.start + v1);
    }

    public boolean[] toBooleanArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(this.size() * 7);
        stringBuilder0.append((this.array[this.start] ? "[true" : "[false"));
        int v = this.start;
        while(true) {
            ++v;
            if(v >= this.end) {
                break;
            }
            stringBuilder0.append((this.array[v] ? ", true" : ", false"));
        }
        stringBuilder0.append(']');
        return stringBuilder0.toString();
    }
}

