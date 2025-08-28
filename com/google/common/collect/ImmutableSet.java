package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

public abstract class ImmutableSet extends ImmutableCollection implements Set {
    static class SerializedForm implements Serializable {
        final Object[] elements;
        private static final long serialVersionUID;

        public SerializedForm(Object[] arr_object) {
            super();
            this.elements = arr_object;
        }

        public Object readResolve() {
            return ImmutableSet.copyOf(this.elements);
        }
    }

    private static final int CUTOFF = 0x2CCCCCCC;
    private static final double DESIRED_LOAD_FACTOR = 0.7;
    static final int MAX_TABLE_SIZE = 0x40000000;
    private transient ImmutableList asList;

    public ImmutableSet() {
        super();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public ImmutableList asList() {
        ImmutableList immutableList0 = this.asList;
        if(immutableList0 == null) {
            immutableList0 = this.createAsList();
            this.asList = immutableList0;
        }
        return immutableList0;
    }

    public static j2 builder() {
        return new j2();
    }

    public static j2 builderWithExpectedSize(int v) {
        V6.f(v, "expectedSize");
        j2 j20 = new j2(v);  // 初始化器: Lcom/google/common/collect/N1;-><init>(I)V
        j20.d = new Object[ImmutableSet.chooseTableSize(v)];
        return j20;
    }

    public static int chooseTableSize(int v) {
        int v1 = Math.max(v, 2);
        boolean z = true;
        if(v1 < 0x2CCCCCCC) {
            int v2;
            for(v2 = Integer.highestOneBit(v1 - 1) << 1; ((double)v2) * 0.7 < ((double)v1); v2 <<= 1) {
            }
            return v2;
        }
        if(v1 >= 0x40000000) {
            z = false;
        }
        j0.checkArgument(z, "collection too large");
        return 0x40000000;
    }

    private static ImmutableSet construct(int v, Object[] arr_object) {
        switch(v) {
            case 0: {
                return ImmutableSet.of();
            }
            case 1: {
                Object object3 = arr_object[0];
                Objects.requireNonNull(object3);
                return ImmutableSet.of(object3);
            }
            default: {
                int v1 = ImmutableSet.chooseTableSize(v);
                Object[] arr_object1 = new Object[v1];
                int v3 = 0;
                int v4 = 0;
                for(int v2 = 0; v2 < v; ++v2) {
                    Object object0 = arr_object[v2];
                    if(object0 == null) {
                        throw new NullPointerException("at index " + v2);
                    }
                    int v5 = object0.hashCode();
                    for(int v6 = V6.t(v5); true; ++v6) {
                        int v7 = v6 & v1 - 1;
                        Object object1 = arr_object1[v7];
                        if(object1 == null) {
                            arr_object[v4] = object0;
                            arr_object1[v7] = object0;
                            v3 += v5;
                            ++v4;
                            break;
                        }
                        if(object1.equals(object0)) {
                            break;
                        }
                    }
                }
                Arrays.fill(arr_object, v4, v, null);
                if(v4 == 1) {
                    Object object2 = arr_object[0];
                    Objects.requireNonNull(object2);
                    return new SingletonImmutableSet(object2);
                }
                if(ImmutableSet.chooseTableSize(v4) < v1 / 2) {
                    return ImmutableSet.construct(v4, arr_object);
                }
                if(ImmutableSet.shouldTrim(v4, arr_object.length)) {
                    arr_object = Arrays.copyOf(arr_object, v4);
                }
                return new RegularImmutableSet(arr_object, v3, arr_object1, v1 - 1, v4);
            }
        }
    }

    // 去混淆评级： 低(20)
    public static ImmutableSet copyOf(Iterable iterable0) {
        return iterable0 instanceof Collection ? ImmutableSet.copyOf(((Collection)iterable0)) : ImmutableSet.copyOf(iterable0.iterator());
    }

    public static ImmutableSet copyOf(Collection collection0) {
        if(collection0 instanceof ImmutableSet && !(collection0 instanceof SortedSet) && !((ImmutableSet)collection0).isPartialView()) {
            return (ImmutableSet)collection0;
        }
        Object[] arr_object = collection0.toArray();
        return ImmutableSet.construct(arr_object.length, arr_object);
    }

    public static ImmutableSet copyOf(Iterator iterator0) {
        if(!iterator0.hasNext()) {
            return ImmutableSet.of();
        }
        Object object0 = iterator0.next();
        return iterator0.hasNext() ? new j2().add(object0).addAll(iterator0).build() : ImmutableSet.of(object0);
    }

    public static ImmutableSet copyOf(Object[] arr_object) {
        switch(arr_object.length) {
            case 0: {
                return ImmutableSet.of();
            }
            case 1: {
                return ImmutableSet.of(arr_object[0]);
            }
            default: {
                Object[] arr_object1 = (Object[])arr_object.clone();
                return ImmutableSet.construct(arr_object.length, arr_object1);
            }
        }
    }

    public ImmutableList createAsList() {
        return ImmutableList.asImmutableList(this.toArray());
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof ImmutableSet) || !this.isHashCodeFast() || !((ImmutableSet)object0).isHashCodeFast() || this.hashCode() == object0.hashCode() ? m6.a(this, object0) : false;
    }

    @Override
    public int hashCode() {
        return m6.b(this);
    }

    public boolean isHashCodeFast() {
        return false;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public abstract x7 iterator();

    @Override  // com.google.common.collect.ImmutableCollection
    public Iterator iterator() {
        return this.iterator();
    }

    public static ImmutableSet of() {
        return RegularImmutableSet.EMPTY;
    }

    public static ImmutableSet of(Object object0) {
        return new SingletonImmutableSet(object0);
    }

    public static ImmutableSet of(Object object0, Object object1) {
        return ImmutableSet.construct(2, new Object[]{object0, object1});
    }

    public static ImmutableSet of(Object object0, Object object1, Object object2) {
        return ImmutableSet.construct(3, new Object[]{object0, object1, object2});
    }

    public static ImmutableSet of(Object object0, Object object1, Object object2, Object object3) {
        return ImmutableSet.construct(4, new Object[]{object0, object1, object2, object3});
    }

    public static ImmutableSet of(Object object0, Object object1, Object object2, Object object3, Object object4) {
        return ImmutableSet.construct(5, new Object[]{object0, object1, object2, object3, object4});
    }

    @SafeVarargs
    public static ImmutableSet of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object[] arr_object) {
        j0.checkArgument(arr_object.length <= 0x7FFFFFF9, "the total number of elements must fit in an int");
        Object[] arr_object1 = new Object[arr_object.length + 6];
        arr_object1[0] = object0;
        arr_object1[1] = object1;
        arr_object1[2] = object2;
        arr_object1[3] = object3;
        arr_object1[4] = object4;
        arr_object1[5] = object5;
        System.arraycopy(arr_object, 0, arr_object1, 6, arr_object.length);
        return ImmutableSet.construct(arr_object.length + 6, arr_object1);
    }

    private static boolean shouldTrim(int v, int v1) {
        return v < (v1 >> 1) + (v1 >> 2);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(this.toArray());
    }
}

