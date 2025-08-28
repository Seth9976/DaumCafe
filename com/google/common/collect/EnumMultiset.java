package com.google.common.collect;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import com.google.common.primitives.l;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

public final class EnumMultiset extends K implements Serializable {
    private transient int[] counts;
    private transient int distinctElements;
    private transient Enum[] enumConstants;
    private static final long serialVersionUID;
    private transient long size;
    private transient Class type;

    private EnumMultiset(Class class0) {
        super();
        this.type = class0;
        j0.checkArgument(class0.isEnum());
        Enum[] arr_enum = (Enum[])class0.getEnumConstants();
        this.enumConstants = arr_enum;
        this.counts = new int[arr_enum.length];
    }

    public static int access$210(EnumMultiset enumMultiset0) {
        int v = enumMultiset0.distinctElements;
        enumMultiset0.distinctElements = v - 1;
        return v;
    }

    public static long access$322(EnumMultiset enumMultiset0, long v) {
        long v1 = enumMultiset0.size - v;
        enumMultiset0.size = v1;
        return v1;
    }

    public int add(Enum enum0, int v) {
        this.checkIsE(enum0);
        V6.f(v, "occurrences");
        if(v == 0) {
            return this.count(enum0);
        }
        int v1 = enum0.ordinal();
        int v2 = this.counts[v1];
        long v3 = ((long)v2) + ((long)v);
        j0.checkArgument(Long.compare(v3, 0x7FFFFFFFL) <= 0, "too many occurrences: %s", v3);
        this.counts[v1] = (int)v3;
        if(v2 == 0) {
            ++this.distinctElements;
        }
        this.size += (long)v;
        return v2;
    }

    @Override  // com.google.common.collect.K
    public int add(Object object0, int v) {
        return this.add(((Enum)object0), v);
    }

    private void checkIsE(Object object0) {
        j0.checkNotNull(object0);
        if(this.isActuallyE(object0)) {
            return;
        }
        String s = String.valueOf(this.type);
        String s1 = String.valueOf(object0);
        throw new ClassCastException(a.n("Expected an ", s1.length() + (s.length() + 21), s, " but got ", s1));
    }

    @Override  // com.google.common.collect.K
    public void clear() {
        Arrays.fill(this.counts, 0);
        this.size = 0L;
        this.distinctElements = 0;
    }

    @Override  // com.google.common.collect.K
    public boolean contains(Object object0) {
        return super.contains(object0);
    }

    @Override  // com.google.common.collect.K
    public int count(Object object0) {
        return object0 == null || !this.isActuallyE(object0) ? 0 : this.counts[((Enum)object0).ordinal()];
    }

    public static EnumMultiset create(Class class0) {
        return new EnumMultiset(class0);
    }

    public static EnumMultiset create(Iterable iterable0) {
        Iterator iterator0 = iterable0.iterator();
        j0.checkArgument(iterator0.hasNext(), "EnumMultiset constructor passed empty Iterable");
        Object object0 = iterator0.next();
        EnumMultiset enumMultiset0 = new EnumMultiset(((Enum)object0).getDeclaringClass());
        D2.addAll(enumMultiset0, iterable0);
        return enumMultiset0;
    }

    public static EnumMultiset create(Iterable iterable0, Class class0) {
        EnumMultiset enumMultiset0 = EnumMultiset.create(class0);
        D2.addAll(enumMultiset0, iterable0);
        return enumMultiset0;
    }

    @Override  // com.google.common.collect.K
    public int distinctElements() {
        return this.distinctElements;
    }

    @Override  // com.google.common.collect.K
    public Iterator elementIterator() {
        return new L0(this, 0);
    }

    @Override  // com.google.common.collect.K
    public Set elementSet() {
        return super.elementSet();
    }

    @Override  // com.google.common.collect.K
    public Iterator entryIterator() {
        return new L0(this, 1);
    }

    @Override  // com.google.common.collect.K
    public Set entrySet() {
        return super.entrySet();
    }

    private boolean isActuallyE(Object object0) {
        if(object0 instanceof Enum) {
            int v = ((Enum)object0).ordinal();
            return v < this.enumConstants.length && this.enumConstants[v] == ((Enum)object0);
        }
        return false;
    }

    @Override  // com.google.common.collect.K
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Override  // com.google.common.collect.j5
    public Iterator iterator() {
        return y5.c(this);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        Class class0 = (Class)objectInputStream0.readObject();
        this.type = class0;
        Enum[] arr_enum = (Enum[])class0.getEnumConstants();
        this.enumConstants = arr_enum;
        this.counts = new int[arr_enum.length];
        V6.r(this, objectInputStream0, objectInputStream0.readInt());
    }

    @Override  // com.google.common.collect.K
    public int remove(Object object0, int v) {
        if(object0 != null && this.isActuallyE(object0)) {
            V6.f(v, "occurrences");
            if(v == 0) {
                return this.count(object0);
            }
            int v1 = ((Enum)object0).ordinal();
            int[] arr_v = this.counts;
            int v2 = arr_v[v1];
            if(v2 == 0) {
                return 0;
            }
            if(v2 <= v) {
                arr_v[v1] = 0;
                --this.distinctElements;
                this.size -= (long)v2;
                return v2;
            }
            arr_v[v1] = v2 - v;
            this.size -= (long)v;
            return v2;
        }
        return 0;
    }

    public int setCount(Enum enum0, int v) {
        this.checkIsE(enum0);
        V6.f(v, "count");
        int v1 = enum0.ordinal();
        int[] arr_v = this.counts;
        int v2 = arr_v[v1];
        arr_v[v1] = v;
        this.size += (long)(v - v2);
        if(v2 == 0 && v > 0) {
            ++this.distinctElements;
            return v2;
        }
        if(v2 > 0 && v == 0) {
            --this.distinctElements;
        }
        return v2;
    }

    @Override  // com.google.common.collect.K
    public int setCount(Object object0, int v) {
        return this.setCount(((Enum)object0), v);
    }

    @Override  // com.google.common.collect.K
    public boolean setCount(Object object0, int v, int v1) {
        return super.setCount(object0, v, v1);
    }

    @Override  // com.google.common.collect.j5
    public int size() {
        return l.saturatedCast(this.size);
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeObject(this.type);
        V6.A(this, objectOutputStream0);
    }
}

