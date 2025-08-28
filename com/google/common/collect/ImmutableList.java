package com.google.common.collect;

import com.google.common.base.d0;
import com.google.common.base.j0;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public abstract class ImmutableList extends ImmutableCollection implements List, RandomAccess {
    static class ReverseImmutableList extends ImmutableList {
        private final transient ImmutableList forwardList;

        public ReverseImmutableList(ImmutableList immutableList0) {
            super();
            this.forwardList = immutableList0;
        }

        @Override  // com.google.common.collect.ImmutableList
        public boolean contains(Object object0) {
            return this.forwardList.contains(object0);
        }

        @Override
        public Object get(int v) {
            j0.checkElementIndex(v, this.size());
            return this.forwardList.get(this.reverseIndex(v));
        }

        @Override  // com.google.common.collect.ImmutableList
        public int indexOf(Object object0) {
            int v = this.forwardList.lastIndexOf(object0);
            return v < 0 ? -1 : this.reverseIndex(v);
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return this.forwardList.isPartialView();
        }

        @Override  // com.google.common.collect.ImmutableList
        public Iterator iterator() {
            return super.iterator();
        }

        @Override  // com.google.common.collect.ImmutableList
        public int lastIndexOf(Object object0) {
            int v = this.forwardList.indexOf(object0);
            return v < 0 ? -1 : this.reverseIndex(v);
        }

        @Override  // com.google.common.collect.ImmutableList
        public ListIterator listIterator() {
            return super.listIterator();
        }

        @Override  // com.google.common.collect.ImmutableList
        public ListIterator listIterator(int v) {
            return super.listIterator(v);
        }

        @Override  // com.google.common.collect.ImmutableList
        public ImmutableList reverse() {
            return this.forwardList;
        }

        private int reverseIndex(int v) {
            return this.size() - 1 - v;
        }

        private int reversePosition(int v) {
            return this.size() - v;
        }

        @Override
        public int size() {
            return this.forwardList.size();
        }

        @Override  // com.google.common.collect.ImmutableList
        public ImmutableList subList(int v, int v1) {
            j0.checkPositionIndexes(v, v1, this.size());
            return this.forwardList.subList(this.reversePosition(v1), this.reversePosition(v)).reverse();
        }

        @Override  // com.google.common.collect.ImmutableList
        public List subList(int v, int v1) {
            return this.subList(v, v1);
        }
    }

    static class SerializedForm implements Serializable {
        final Object[] elements;
        private static final long serialVersionUID;

        public SerializedForm(Object[] arr_object) {
            super();
            this.elements = arr_object;
        }

        public Object readResolve() {
            return ImmutableList.copyOf(this.elements);
        }
    }

    class SubList extends ImmutableList {
        final transient int length;
        final transient int offset;

        public SubList(ImmutableList immutableList0, int v, int v1) {
            ImmutableList.this = immutableList0;
            super();
            this.offset = v;
            this.length = v1;
        }

        @Override
        public Object get(int v) {
            j0.checkElementIndex(v, this.length);
            return ImmutableList.this.get(v + this.offset);
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public Object[] internalArray() {
            return ImmutableList.this.internalArray();
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public int internalArrayEnd() {
            return ImmutableList.this.internalArrayStart() + this.offset + this.length;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public int internalArrayStart() {
            return ImmutableList.this.internalArrayStart() + this.offset;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override  // com.google.common.collect.ImmutableList
        public Iterator iterator() {
            return super.iterator();
        }

        @Override  // com.google.common.collect.ImmutableList
        public ListIterator listIterator() {
            return super.listIterator();
        }

        @Override  // com.google.common.collect.ImmutableList
        public ListIterator listIterator(int v) {
            return super.listIterator(v);
        }

        @Override
        public int size() {
            return this.length;
        }

        @Override  // com.google.common.collect.ImmutableList
        public ImmutableList subList(int v, int v1) {
            j0.checkPositionIndexes(v, v1, this.length);
            return ImmutableList.this.subList(v + this.offset, v1 + this.offset);
        }

        @Override  // com.google.common.collect.ImmutableList
        public List subList(int v, int v1) {
            return this.subList(v, v1);
        }
    }

    private static final y7 EMPTY_ITR;

    static {
        ImmutableList.EMPTY_ITR = new Z(RegularImmutableList.EMPTY, 0);
    }

    public ImmutableList() {
        super();
    }

    @Override
    @Deprecated
    public final void add(int v, Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    @Deprecated
    public final boolean addAll(int v, Collection collection0) {
        throw new UnsupportedOperationException();
    }

    public static ImmutableList asImmutableList(Object[] arr_object) {
        return ImmutableList.asImmutableList(arr_object, arr_object.length);
    }

    public static ImmutableList asImmutableList(Object[] arr_object, int v) {
        return v == 0 ? ImmutableList.of() : new RegularImmutableList(arr_object, v);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    @Deprecated
    public final ImmutableList asList() {
        return this;
    }

    public static R1 builder() {
        return new R1();
    }

    public static R1 builderWithExpectedSize(int v) {
        V6.f(v, "expectedSize");
        return new R1(v);  // 初始化器: Lcom/google/common/collect/N1;-><init>(I)V
    }

    private static ImmutableList construct(Object[] arr_object) {
        B5.a(arr_object, arr_object.length);
        return ImmutableList.asImmutableList(arr_object);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean contains(Object object0) {
        return this.indexOf(object0) >= 0;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] arr_object, int v) {
        int v1 = this.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_object[v + v2] = this.get(v2);
        }
        return v + v1;
    }

    public static ImmutableList copyOf(Iterable iterable0) {
        j0.checkNotNull(iterable0);
        return iterable0 instanceof Collection ? ImmutableList.copyOf(((Collection)iterable0)) : ImmutableList.copyOf(iterable0.iterator());
    }

    public static ImmutableList copyOf(Collection collection0) {
        if(collection0 instanceof ImmutableCollection) {
            ImmutableList immutableList0 = ((ImmutableCollection)collection0).asList();
            return immutableList0.isPartialView() ? ImmutableList.asImmutableList(immutableList0.toArray()) : immutableList0;
        }
        return ImmutableList.construct(collection0.toArray());
    }

    public static ImmutableList copyOf(Iterator iterator0) {
        if(!iterator0.hasNext()) {
            return ImmutableList.of();
        }
        Object object0 = iterator0.next();
        return iterator0.hasNext() ? new R1().add(object0).addAll(iterator0).build() : ImmutableList.of(object0);
    }

    public static ImmutableList copyOf(Object[] arr_object) {
        return arr_object.length == 0 ? ImmutableList.of() : ImmutableList.construct(((Object[])arr_object.clone()));
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 != j0.checkNotNull(this)) {
            if(object0 instanceof List) {
                int v = this.size();
                if(v == ((List)object0).size()) {
                    if(((List)object0) instanceof RandomAccess) {
                        for(int v1 = 0; v1 < v; ++v1) {
                            if(!d0.equal(this.get(v1), ((List)object0).get(v1))) {
                                return false;
                            }
                        }
                        return true;
                    }
                    return S2.elementsEqual(this.iterator(), ((List)object0).iterator());
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        int v = this.size();
        int v1 = 1;
        for(int v2 = 0; v2 < v; ++v2) {
            v1 = this.get(v2).hashCode() + v1 * 0x1F;
        }
        return v1;
    }

    @Override
    public int indexOf(Object object0) {
        if(object0 != null) {
            int v = this.size();
            for(int v1 = 0; v1 < v; ++v1) {
                if(object0.equals(this.get(v1))) {
                    return v1;
                }
            }
        }
        return -1;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public x7 iterator() {
        return this.listIterator();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public Iterator iterator() {
        return this.iterator();
    }

    @Override
    public int lastIndexOf(Object object0) {
        if(object0 != null) {
            for(int v = this.size() - 1; v >= 0; --v) {
                if(object0.equals(this.get(v))) {
                    return v;
                }
            }
        }
        return -1;
    }

    public y7 listIterator() {
        return this.listIterator(0);
    }

    public y7 listIterator(int v) {
        j0.checkPositionIndex(v, this.size());
        return this.isEmpty() ? ImmutableList.EMPTY_ITR : new Z(this, v);
    }

    @Override
    public ListIterator listIterator() {
        return this.listIterator();
    }

    @Override
    public ListIterator listIterator(int v) {
        return this.listIterator(v);
    }

    public static ImmutableList of() {
        return RegularImmutableList.EMPTY;
    }

    public static ImmutableList of(Object object0) {
        return ImmutableList.construct(new Object[]{object0});
    }

    public static ImmutableList of(Object object0, Object object1) {
        return ImmutableList.construct(new Object[]{object0, object1});
    }

    public static ImmutableList of(Object object0, Object object1, Object object2) {
        return ImmutableList.construct(new Object[]{object0, object1, object2});
    }

    public static ImmutableList of(Object object0, Object object1, Object object2, Object object3) {
        return ImmutableList.construct(new Object[]{object0, object1, object2, object3});
    }

    public static ImmutableList of(Object object0, Object object1, Object object2, Object object3, Object object4) {
        return ImmutableList.construct(new Object[]{object0, object1, object2, object3, object4});
    }

    public static ImmutableList of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        return ImmutableList.construct(new Object[]{object0, object1, object2, object3, object4, object5});
    }

    public static ImmutableList of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6) {
        return ImmutableList.construct(new Object[]{object0, object1, object2, object3, object4, object5, object6});
    }

    public static ImmutableList of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        return ImmutableList.construct(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7});
    }

    public static ImmutableList of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8) {
        return ImmutableList.construct(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8});
    }

    public static ImmutableList of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9) {
        return ImmutableList.construct(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9});
    }

    public static ImmutableList of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10) {
        return ImmutableList.construct(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10});
    }

    @SafeVarargs
    public static ImmutableList of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object[] arr_object) {
        j0.checkArgument(arr_object.length <= 0x7FFFFFF3, "the total number of elements must fit in an int");
        Object[] arr_object1 = new Object[arr_object.length + 12];
        arr_object1[0] = object0;
        arr_object1[1] = object1;
        arr_object1[2] = object2;
        arr_object1[3] = object3;
        arr_object1[4] = object4;
        arr_object1[5] = object5;
        arr_object1[6] = object6;
        arr_object1[7] = object7;
        arr_object1[8] = object8;
        arr_object1[9] = object9;
        arr_object1[10] = object10;
        arr_object1[11] = object11;
        System.arraycopy(arr_object, 0, arr_object1, 12, arr_object.length);
        return ImmutableList.construct(arr_object1);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override
    @Deprecated
    public final Object remove(int v) {
        throw new UnsupportedOperationException();
    }

    public ImmutableList reverse() {
        return this.size() <= 1 ? this : new ReverseImmutableList(this);
    }

    @Override
    @Deprecated
    public final Object set(int v, Object object0) {
        throw new UnsupportedOperationException();
    }

    public static ImmutableList sortedCopyOf(Iterable iterable0) {
        Collection collection0 = iterable0 instanceof Collection ? ((Collection)iterable0) : p3.newArrayList(iterable0.iterator());
        Comparable[] arr_comparable = (Comparable[])collection0.toArray(new Comparable[0]);
        B5.a(arr_comparable, arr_comparable.length);
        Arrays.sort(arr_comparable);
        return ImmutableList.asImmutableList(arr_comparable);
    }

    public static ImmutableList sortedCopyOf(Comparator comparator0, Iterable iterable0) {
        j0.checkNotNull(comparator0);
        Collection collection0 = iterable0 instanceof Collection ? ((Collection)iterable0) : p3.newArrayList(iterable0.iterator());
        Object[] arr_object = collection0.toArray();
        B5.a(arr_object, arr_object.length);
        Arrays.sort(arr_object, comparator0);
        return ImmutableList.asImmutableList(arr_object);
    }

    public ImmutableList subList(int v, int v1) {
        j0.checkPositionIndexes(v, v1, this.size());
        int v2 = v1 - v;
        if(v2 == this.size()) {
            return this;
        }
        return v2 == 0 ? ImmutableList.of() : this.subListUnchecked(v, v1);
    }

    @Override
    public List subList(int v, int v1) {
        return this.subList(v, v1);
    }

    public ImmutableList subListUnchecked(int v, int v1) {
        return new SubList(this, v, v1 - v);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(this.toArray());
    }
}

