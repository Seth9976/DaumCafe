package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

public final class ImmutableDoubleArray implements Serializable {
    static class AsList extends AbstractList implements Serializable, RandomAccess {
        private final ImmutableDoubleArray parent;

        private AsList(ImmutableDoubleArray immutableDoubleArray0) {
            super();
            this.parent = immutableDoubleArray0;
        }

        public AsList(ImmutableDoubleArray immutableDoubleArray0, f f0) {
            this(immutableDoubleArray0);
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
                if(object1 instanceof Double && ImmutableDoubleArray.areEqual(this.parent.array[v], ((double)(((Double)object1))))) {
                    ++v;
                    continue;
                }
                return false;
            }
            return true;
        }

        public Double get(int v) {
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
            return object0 instanceof Double ? this.parent.indexOf(((double)(((Double)object0)))) : -1;
        }

        // 去混淆评级： 低(20)
        @Override
        public int lastIndexOf(Object object0) {
            return object0 instanceof Double ? this.parent.lastIndexOf(((double)(((Double)object0)))) : -1;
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

    private static final ImmutableDoubleArray EMPTY;
    private final double[] array;
    private final int end;
    private final transient int start;

    static {
        ImmutableDoubleArray.EMPTY = new ImmutableDoubleArray(new double[0]);
    }

    private ImmutableDoubleArray(double[] arr_f) {
        this(arr_f, 0, arr_f.length);
    }

    private ImmutableDoubleArray(double[] arr_f, int v, int v1) {
        super();
        this.array = arr_f;
        this.start = v;
        this.end = v1;
    }

    public ImmutableDoubleArray(double[] arr_f, int v, int v1, f f0) {
        this(arr_f, v, v1);
    }

    private static boolean areEqual(double f, double f1) {
        return Double.doubleToLongBits(f) == Double.doubleToLongBits(f1);
    }

    public List asList() {
        return new AsList(this, null);
    }

    public static g builder() {
        return new g(10);
    }

    public static g builder(int v) {
        j0.checkArgument(v >= 0, "Invalid initialCapacity: %s", v);
        return new g(v);
    }

    public boolean contains(double f) {
        return this.indexOf(f) >= 0;
    }

    // 去混淆评级： 低(20)
    public static ImmutableDoubleArray copyOf(Iterable iterable0) {
        return iterable0 instanceof Collection ? ImmutableDoubleArray.copyOf(((Collection)iterable0)) : ImmutableDoubleArray.builder().addAll(iterable0).build();
    }

    // 去混淆评级： 低(20)
    public static ImmutableDoubleArray copyOf(Collection collection0) {
        return collection0.isEmpty() ? ImmutableDoubleArray.EMPTY : new ImmutableDoubleArray(d.toArray(collection0));
    }

    public static ImmutableDoubleArray copyOf(double[] arr_f) {
        return arr_f.length == 0 ? ImmutableDoubleArray.EMPTY : new ImmutableDoubleArray(Arrays.copyOf(arr_f, arr_f.length));
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof ImmutableDoubleArray)) {
            return false;
        }
        if(this.length() != ((ImmutableDoubleArray)object0).length()) {
            return false;
        }
        for(int v = 0; v < this.length(); ++v) {
            if(!ImmutableDoubleArray.areEqual(this.get(v), ((ImmutableDoubleArray)object0).get(v))) {
                return false;
            }
        }
        return true;
    }

    public double get(int v) {
        j0.checkElementIndex(v, this.length());
        return this.array[this.start + v];
    }

    @Override
    public int hashCode() {
        int v = this.start;
        int v1 = 1;
        while(v < this.end) {
            v1 = v1 * 0x1F + d.hashCode(this.array[v]);
            ++v;
        }
        return v1;
    }

    public int indexOf(double f) {
        for(int v = this.start; v < this.end; ++v) {
            if(ImmutableDoubleArray.areEqual(this.array[v], f)) {
                return v - this.start;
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

    public int lastIndexOf(double f) {
        for(int v = this.end - 1; v >= this.start; --v) {
            if(ImmutableDoubleArray.areEqual(this.array[v], f)) {
                return v - this.start;
            }
        }
        return -1;
    }

    public int length() {
        return this.end - this.start;
    }

    public static ImmutableDoubleArray of() {
        return ImmutableDoubleArray.EMPTY;
    }

    public static ImmutableDoubleArray of(double f) {
        return new ImmutableDoubleArray(new double[]{f});
    }

    public static ImmutableDoubleArray of(double f, double f1) {
        return new ImmutableDoubleArray(new double[]{f, f1});
    }

    public static ImmutableDoubleArray of(double f, double f1, double f2) {
        return new ImmutableDoubleArray(new double[]{f, f1, f2});
    }

    public static ImmutableDoubleArray of(double f, double f1, double f2, double f3) {
        return new ImmutableDoubleArray(new double[]{f, f1, f2, f3});
    }

    public static ImmutableDoubleArray of(double f, double f1, double f2, double f3, double f4) {
        return new ImmutableDoubleArray(new double[]{f, f1, f2, f3, f4});
    }

    public static ImmutableDoubleArray of(double f, double f1, double f2, double f3, double f4, double f5) {
        return new ImmutableDoubleArray(new double[]{f, f1, f2, f3, f4, f5});
    }

    public static ImmutableDoubleArray of(double f, double[] arr_f) {
        j0.checkArgument(arr_f.length <= 0x7FFFFFFE, "the total number of elements must fit in an int");
        double[] arr_f1 = new double[arr_f.length + 1];
        arr_f1[0] = f;
        System.arraycopy(arr_f, 0, arr_f1, 1, arr_f.length);
        return new ImmutableDoubleArray(arr_f1);
    }

    // 去混淆评级： 低(20)
    public Object readResolve() {
        return this.isEmpty() ? ImmutableDoubleArray.EMPTY : this;
    }

    public ImmutableDoubleArray subArray(int v, int v1) {
        j0.checkPositionIndexes(v, v1, this.length());
        return v == v1 ? ImmutableDoubleArray.EMPTY : new ImmutableDoubleArray(this.array, v + this.start, this.start + v1);
    }

    public double[] toArray() {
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
    public ImmutableDoubleArray trimmed() {
        return this.isPartialView() ? new ImmutableDoubleArray(this.toArray()) : this;
    }

    public Object writeReplace() {
        return this.trimmed();
    }
}

