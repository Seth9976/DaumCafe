package com.google.common.collect;

import com.google.common.base.d0;
import com.google.common.base.j0;
import com.google.common.primitives.l;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

class CompactHashSet extends AbstractSet implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    transient Object[] elements;
    private transient int[] entries;
    private transient int metadata;
    private transient int size;
    private transient Object table;

    public CompactHashSet() {
        super();
        this.init(3);
    }

    public CompactHashSet(int v) {
        super();
        this.init(v);
    }

    @Override
    public boolean add(Object object0) {
        if(this.needsAllocArrays()) {
            this.allocArrays();
        }
        Set set0 = this.delegateOrNull();
        if(set0 != null) {
            return set0.add(object0);
        }
        int[] arr_v = this.requireEntries();
        Object[] arr_object = this.requireElements();
        int v = this.size;
        int v1 = V6.u(object0);
        int v2 = this.hashTableMask();
        int v3 = v1 & v2;
        int v4 = V6.v(v3, this.requireTable());
        if(v4 == 0) {
            if(v + 1 > v2) {
                v2 = this.resizeTable(v2, V6.o(v2), v1, v);
                goto label_32;
            }
            V6.w(this.requireTable(), v3, v + 1);
            goto label_32;
        }
        int v5 = ~v2;
        int v6 = 0;
        while(true) {
            int v7 = arr_v[v4 - 1];
            if((v7 & v5) == (v1 & v5) && d0.equal(object0, arr_object[v4 - 1])) {
                return false;
            }
            int v8 = v7 & v2;
            ++v6;
            if(v8 == 0) {
                if(v6 >= 9) {
                    return this.convertToHashFloodingResistantImplementation().add(object0);
                }
                if(v + 1 > v2) {
                    v2 = this.resizeTable(v2, V6.o(v2), v1, v);
                }
                else {
                    arr_v[v4 - 1] = v7 & ~v2 | v + 1 & v2;
                }
            label_32:
                this.resizeMeMaybe(v + 1);
                this.insertEntry(v, object0, v1, v2);
                this.size = v + 1;
                this.incrementModCount();
                return true;
            }
            v4 = v8;
        }
    }

    public int adjustAfterRemove(int v, int v1) {
        return v - 1;
    }

    public int allocArrays() {
        j0.checkState(this.needsAllocArrays(), "Arrays already allocated");
        int v = this.metadata;
        int v1 = V6.x(v);
        this.table = V6.k(v1);
        this.setHashTableMask(v1 - 1);
        this.entries = new int[v];
        this.elements = new Object[v];
        return v;
    }

    @Override
    public void clear() {
        if(this.needsAllocArrays()) {
            return;
        }
        this.incrementModCount();
        Set set0 = this.delegateOrNull();
        if(set0 != null) {
            this.metadata = l.constrainToRange(this.size(), 3, 0x3FFFFFFF);
            set0.clear();
            this.table = null;
            this.size = 0;
            return;
        }
        Arrays.fill(this.requireElements(), 0, this.size, null);
        Object object0 = this.requireTable();
        if(object0 instanceof byte[]) {
            Arrays.fill(((byte[])object0), 0);
        }
        else if(object0 instanceof short[]) {
            Arrays.fill(((short[])object0), 0);
        }
        else {
            Arrays.fill(((int[])object0), 0);
        }
        Arrays.fill(this.requireEntries(), 0, this.size, 0);
        this.size = 0;
    }

    @Override
    public boolean contains(Object object0) {
        if(this.needsAllocArrays()) {
            return false;
        }
        Set set0 = this.delegateOrNull();
        if(set0 != null) {
            return set0.contains(object0);
        }
        int v = V6.u(object0);
        int v1 = this.hashTableMask();
        int v2 = V6.v(v & v1, this.requireTable());
        if(v2 == 0) {
            return false;
        }
        do {
            int v3 = this.entry(v2 - 1);
            if((v3 & ~v1) == (v & ~v1) && d0.equal(object0, this.element(v2 - 1))) {
                return true;
            }
            v2 = v3 & v1;
        }
        while(v2 != 0);
        return false;
    }

    public Set convertToHashFloodingResistantImplementation() {
        Set set0 = this.createHashFloodingResistantDelegate(this.hashTableMask() + 1);
        for(int v = this.firstEntryIndex(); v >= 0; v = this.getSuccessor(v)) {
            set0.add(this.element(v));
        }
        this.table = set0;
        this.entries = null;
        this.elements = null;
        this.incrementModCount();
        return set0;
    }

    public static CompactHashSet create() {
        return new CompactHashSet();
    }

    public static CompactHashSet create(Collection collection0) {
        CompactHashSet compactHashSet0 = CompactHashSet.createWithExpectedSize(collection0.size());
        compactHashSet0.addAll(collection0);
        return compactHashSet0;
    }

    @SafeVarargs
    public static CompactHashSet create(Object[] arr_object) {
        CompactHashSet compactHashSet0 = CompactHashSet.createWithExpectedSize(arr_object.length);
        Collections.addAll(compactHashSet0, arr_object);
        return compactHashSet0;
    }

    private Set createHashFloodingResistantDelegate(int v) {
        return new LinkedHashSet(v, 1.0f);
    }

    public static CompactHashSet createWithExpectedSize(int v) {
        return new CompactHashSet(v);
    }

    // 去混淆评级： 低(20)
    public Set delegateOrNull() {
        return this.table instanceof Set ? ((Set)this.table) : null;
    }

    private Object element(int v) {
        return this.requireElements()[v];
    }

    private int entry(int v) {
        return this.requireEntries()[v];
    }

    // 去混淆评级： 低(20)
    public int firstEntryIndex() {
        return this.isEmpty() ? -1 : 0;
    }

    public int getSuccessor(int v) {
        return v + 1 < this.size ? v + 1 : -1;
    }

    private int hashTableMask() {
        return (1 << (this.metadata & 0x1F)) - 1;
    }

    public void incrementModCount() {
        this.metadata += 0x20;
    }

    public void init(int v) {
        j0.checkArgument(v >= 0, "Expected size must be >= 0");
        this.metadata = l.constrainToRange(v, 1, 0x3FFFFFFF);
    }

    public void insertEntry(int v, Object object0, int v1, int v2) {
        this.setEntry(v, v1 & ~v2);
        this.setElement(v, object0);
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    public boolean isUsingHashFloodingResistance() {
        return this.delegateOrNull() != null;
    }

    @Override
    public Iterator iterator() {
        Set set0 = this.delegateOrNull();
        return set0 != null ? set0.iterator() : new u0(this);
    }

    public void moveLastEntry(int v, int v1) {
        int v5;
        Object object0 = this.requireTable();
        int[] arr_v = this.requireEntries();
        Object[] arr_object = this.requireElements();
        int v2 = this.size();
        if(v < v2 - 1) {
            Object object1 = arr_object[v2 - 1];
            arr_object[v] = object1;
            arr_object[v2 - 1] = null;
            arr_v[v] = arr_v[v2 - 1];
            arr_v[v2 - 1] = 0;
            int v3 = V6.u(object1) & v1;
            int v4 = V6.v(v3, object0);
            if(v4 == v2) {
                V6.w(object0, v3, v + 1);
                return;
            }
            while(true) {
                v5 = arr_v[v4 - 1];
                int v6 = v5 & v1;
                if(v6 == v2) {
                    break;
                }
                v4 = v6;
            }
            arr_v[v4 - 1] = v5 & ~v1 | v + 1 & v1;
            return;
        }
        arr_object[v] = null;
        arr_v[v] = 0;
    }

    public boolean needsAllocArrays() {
        return this.table == null;
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        int v = objectInputStream0.readInt();
        if(v < 0) {
            throw new InvalidObjectException("Invalid size: " + v);
        }
        this.init(v);
        for(int v1 = 0; v1 < v; ++v1) {
            this.add(objectInputStream0.readObject());
        }
    }

    @Override
    public boolean remove(Object object0) {
        if(this.needsAllocArrays()) {
            return false;
        }
        Set set0 = this.delegateOrNull();
        if(set0 != null) {
            return set0.remove(object0);
        }
        int v = this.hashTableMask();
        int v1 = V6.s(object0, null, v, this.requireTable(), this.requireEntries(), this.requireElements(), null);
        if(v1 == -1) {
            return false;
        }
        this.moveLastEntry(v1, v);
        --this.size;
        this.incrementModCount();
        return true;
    }

    private Object[] requireElements() {
        Object[] arr_object = this.elements;
        Objects.requireNonNull(arr_object);
        return arr_object;
    }

    private int[] requireEntries() {
        int[] arr_v = this.entries;
        Objects.requireNonNull(arr_v);
        return arr_v;
    }

    private Object requireTable() {
        Object object0 = this.table;
        Objects.requireNonNull(object0);
        return object0;
    }

    public void resizeEntries(int v) {
        this.entries = Arrays.copyOf(this.requireEntries(), v);
        this.elements = Arrays.copyOf(this.requireElements(), v);
    }

    private void resizeMeMaybe(int v) {
        int[] arr_v = this.requireEntries();
        if(v > arr_v.length) {
            int v1 = Math.min(0x3FFFFFFF, Math.max(1, arr_v.length >>> 1) + arr_v.length | 1);
            if(v1 != arr_v.length) {
                this.resizeEntries(v1);
            }
        }
    }

    private int resizeTable(int v, int v1, int v2, int v3) {
        Object object0 = V6.k(v1);
        if(v3 != 0) {
            V6.w(object0, v2 & v1 - 1, v3 + 1);
        }
        Object object1 = this.requireTable();
        int[] arr_v = this.requireEntries();
        for(int v4 = 0; v4 <= v; ++v4) {
            for(int v5 = V6.v(v4, object1); v5 != 0; v5 = v6 & v) {
                int v6 = arr_v[v5 - 1];
                int v7 = ~v & v6 | v4;
                int v8 = v7 & v1 - 1;
                int v9 = V6.v(v8, object0);
                V6.w(object0, v8, v5);
                arr_v[v5 - 1] = v7 & ~(v1 - 1) | v9 & v1 - 1;
            }
        }
        this.table = object0;
        this.setHashTableMask(v1 - 1);
        return v1 - 1;
    }

    private void setElement(int v, Object object0) {
        this.requireElements()[v] = object0;
    }

    private void setEntry(int v, int v1) {
        this.requireEntries()[v] = v1;
    }

    private void setHashTableMask(int v) {
        this.metadata = this.metadata & 0xFFFFFFE0 | 0x20 - Integer.numberOfLeadingZeros(v) & 0x1F;
    }

    @Override
    public int size() {
        Set set0 = this.delegateOrNull();
        return set0 == null ? this.size : set0.size();
    }

    @Override
    public Object[] toArray() {
        if(this.needsAllocArrays()) {
            return new Object[0];
        }
        Set set0 = this.delegateOrNull();
        return set0 == null ? Arrays.copyOf(this.requireElements(), this.size) : set0.toArray();
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        if(this.needsAllocArrays()) {
            if(arr_object.length > 0) {
                arr_object[0] = null;
            }
            return arr_object;
        }
        Set set0 = this.delegateOrNull();
        if(set0 != null) {
            return set0.toArray(arr_object);
        }
        Object[] arr_object1 = this.requireElements();
        int v = this.size;
        j0.checkPositionIndexes(0, v, arr_object1.length);
        if(arr_object.length < v) {
            arr_object = B5.newArray(arr_object, v);
        }
        else if(arr_object.length > v) {
            arr_object[v] = null;
        }
        System.arraycopy(arr_object1, 0, arr_object, 0, v);
        return arr_object;
    }

    public void trimToSize() {
        if(this.needsAllocArrays()) {
            return;
        }
        Set set0 = this.delegateOrNull();
        if(set0 != null) {
            Set set1 = this.createHashFloodingResistantDelegate(this.size());
            set1.addAll(set0);
            this.table = set1;
            return;
        }
        int v = this.size;
        if(v < this.requireEntries().length) {
            this.resizeEntries(v);
        }
        int v1 = V6.x(v);
        int v2 = this.hashTableMask();
        if(v1 < v2) {
            this.resizeTable(v2, v1, 0, 0);
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeInt(this.size());
        for(Object object0: this) {
            objectOutputStream0.writeObject(object0);
        }
    }
}

