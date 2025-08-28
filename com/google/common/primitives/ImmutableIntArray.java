package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

public final class ImmutableIntArray implements Serializable {
    static class AsList extends AbstractList implements Serializable, RandomAccess {
        private final ImmutableIntArray parent;

        private AsList(ImmutableIntArray immutableIntArray0) {
            super();
            this.parent = immutableIntArray0;
        }

        public AsList(ImmutableIntArray immutableIntArray0, h h0) {
            this(immutableIntArray0);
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
                if(object1 instanceof Integer && this.parent.array[v] == ((int)(((Integer)object1)))) {
                    ++v;
                    continue;
                }
                return false;
            }
            return true;
        }

        public Integer get(int v) {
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
            return object0 instanceof Integer ? this.parent.indexOf(((int)(((Integer)object0)))) : -1;
        }

        // 去混淆评级： 低(20)
        @Override
        public int lastIndexOf(Object object0) {
            return object0 instanceof Integer ? this.parent.lastIndexOf(((int)(((Integer)object0)))) : -1;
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

    private static final ImmutableIntArray EMPTY;
    private final int[] array;
    private final int end;
    private final transient int start;

    static {
        ImmutableIntArray.EMPTY = new ImmutableIntArray(new int[0]);
    }

    private ImmutableIntArray(int[] arr_v) {
        this(arr_v, 0, arr_v.length);
    }

    private ImmutableIntArray(int[] arr_v, int v, int v1) {
        super();
        this.array = arr_v;
        this.start = v;
        this.end = v1;
    }

    public ImmutableIntArray(int[] arr_v, int v, int v1, h h0) {
        this(arr_v, v, v1);
    }

    public List asList() {
        return new AsList(this, null);
    }

    public static i builder() {
        return new i(10);
    }

    public static i builder(int v) {
        j0.checkArgument(v >= 0, "Invalid initialCapacity: %s", v);
        return new i(v);
    }

    public boolean contains(int v) {
        return this.indexOf(v) >= 0;
    }

    // 去混淆评级： 低(20)
    public static ImmutableIntArray copyOf(Iterable iterable0) {
        return iterable0 instanceof Collection ? ImmutableIntArray.copyOf(((Collection)iterable0)) : ImmutableIntArray.builder().addAll(iterable0).build();
    }

    // 去混淆评级： 低(20)
    public static ImmutableIntArray copyOf(Collection collection0) {
        return collection0.isEmpty() ? ImmutableIntArray.EMPTY : new ImmutableIntArray(l.toArray(collection0));
    }

    public static ImmutableIntArray copyOf(int[] arr_v) {
        return arr_v.length == 0 ? ImmutableIntArray.EMPTY : new ImmutableIntArray(Arrays.copyOf(arr_v, arr_v.length));
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof ImmutableIntArray)) {
            return false;
        }
        if(this.length() != ((ImmutableIntArray)object0).length()) {
            return false;
        }
        for(int v = 0; v < this.length(); ++v) {
            if(this.get(v) != ((ImmutableIntArray)object0).get(v)) {
                return false;
            }
        }
        return true;
    }

    public int get(int v) {
        j0.checkElementIndex(v, this.length());
        return this.array[this.start + v];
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

    public int indexOf(int v) {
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

    public int lastIndexOf(int v) {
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

    public static ImmutableIntArray of() {
        return ImmutableIntArray.EMPTY;
    }

    public static ImmutableIntArray of(int v) {
        return new ImmutableIntArray(new int[]{v});
    }

    public static ImmutableIntArray of(int v, int v1) {
        return new ImmutableIntArray(new int[]{v, v1});
    }

    public static ImmutableIntArray of(int v, int v1, int v2) {
        return new ImmutableIntArray(new int[]{v, v1, v2});
    }

    public static ImmutableIntArray of(int v, int v1, int v2, int v3) {
        return new ImmutableIntArray(new int[]{v, v1, v2, v3});
    }

    public static ImmutableIntArray of(int v, int v1, int v2, int v3, int v4) {
        return new ImmutableIntArray(new int[]{v, v1, v2, v3, v4});
    }

    public static ImmutableIntArray of(int v, int v1, int v2, int v3, int v4, int v5) {
        return new ImmutableIntArray(new int[]{v, v1, v2, v3, v4, v5});
    }

    public static ImmutableIntArray of(int v, int[] arr_v) {
        j0.checkArgument(arr_v.length <= 0x7FFFFFFE, "the total number of elements must fit in an int");
        int[] arr_v1 = new int[arr_v.length + 1];
        arr_v1[0] = v;
        System.arraycopy(arr_v, 0, arr_v1, 1, arr_v.length);
        return new ImmutableIntArray(arr_v1);
    }

    // 去混淆评级： 低(20)
    public Object readResolve() {
        return this.isEmpty() ? ImmutableIntArray.EMPTY : this;
    }

    public ImmutableIntArray subArray(int v, int v1) {
        j0.checkPositionIndexes(v, v1, this.length());
        return v == v1 ? ImmutableIntArray.EMPTY : new ImmutableIntArray(this.array, v + this.start, this.start + v1);
    }

    public int[] toArray() {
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
    public ImmutableIntArray trimmed() {
        return this.isPartialView() ? new ImmutableIntArray(this.toArray()) : this;
    }

    public Object writeReplace() {
        return this.trimmed();
    }
}

