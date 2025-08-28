package com.google.common.collect;

import com.google.common.base.d0;
import com.google.common.base.j0;
import com.google.common.base.z;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public final class HashBiMap extends AbstractMap implements f0, Serializable {
    static class Inverse extends AbstractMap implements f0, Serializable {
        private final HashBiMap forward;
        private transient Set inverseEntrySet;

        public Inverse(HashBiMap hashBiMap0) {
            super();
            this.forward = hashBiMap0;
        }

        @Override
        public void clear() {
            this.forward.clear();
        }

        @Override
        public boolean containsKey(Object object0) {
            return this.forward.containsValue(object0);
        }

        @Override
        public boolean containsValue(Object object0) {
            return this.forward.containsKey(object0);
        }

        @Override
        public Set entrySet() {
            Set set0 = this.inverseEntrySet;
            if(set0 == null) {
                set0 = new F1(this.forward);  // 初始化器: Lcom/google/common/collect/J1;-><init>(Lcom/google/common/collect/HashBiMap;)V
                this.inverseEntrySet = set0;
            }
            return set0;
        }

        @Override  // com.google.common.collect.f0
        public Object forcePut(Object object0, Object object1) {
            return this.forward.putInverse(object0, object1, true);
        }

        @Override
        public Object get(Object object0) {
            return this.forward.getInverse(object0);
        }

        @Override  // com.google.common.collect.f0
        public f0 inverse() {
            return this.forward;
        }

        @Override
        public Set keySet() {
            return this.forward.values();
        }

        @Override  // com.google.common.collect.f0
        public Object put(Object object0, Object object1) {
            return this.forward.putInverse(object0, object1, false);
        }

        private void readObject(ObjectInputStream objectInputStream0) {
            objectInputStream0.defaultReadObject();
            this.forward.inverse = this;
        }

        @Override
        public Object remove(Object object0) {
            return this.forward.removeInverse(object0);
        }

        @Override
        public int size() {
            return this.forward.size;
        }

        @Override  // com.google.common.collect.f0
        public Collection values() {
            return this.values();
        }

        @Override  // com.google.common.collect.f0
        public Set values() {
            return this.forward.keySet();
        }
    }

    private static final int ABSENT = -1;
    private static final int ENDPOINT = -2;
    private transient Set entrySet;
    private transient int firstInInsertionOrder;
    private transient int[] hashTableKToV;
    private transient int[] hashTableVToK;
    private transient f0 inverse;
    private transient Set keySet;
    transient Object[] keys;
    private transient int lastInInsertionOrder;
    transient int modCount;
    private transient int[] nextInBucketKToV;
    private transient int[] nextInBucketVToK;
    private transient int[] nextInInsertionOrder;
    private transient int[] prevInInsertionOrder;
    transient int size;
    private transient Set valueSet;
    transient Object[] values;

    private HashBiMap(int v) {
        super();
        this.init(v);
    }

    public static void access$200(HashBiMap hashBiMap0, int v, Object object0, boolean z) {
        hashBiMap0.replaceValueInEntry(v, object0, z);
    }

    public static void access$400(HashBiMap hashBiMap0, int v, Object object0, boolean z) {
        hashBiMap0.replaceKeyInEntry(v, object0, z);
    }

    private int bucket(int v) {
        return v & this.hashTableKToV.length - 1;
    }

    @Override
    public void clear() {
        Arrays.fill(this.keys, 0, this.size, null);
        Arrays.fill(this.values, 0, this.size, null);
        Arrays.fill(this.hashTableKToV, -1);
        Arrays.fill(this.hashTableVToK, -1);
        Arrays.fill(this.nextInBucketKToV, 0, this.size, -1);
        Arrays.fill(this.nextInBucketVToK, 0, this.size, -1);
        Arrays.fill(this.prevInInsertionOrder, 0, this.size, -1);
        Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
        this.size = 0;
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        ++this.modCount;
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.findEntryByKey(object0) != -1;
    }

    @Override
    public boolean containsValue(Object object0) {
        return this.findEntryByValue(object0) != -1;
    }

    public static HashBiMap create() {
        return HashBiMap.create(16);
    }

    public static HashBiMap create(int v) {
        return new HashBiMap(v);
    }

    public static HashBiMap create(Map map0) {
        HashBiMap hashBiMap0 = HashBiMap.create(map0.size());
        hashBiMap0.putAll(map0);
        return hashBiMap0;
    }

    private static int[] createFilledWithAbsent(int v) {
        int[] arr_v = new int[v];
        Arrays.fill(arr_v, -1);
        return arr_v;
    }

    private void deleteFromTableKToV(int v, int v1) {
        j0.checkArgument(v != -1);
        int v2 = this.bucket(v1);
        int[] arr_v = this.hashTableKToV;
        int v3 = arr_v[v2];
        if(v3 == v) {
            int[] arr_v1 = this.nextInBucketKToV;
            arr_v[v2] = arr_v1[v];
            arr_v1[v] = -1;
            return;
        }
        for(int v4 = this.nextInBucketKToV[v3]; true; v4 = this.nextInBucketKToV[v3]) {
            int v5 = v3;
            v3 = v4;
            int v6 = v5;
            if(v3 == -1) {
                break;
            }
            if(v3 == v) {
                int[] arr_v2 = this.nextInBucketKToV;
                arr_v2[v6] = arr_v2[v];
                arr_v2[v] = -1;
                return;
            }
        }
        String s = String.valueOf(this.keys[v]);
        throw new AssertionError(z.k(s.length() + 0x20, "Expected to find entry with key ", s));
    }

    private void deleteFromTableVToK(int v, int v1) {
        j0.checkArgument(v != -1);
        int v2 = this.bucket(v1);
        int[] arr_v = this.hashTableVToK;
        int v3 = arr_v[v2];
        if(v3 == v) {
            int[] arr_v1 = this.nextInBucketVToK;
            arr_v[v2] = arr_v1[v];
            arr_v1[v] = -1;
            return;
        }
        for(int v4 = this.nextInBucketVToK[v3]; true; v4 = this.nextInBucketVToK[v3]) {
            int v5 = v3;
            v3 = v4;
            int v6 = v5;
            if(v3 == -1) {
                break;
            }
            if(v3 == v) {
                int[] arr_v2 = this.nextInBucketVToK;
                arr_v2[v6] = arr_v2[v];
                arr_v2[v] = -1;
                return;
            }
        }
        String s = String.valueOf(this.values[v]);
        throw new AssertionError(z.k(s.length() + 34, "Expected to find entry with value ", s));
    }

    private void ensureCapacity(int v) {
        int[] arr_v = this.nextInBucketKToV;
        if(arr_v.length < v) {
            int v1 = O1.a(arr_v.length, v);
            this.keys = Arrays.copyOf(this.keys, v1);
            this.values = Arrays.copyOf(this.values, v1);
            this.nextInBucketKToV = HashBiMap.expandAndFillWithAbsent(this.nextInBucketKToV, v1);
            this.nextInBucketVToK = HashBiMap.expandAndFillWithAbsent(this.nextInBucketVToK, v1);
            this.prevInInsertionOrder = HashBiMap.expandAndFillWithAbsent(this.prevInInsertionOrder, v1);
            this.nextInInsertionOrder = HashBiMap.expandAndFillWithAbsent(this.nextInInsertionOrder, v1);
        }
        if(this.hashTableKToV.length < v) {
            int v2 = V6.j(1.0, v);
            this.hashTableKToV = HashBiMap.createFilledWithAbsent(v2);
            this.hashTableVToK = HashBiMap.createFilledWithAbsent(v2);
            for(int v3 = 0; v3 < this.size; ++v3) {
                int v4 = this.bucket(V6.u(this.keys[v3]));
                int[] arr_v1 = this.hashTableKToV;
                this.nextInBucketKToV[v3] = arr_v1[v4];
                arr_v1[v4] = v3;
                int v5 = this.bucket(V6.u(this.values[v3]));
                int[] arr_v2 = this.hashTableVToK;
                this.nextInBucketVToK[v3] = arr_v2[v5];
                arr_v2[v5] = v3;
            }
        }
    }

    @Override
    public Set entrySet() {
        Set set0 = this.entrySet;
        if(set0 == null) {
            set0 = new E1(this);
            this.entrySet = set0;
        }
        return set0;
    }

    private static int[] expandAndFillWithAbsent(int[] arr_v, int v) {
        int[] arr_v1 = Arrays.copyOf(arr_v, v);
        Arrays.fill(arr_v1, arr_v.length, v, -1);
        return arr_v1;
    }

    public int findEntry(Object object0, int v, int[] arr_v, int[] arr_v1, Object[] arr_object) {
        for(int v1 = arr_v[this.bucket(v)]; v1 != -1; v1 = arr_v1[v1]) {
            if(d0.equal(arr_object[v1], object0)) {
                return v1;
            }
        }
        return -1;
    }

    public int findEntryByKey(Object object0) {
        return this.findEntryByKey(object0, V6.u(object0));
    }

    public int findEntryByKey(Object object0, int v) {
        return this.findEntry(object0, v, this.hashTableKToV, this.nextInBucketKToV, this.keys);
    }

    public int findEntryByValue(Object object0) {
        return this.findEntryByValue(object0, V6.u(object0));
    }

    public int findEntryByValue(Object object0, int v) {
        return this.findEntry(object0, v, this.hashTableVToK, this.nextInBucketVToK, this.values);
    }

    @Override  // com.google.common.collect.f0
    public Object forcePut(Object object0, Object object1) {
        return this.put(object0, object1, true);
    }

    @Override
    public Object get(Object object0) {
        int v = this.findEntryByKey(object0);
        return v == -1 ? null : this.values[v];
    }

    public Object getInverse(Object object0) {
        int v = this.findEntryByValue(object0);
        return v == -1 ? null : this.keys[v];
    }

    public void init(int v) {
        V6.f(v, "expectedSize");
        int v1 = V6.j(1.0, v);
        this.size = 0;
        this.keys = new Object[v];
        this.values = new Object[v];
        this.hashTableKToV = HashBiMap.createFilledWithAbsent(v1);
        this.hashTableVToK = HashBiMap.createFilledWithAbsent(v1);
        this.nextInBucketKToV = HashBiMap.createFilledWithAbsent(v);
        this.nextInBucketVToK = HashBiMap.createFilledWithAbsent(v);
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.prevInInsertionOrder = HashBiMap.createFilledWithAbsent(v);
        this.nextInInsertionOrder = HashBiMap.createFilledWithAbsent(v);
    }

    private void insertIntoTableKToV(int v, int v1) {
        j0.checkArgument(v != -1);
        int v2 = this.bucket(v1);
        int[] arr_v = this.hashTableKToV;
        this.nextInBucketKToV[v] = arr_v[v2];
        arr_v[v2] = v;
    }

    private void insertIntoTableVToK(int v, int v1) {
        j0.checkArgument(v != -1);
        int v2 = this.bucket(v1);
        int[] arr_v = this.hashTableVToK;
        this.nextInBucketVToK[v] = arr_v[v2];
        arr_v[v2] = v;
    }

    @Override  // com.google.common.collect.f0
    public f0 inverse() {
        f0 f00 = this.inverse;
        if(f00 == null) {
            f00 = new Inverse(this);
            this.inverse = f00;
        }
        return f00;
    }

    @Override
    public Set keySet() {
        Set set0 = this.keySet;
        if(set0 == null) {
            set0 = new G1(this);
            this.keySet = set0;
        }
        return set0;
    }

    private void moveEntryToIndex(int v, int v1) {
        int v13;
        int v8;
        if(v == v1) {
            return;
        }
        int v2 = this.prevInInsertionOrder[v];
        int v3 = this.nextInInsertionOrder[v];
        this.setSucceeds(v2, v1);
        this.setSucceeds(v1, v3);
        Object[] arr_object = this.keys;
        Object object0 = arr_object[v];
        Object[] arr_object1 = this.values;
        Object object1 = arr_object1[v];
        arr_object[v1] = object0;
        arr_object1[v1] = object1;
        int v4 = this.bucket(V6.u(object0));
        int[] arr_v = this.hashTableKToV;
        int v5 = arr_v[v4];
        if(v5 == v) {
            arr_v[v4] = v1;
        }
        else {
            for(int v6 = this.nextInBucketKToV[v5]; true; v6 = this.nextInBucketKToV[v5]) {
                int v7 = v5;
                v5 = v6;
                v8 = v7;
                if(v5 == v) {
                    break;
                }
            }
            this.nextInBucketKToV[v8] = v1;
        }
        int[] arr_v1 = this.nextInBucketKToV;
        arr_v1[v1] = arr_v1[v];
        arr_v1[v] = -1;
        int v9 = this.bucket(V6.u(object1));
        int[] arr_v2 = this.hashTableVToK;
        int v10 = arr_v2[v9];
        if(v10 == v) {
            arr_v2[v9] = v1;
        }
        else {
            for(int v11 = this.nextInBucketVToK[v10]; true; v11 = this.nextInBucketVToK[v10]) {
                int v12 = v10;
                v10 = v11;
                v13 = v12;
                if(v10 == v) {
                    break;
                }
            }
            this.nextInBucketVToK[v13] = v1;
        }
        int[] arr_v3 = this.nextInBucketVToK;
        arr_v3[v1] = arr_v3[v];
        arr_v3[v] = -1;
    }

    @Override  // com.google.common.collect.f0
    public Object put(Object object0, Object object1) {
        return this.put(object0, object1, false);
    }

    public Object put(Object object0, Object object1, boolean z) {
        int v = V6.u(object0);
        int v1 = this.findEntryByKey(object0, v);
        if(v1 != -1) {
            Object object2 = this.values[v1];
            if(d0.equal(object2, object1)) {
                return object1;
            }
            this.replaceValueInEntry(v1, object1, z);
            return object2;
        }
        int v2 = V6.u(object1);
        int v3 = this.findEntryByValue(object1, v2);
        if(!z) {
            j0.checkArgument(v3 == -1, "Value already present: %s", object1);
        }
        else if(v3 != -1) {
            this.removeEntryValueHashKnown(v3, v2);
        }
        this.ensureCapacity(this.size + 1);
        int v4 = this.size;
        this.keys[v4] = object0;
        this.values[v4] = object1;
        this.insertIntoTableKToV(v4, v);
        this.insertIntoTableVToK(this.size, v2);
        this.setSucceeds(this.lastInInsertionOrder, this.size);
        this.setSucceeds(this.size, -2);
        ++this.size;
        ++this.modCount;
        return null;
    }

    public Object putInverse(Object object0, Object object1, boolean z) {
        int v = V6.u(object0);
        int v1 = this.findEntryByValue(object0, v);
        if(v1 != -1) {
            Object object2 = this.keys[v1];
            if(d0.equal(object2, object1)) {
                return object1;
            }
            this.replaceKeyInEntry(v1, object1, z);
            return object2;
        }
        int v2 = this.lastInInsertionOrder;
        int v3 = V6.u(object1);
        int v4 = this.findEntryByKey(object1, v3);
        if(!z) {
            j0.checkArgument(v4 == -1, "Key already present: %s", object1);
        }
        else if(v4 != -1) {
            v2 = this.prevInInsertionOrder[v4];
            this.removeEntryKeyHashKnown(v4, v3);
        }
        this.ensureCapacity(this.size + 1);
        int v5 = this.size;
        this.keys[v5] = object1;
        this.values[v5] = object0;
        this.insertIntoTableKToV(v5, v3);
        this.insertIntoTableVToK(this.size, v);
        int v6 = v2 == -2 ? this.firstInInsertionOrder : this.nextInInsertionOrder[v2];
        this.setSucceeds(v2, this.size);
        this.setSucceeds(this.size, v6);
        ++this.size;
        ++this.modCount;
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        int v = objectInputStream0.readInt();
        this.init(16);
        V6.p(this, objectInputStream0, v);
    }

    @Override
    public Object remove(Object object0) {
        int v = V6.u(object0);
        int v1 = this.findEntryByKey(object0, v);
        if(v1 == -1) {
            return null;
        }
        Object object1 = this.values[v1];
        this.removeEntryKeyHashKnown(v1, v);
        return object1;
    }

    private void removeEntry(int v, int v1, int v2) {
        j0.checkArgument(v != -1);
        this.deleteFromTableKToV(v, v1);
        this.deleteFromTableVToK(v, v2);
        this.setSucceeds(this.prevInInsertionOrder[v], this.nextInInsertionOrder[v]);
        this.moveEntryToIndex(this.size - 1, v);
        int v3 = this.size;
        this.keys[v3 - 1] = null;
        this.values[v3 - 1] = null;
        this.size = v3 - 1;
        ++this.modCount;
    }

    public void removeEntry(int v) {
        this.removeEntryKeyHashKnown(v, V6.u(this.keys[v]));
    }

    public void removeEntryKeyHashKnown(int v, int v1) {
        this.removeEntry(v, v1, V6.u(this.values[v]));
    }

    public void removeEntryValueHashKnown(int v, int v1) {
        this.removeEntry(v, V6.u(this.keys[v]), v1);
    }

    public Object removeInverse(Object object0) {
        int v = V6.u(object0);
        int v1 = this.findEntryByValue(object0, v);
        if(v1 == -1) {
            return null;
        }
        Object object1 = this.keys[v1];
        this.removeEntryValueHashKnown(v1, v);
        return object1;
    }

    private void replaceKeyInEntry(int v, Object object0, boolean z) {
        int v4;
        j0.checkArgument(v != -1);
        int v1 = V6.u(object0);
        int v2 = this.findEntryByKey(object0, v1);
        int v3 = this.lastInInsertionOrder;
        if(v2 == -1) {
            v4 = -2;
        }
        else {
            if(!z) {
                goto label_12;
            }
            v3 = this.prevInInsertionOrder[v2];
            v4 = this.nextInInsertionOrder[v2];
            this.removeEntryKeyHashKnown(v2, v1);
            if(v == this.size) {
                v = v2;
                goto label_15;
            label_12:
                String s = String.valueOf(object0);
                throw new IllegalArgumentException(z.k(s.length() + 28, "Key already present in map: ", s));
            }
        }
    label_15:
        if(v3 == v) {
            v3 = this.prevInInsertionOrder[v];
        }
        else if(v3 == this.size) {
            v3 = v2;
        }
        if(v4 == v) {
            v2 = this.nextInInsertionOrder[v];
        }
        else if(v4 != this.size) {
            v2 = v4;
        }
        this.setSucceeds(this.prevInInsertionOrder[v], this.nextInInsertionOrder[v]);
        this.deleteFromTableKToV(v, V6.u(this.keys[v]));
        this.keys[v] = object0;
        this.insertIntoTableKToV(v, V6.u(object0));
        this.setSucceeds(v3, v);
        this.setSucceeds(v, v2);
    }

    private void replaceValueInEntry(int v, Object object0, boolean z) {
        j0.checkArgument(v != -1);
        int v1 = V6.u(object0);
        int v2 = this.findEntryByValue(object0, v1);
        if(v2 != -1) {
            if(!z) {
                goto label_9;
            }
            this.removeEntryValueHashKnown(v2, v1);
            if(v == this.size) {
                v = v2;
                this.deleteFromTableVToK(v, V6.u(this.values[v]));
                this.values[v] = object0;
                this.insertIntoTableVToK(v, v1);
                return;
            label_9:
                String s = String.valueOf(object0);
                throw new IllegalArgumentException(z.k(s.length() + 30, "Value already present in map: ", s));
            }
        }
        this.deleteFromTableVToK(v, V6.u(this.values[v]));
        this.values[v] = object0;
        this.insertIntoTableVToK(v, v1);
    }

    private void setSucceeds(int v, int v1) {
        if(v == -2) {
            this.firstInInsertionOrder = v1;
        }
        else {
            this.nextInInsertionOrder[v] = v1;
        }
        if(v1 == -2) {
            this.lastInInsertionOrder = v;
            return;
        }
        this.prevInInsertionOrder[v1] = v;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override  // com.google.common.collect.f0
    public Collection values() {
        return this.values();
    }

    @Override  // com.google.common.collect.f0
    public Set values() {
        Set set0 = this.valueSet;
        if(set0 == null) {
            set0 = new H1(this);
            this.valueSet = set0;
        }
        return set0;
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        V6.y(this, objectOutputStream0);
    }
}

