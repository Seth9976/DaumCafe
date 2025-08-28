package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

public final class ImmutableLongArray implements Serializable {
    static class AsList extends AbstractList implements Serializable, RandomAccess {
        private final ImmutableLongArray parent;

        private AsList(ImmutableLongArray immutableLongArray0) {
            super();
            this.parent = immutableLongArray0;
        }

        public AsList(ImmutableLongArray immutableLongArray0, j j0) {
            this(immutableLongArray0);
        }

        @Override
        public boolean contains(Object object0) {
            return this.indexOf(object0) >= 0;
        }

        @Override
        public boolean equals(Object object0) {
            if(object0 instanceof AsList) {
                return this.parent.equals(((AsList)object0).parent);
            }
            if(!(object0 instanceof List)) {
                return false;
            }
            if(this.size() != ((List)object0).size()) {
                return false;
            }
            int v = this.parent.start;
            for(Object object1: ((List)object0)) {
                if(object1 instanceof Long && this.parent.array[v] == ((long)(((Long)object1)))) {
                    ++v;
                    continue;
                }
                return false;
            }
            return true;
        }

        public Long get(int v) {
            return this.parent.get(v);
        }

        @Override
        public Object get(int v) {
            return this.get(v);
        }

        @Override
        public int hashCode() {
            return this.parent.hashCode();
        }

        // 去混淆评级： 低(20)
        @Override
        public int indexOf(Object object0) {
            return object0 instanceof Long ? this.parent.indexOf(((long)(((Long)object0)))) : -1;
        }

        // 去混淆评级： 低(20)
        @Override
        public int lastIndexOf(Object object0) {
            return object0 instanceof Long ? this.parent.lastIndexOf(((long)(((Long)object0)))) : -1;
        }

        @Override
        public int size() {
            return this.parent.length();
        }

        @Override
        public List subList(int v, int v1) {
            return this.parent.subArray(v, v1).asList();
        }

        @Override
        public String toString() {
            return this.parent.toString();
        }
    }

    private static final ImmutableLongArray EMPTY;
    private final long[] array;
    private final int end;
    private final transient int start;

    static {
        ImmutableLongArray.EMPTY = new ImmutableLongArray(new long[0]);
    }

    private ImmutableLongArray(long[] arr_v) {
        this(arr_v, 0, arr_v.length);
    }

    private ImmutableLongArray(long[] arr_v, int v, int v1) {
        super();
        this.array = arr_v;
        this.start = v;
        this.end = v1;
    }

    public ImmutableLongArray(long[] arr_v, int v, int v1, j j0) {
        this(arr_v, v, v1);
    }

    public List asList() {
        return new AsList(this, null);
    }

    public static k builder() {
        return new k(10);
    }

    public static k builder(int v) {
        j0.checkArgument(v >= 0, "Invalid initialCapacity: %s", v);
        return new k(v);
    }

    public boolean contains(long v) {
        return this.indexOf(v) >= 0;
    }

    // 去混淆评级： 低(20)
    public static ImmutableLongArray copyOf(Iterable iterable0) {
        return iterable0 instanceof Collection ? ImmutableLongArray.copyOf(((Collection)iterable0)) : ImmutableLongArray.builder().addAll(iterable0).build();
    }

    // 去混淆评级： 低(20)
    public static ImmutableLongArray copyOf(Collection collection0) {
        return collection0.isEmpty() ? ImmutableLongArray.EMPTY : new ImmutableLongArray(n.toArray(collection0));
    }

    public static ImmutableLongArray copyOf(long[] arr_v) {
        return arr_v.length == 0 ? ImmutableLongArray.EMPTY : new ImmutableLongArray(Arrays.copyOf(arr_v, arr_v.length));
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof ImmutableLongArray)) {
            return false;
        }
        if(this.length() != ((ImmutableLongArray)object0).length()) {
            return false;
        }
        for(int v = 0; v < this.length(); ++v) {
            if(this.get(v) != ((ImmutableLongArray)object0).get(v)) {
                return false;
            }
        }
        return true;
    }

    public long get(int v) {
        j0.checkElementIndex(v, this.length());
        return this.array[this.start + v];
    }

    @Override
    public int hashCode() {
        int v = this.start;
        int v1 = 1;
        while(v < this.end) {
            v1 = v1 * 0x1F + n.hashCode(this.array[v]);
            ++v;
        }
        return v1;
    }

    public int indexOf(long v) {
        for(int v1 = this.start; v1 < this.end; ++v1) {
            if(this.array[v1] == v) {
                return v1 - this.start;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.start;
    }

    private boolean isPartialView() {
        return this.start > 0 || this.end < this.array.length;
    }

    public int lastIndexOf(long v) {
        for(int v1 = this.end - 1; true; --v1) {
            int v2 = this.start;
            if(v1 < v2) {
                break;
            }
            if(this.array[v1] == v) {
                return v1 - v2;
            }
        }
        return -1;
    }

    public int length() {
        return this.end - this.start;
    }

    public static ImmutableLongArray of() {
        return ImmutableLongArray.EMPTY;
    }

    public static ImmutableLongArray of(long v) {
        return new ImmutableLongArray(new long[]{v});
    }

    public static ImmutableLongArray of(long v, long v1) {
        return new ImmutableLongArray(new long[]{v, v1});
    }

    public static ImmutableLongArray of(long v, long v1, long v2) {
        return new ImmutableLongArray(new long[]{v, v1, v2});
    }

    public static ImmutableLongArray of(long v, long v1, long v2, long v3) {
        return new ImmutableLongArray(new long[]{v, v1, v2, v3});
    }

    public static ImmutableLongArray of(long v, long v1, long v2, long v3, long v4) {
        return new ImmutableLongArray(new long[]{v, v1, v2, v3, v4});
    }

    public static ImmutableLongArray of(long v, long v1, long v2, long v3, long v4, long v5) {
        return new ImmutableLongArray(new long[]{v, v1, v2, v3, v4, v5});
    }

    public static ImmutableLongArray of(long v, long[] arr_v) {
        j0.checkArgument(arr_v.length <= 0x7FFFFFFE, "the total number of elements must fit in an int");
        long[] arr_v1 = new long[arr_v.length + 1];
        arr_v1[0] = v;
        System.arraycopy(arr_v, 0, arr_v1, 1, arr_v.length);
        return new ImmutableLongArray(arr_v1);
    }

    // 去混淆评级： 低(20)
    public Object readResolve() {
        return this.isEmpty() ? ImmutableLongArray.EMPTY : this;
    }

    public ImmutableLongArray subArray(int v, int v1) {
        j0.checkPositionIndexes(v, v1, this.length());
        return v == v1 ? ImmutableLongArray.EMPTY : new ImmutableLongArray(this.array, v + this.start, this.start + v1);
    }

    public long[] toArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override
    public String toString() {
        if(this.isEmpty()) {
            return "[]";
        }
        StringBuilder stringBuilder0 = new StringBuilder(this.length() * 5);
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

    // 去混淆评级： 低(20)
    public ImmutableLongArray trimmed() {
        return this.isPartialView() ? new ImmutableLongArray(this.toArray()) : this;
    }

    public Object writeReplace() {
        return this.trimmed();
    }
}

