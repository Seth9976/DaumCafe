package com.google.common.collect;

import com.google.common.base.d0;
import com.google.common.base.j0;
import com.google.common.primitives.l;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

class CompactHashMap extends AbstractMap implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    private static final Object NOT_FOUND;
    transient int[] entries;
    private transient Set entrySetView;
    private transient Set keySetView;
    transient Object[] keys;
    private transient int metadata;
    private transient int size;
    private transient Object table;
    transient Object[] values;
    private transient Collection valuesView;

    static {
        CompactHashMap.NOT_FOUND = new Object();
    }

    public CompactHashMap() {
        super();
        this.init(3);
    }

    public CompactHashMap(int v) {
        super();
        this.init(v);
    }

    public static int access$1210(CompactHashMap compactHashMap0) {
        int v = compactHashMap0.size;
        compactHashMap0.size = v - 1;
        return v;
    }

    public void accessEntry(int v) {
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
        this.keys = new Object[v];
        this.values = new Object[v];
        return v;
    }

    @Override
    public void clear() {
        if(this.needsAllocArrays()) {
            return;
        }
        this.incrementModCount();
        Map map0 = this.delegateOrNull();
        if(map0 != null) {
            this.metadata = l.constrainToRange(this.size(), 3, 0x3FFFFFFF);
            map0.clear();
            this.table = null;
            this.size = 0;
            return;
        }
        Arrays.fill(this.requireKeys(), 0, this.size, null);
        Arrays.fill(this.requireValues(), 0, this.size, null);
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
    public boolean containsKey(Object object0) {
        Map map0 = this.delegateOrNull();
        return map0 == null ? this.indexOf(object0) != -1 : map0.containsKey(object0);
    }

    @Override
    public boolean containsValue(Object object0) {
        Map map0 = this.delegateOrNull();
        if(map0 != null) {
            return map0.containsValue(object0);
        }
        for(int v = 0; v < this.size; ++v) {
            if(d0.equal(object0, this.value(v))) {
                return true;
            }
        }
        return false;
    }

    public Map convertToHashFloodingResistantImplementation() {
        Map map0 = this.createHashFloodingResistantDelegate(this.hashTableMask() + 1);
        for(int v = this.firstEntryIndex(); v >= 0; v = this.getSuccessor(v)) {
            map0.put(this.key(v), this.value(v));
        }
        this.table = map0;
        this.entries = null;
        this.keys = null;
        this.values = null;
        this.incrementModCount();
        return map0;
    }

    public static CompactHashMap create() {
        return new CompactHashMap();
    }

    public Set createEntrySet() {
        return new p0(this);
    }

    public Map createHashFloodingResistantDelegate(int v) {
        return new LinkedHashMap(v, 1.0f);
    }

    public Set createKeySet() {
        return new r0(this);
    }

    public Collection createValues() {
        return new t0(this);
    }

    public static CompactHashMap createWithExpectedSize(int v) {
        return new CompactHashMap(v);
    }

    // 去混淆评级： 低(20)
    public Map delegateOrNull() {
        return this.table instanceof Map ? ((Map)this.table) : null;
    }

    private int entry(int v) {
        return this.requireEntries()[v];
    }

    @Override
    public Set entrySet() {
        Set set0 = this.entrySetView;
        if(set0 == null) {
            set0 = this.createEntrySet();
            this.entrySetView = set0;
        }
        return set0;
    }

    public Iterator entrySetIterator() {
        Map map0 = this.delegateOrNull();
        return map0 != null ? map0.entrySet().iterator() : new o0(this, 1);
    }

    // 去混淆评级： 低(20)
    public int firstEntryIndex() {
        return this.isEmpty() ? -1 : 0;
    }

    @Override
    public Object get(Object object0) {
        Map map0 = this.delegateOrNull();
        if(map0 != null) {
            return map0.get(object0);
        }
        int v = this.indexOf(object0);
        if(v == -1) {
            return null;
        }
        this.accessEntry(v);
        return this.value(v);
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

    private int indexOf(Object object0) {
        if(this.needsAllocArrays()) {
            return -1;
        }
        int v = V6.u(object0);
        int v1 = this.hashTableMask();
        int v2 = V6.v(v & v1, this.requireTable());
        if(v2 == 0) {
            return -1;
        }
        do {
            int v3 = this.entry(v2 - 1);
            if((v3 & ~v1) == (v & ~v1) && d0.equal(object0, this.key(v2 - 1))) {
                return v2 - 1;
            }
            v2 = v3 & v1;
        }
        while(v2 != 0);
        return -1;
    }

    public void init(int v) {
        j0.checkArgument(v >= 0, "Expected size must be >= 0");
        this.metadata = l.constrainToRange(v, 1, 0x3FFFFFFF);
    }

    public void insertEntry(int v, Object object0, Object object1, int v1, int v2) {
        this.setEntry(v, v1 & ~v2);
        this.setKey(v, object0);
        this.setValue(v, object1);
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    private Object key(int v) {
        return this.requireKeys()[v];
    }

    @Override
    public Set keySet() {
        Set set0 = this.keySetView;
        if(set0 == null) {
            set0 = this.createKeySet();
            this.keySetView = set0;
        }
        return set0;
    }

    public Iterator keySetIterator() {
        Map map0 = this.delegateOrNull();
        return map0 != null ? map0.keySet().iterator() : new o0(this, 0);
    }

    public void moveLastEntry(int v, int v1) {
        int v5;
        Object object0 = this.requireTable();
        int[] arr_v = this.requireEntries();
        Object[] arr_object = this.requireKeys();
        Object[] arr_object1 = this.requireValues();
        int v2 = this.size();
        if(v < v2 - 1) {
            Object object1 = arr_object[v2 - 1];
            arr_object[v] = object1;
            arr_object1[v] = arr_object1[v2 - 1];
            arr_object[v2 - 1] = null;
            arr_object1[v2 - 1] = null;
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
        arr_object1[v] = null;
        arr_v[v] = 0;
    }

    public boolean needsAllocArrays() {
        return this.table == null;
    }

    @Override
    public Object put(Object object0, Object object1) {
        int v5;
        if(this.needsAllocArrays()) {
            this.allocArrays();
        }
        Map map0 = this.delegateOrNull();
        if(map0 != null) {
            return map0.put(object0, object1);
        }
        int[] arr_v = this.requireEntries();
        Object[] arr_object = this.requireKeys();
        Object[] arr_object1 = this.requireValues();
        int v = this.size;
        int v1 = V6.u(object0);
        int v2 = this.hashTableMask();
        int v3 = v1 & v2;
        int v4 = V6.v(v3, this.requireTable());
        if(v4 == 0) {
            if(v + 1 > v2) {
                v5 = this.resizeTable(v2, V6.o(v2), v1, v);
                goto label_37;
            }
            V6.w(this.requireTable(), v3, v + 1);
            v5 = v2;
            goto label_37;
        }
        int v6 = 0;
        while(true) {
            int v7 = arr_v[v4 - 1];
            if((v7 & ~v2) == (v1 & ~v2) && d0.equal(object0, arr_object[v4 - 1])) {
                Object object2 = arr_object1[v4 - 1];
                arr_object1[v4 - 1] = object1;
                this.accessEntry(v4 - 1);
                return object2;
            }
            int v8 = v7 & v2;
            ++v6;
            if(v8 == 0) {
                if(v6 >= 9) {
                    return this.convertToHashFloodingResistantImplementation().put(object0, object1);
                }
                if(v + 1 > v2) {
                    v5 = this.resizeTable(v2, V6.o(v2), v1, v);
                }
                else {
                    arr_v[v4 - 1] = v7 & ~v2 | v + 1 & v2;
                    v5 = v2;
                }
            label_37:
                this.resizeMeMaybe(v + 1);
                this.insertEntry(v, object0, object1, v1, v5);
                this.size = v + 1;
                this.incrementModCount();
                return null;
            }
            v4 = v8;
        }
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        int v = objectInputStream0.readInt();
        if(v < 0) {
            throw new InvalidObjectException("Invalid size: " + v);
        }
        this.init(v);
        for(int v1 = 0; v1 < v; ++v1) {
            this.put(objectInputStream0.readObject(), objectInputStream0.readObject());
        }
    }

    @Override
    public Object remove(Object object0) {
        Map map0 = this.delegateOrNull();
        if(map0 != null) {
            return map0.remove(object0);
        }
        Object object1 = this.removeHelper(object0);
        return object1 == CompactHashMap.NOT_FOUND ? null : object1;
    }

    private Object removeHelper(Object object0) {
        if(this.needsAllocArrays()) {
            return CompactHashMap.NOT_FOUND;
        }
        int v = this.hashTableMask();
        int v1 = V6.s(object0, null, v, this.requireTable(), this.requireEntries(), this.requireKeys(), null);
        if(v1 == -1) {
            return CompactHashMap.NOT_FOUND;
        }
        Object object1 = this.value(v1);
        this.moveLastEntry(v1, v);
        --this.size;
        this.incrementModCount();
        return object1;
    }

    private int[] requireEntries() {
        int[] arr_v = this.entries;
        Objects.requireNonNull(arr_v);
        return arr_v;
    }

    private Object[] requireKeys() {
        Object[] arr_object = this.keys;
        Objects.requireNonNull(arr_object);
        return arr_object;
    }

    private Object requireTable() {
        Object object0 = this.table;
        Objects.requireNonNull(object0);
        return object0;
    }

    private Object[] requireValues() {
        Object[] arr_object = this.values;
        Objects.requireNonNull(arr_object);
        return arr_object;
    }

    public void resizeEntries(int v) {
        this.entries = Arrays.copyOf(this.requireEntries(), v);
        this.keys = Arrays.copyOf(this.requireKeys(), v);
        this.values = Arrays.copyOf(this.requireValues(), v);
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

    private void setEntry(int v, int v1) {
        this.requireEntries()[v] = v1;
    }

    private void setHashTableMask(int v) {
        this.metadata = this.metadata & 0xFFFFFFE0 | 0x20 - Integer.numberOfLeadingZeros(v) & 0x1F;
    }

    private void setKey(int v, Object object0) {
        this.requireKeys()[v] = object0;
    }

    private void setValue(int v, Object object0) {
        this.requireValues()[v] = object0;
    }

    @Override
    public int size() {
        Map map0 = this.delegateOrNull();
        return map0 == null ? this.size : map0.size();
    }

    public void trimToSize() {
        if(this.needsAllocArrays()) {
            return;
        }
        Map map0 = this.delegateOrNull();
        if(map0 != null) {
            Map map1 = this.createHashFloodingResistantDelegate(this.size());
            map1.putAll(map0);
            this.table = map1;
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

    private Object value(int v) {
        return this.requireValues()[v];
    }

    @Override
    public Collection values() {
        Collection collection0 = this.valuesView;
        if(collection0 == null) {
            collection0 = this.createValues();
            this.valuesView = collection0;
        }
        return collection0;
    }

    public Iterator valuesIterator() {
        Map map0 = this.delegateOrNull();
        return map0 != null ? map0.values().iterator() : new o0(this, 2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeInt(this.size());
        Iterator iterator0 = this.entrySetIterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            objectOutputStream0.writeObject(((Map.Entry)object0).getKey());
            objectOutputStream0.writeObject(((Map.Entry)object0).getValue());
        }
    }
}

