package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

class Floats.FloatArrayAsList extends AbstractList implements Serializable, RandomAccess {
    final float[] array;
    final int end;
    private static final long serialVersionUID;
    final int start;

    public Floats.FloatArrayAsList(float[] arr_f) {
        this(arr_f, 0, arr_f.length);
    }

    public Floats.FloatArrayAsList(float[] arr_f, int v, int v1) {
        super();
        this.array = arr_f;
        this.start = v;
        this.end = v1;
    }

    @Override
    public boolean contains(Object object0) {
        return object0 instanceof Float && e.a(this.array, ((float)(((Float)object0))), this.start, this.end) != -1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof Floats.FloatArrayAsList) {
            int v = this.size();
            if(((Floats.FloatArrayAsList)object0).size() != v) {
                return false;
            }
            for(int v1 = 0; v1 < v; ++v1) {
                if(this.array[this.start + v1] != ((Floats.FloatArrayAsList)object0).array[((Floats.FloatArrayAsList)object0).start + v1]) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(object0);
    }

    public Float get(int v) {
        j0.checkElementIndex(v, this.size());
        return (float)this.array[this.start + v];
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
            v1 = v1 * 0x1F + e.hashCode(this.array[v]);
            ++v;
        }
        return v1;
    }

    @Override
    public int indexOf(Object object0) {
        if(object0 instanceof Float) {
            int v = e.a(this.array, ((float)(((Float)object0))), this.start, this.end);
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
        if(object0 instanceof Float) {
            float[] arr_f = this.array;
            float f = (float)(((Float)object0));
            int v = this.start;
            int v1;
            for(v1 = this.end - 1; true; --v1) {
                if(v1 < v) {
                    v1 = -1;
                    break;
                }
                if(arr_f[v1] == f) {
                    break;
                }
            }
            return v1 < 0 ? -1 : v1 - this.start;
        }
        return -1;
    }

    public Float set(int v, Float float0) {
        j0.checkElementIndex(v, this.size());
        float f = this.array[this.start + v];
        this.array[this.start + v] = (float)(((Float)j0.checkNotNull(float0)));
        return f;
    }

    @Override
    public Object set(int v, Object object0) {
        return this.set(v, ((Float)object0));
    }

    @Override
    public int size() {
        return this.end - this.start;
    }

    @Override
    public List subList(int v, int v1) {
        j0.checkPositionIndexes(v, v1, this.size());
        return v == v1 ? Collections.emptyList() : new Floats.FloatArrayAsList(this.array, v + this.start, this.start + v1);
    }

    public float[] toFloatArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(this.size() * 12);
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

