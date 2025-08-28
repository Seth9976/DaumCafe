package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

class Bytes.ByteArrayAsList extends AbstractList implements Serializable, RandomAccess {
    final byte[] array;
    final int end;
    private static final long serialVersionUID;
    final int start;

    public Bytes.ByteArrayAsList(byte[] arr_b) {
        this(arr_b, 0, arr_b.length);
    }

    public Bytes.ByteArrayAsList(byte[] arr_b, int v, int v1) {
        super();
        this.array = arr_b;
        this.start = v;
        this.end = v1;
    }

    @Override
    public boolean contains(Object object0) {
        return object0 instanceof Byte && b.a(this.array, ((byte)(((Byte)object0))), this.start, this.end) != -1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof Bytes.ByteArrayAsList) {
            int v = this.size();
            if(((Bytes.ByteArrayAsList)object0).size() != v) {
                return false;
            }
            for(int v1 = 0; v1 < v; ++v1) {
                if(this.array[this.start + v1] != ((Bytes.ByteArrayAsList)object0).array[((Bytes.ByteArrayAsList)object0).start + v1]) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(object0);
    }

    public Byte get(int v) {
        j0.checkElementIndex(v, this.size());
        return (byte)this.array[this.start + v];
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
            v1 = v1 * 0x1F + b.hashCode(this.array[v]);
            ++v;
        }
        return v1;
    }

    @Override
    public int indexOf(Object object0) {
        if(object0 instanceof Byte) {
            int v = b.a(this.array, ((byte)(((Byte)object0))), this.start, this.end);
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
        if(object0 instanceof Byte) {
            byte[] arr_b = this.array;
            int v = (byte)(((Byte)object0));
            int v1 = this.start;
            int v2;
            for(v2 = this.end - 1; true; --v2) {
                if(v2 < v1) {
                    v2 = -1;
                    break;
                }
                if(arr_b[v2] == v) {
                    break;
                }
            }
            return v2 < 0 ? -1 : v2 - this.start;
        }
        return -1;
    }

    public Byte set(int v, Byte byte0) {
        j0.checkElementIndex(v, this.size());
        int v1 = this.array[this.start + v];
        this.array[this.start + v] = (byte)(((Byte)j0.checkNotNull(byte0)));
        return (byte)v1;
    }

    @Override
    public Object set(int v, Object object0) {
        return this.set(v, ((Byte)object0));
    }

    @Override
    public int size() {
        return this.end - this.start;
    }

    @Override
    public List subList(int v, int v1) {
        j0.checkPositionIndexes(v, v1, this.size());
        return v == v1 ? Collections.emptyList() : new Bytes.ByteArrayAsList(this.array, v + this.start, this.start + v1);
    }

    public byte[] toByteArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(this.size() * 5);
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

