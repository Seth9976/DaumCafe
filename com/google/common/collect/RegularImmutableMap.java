package com.google.common.collect;

import com.google.common.base.j0;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Objects;

final class RegularImmutableMap extends ImmutableMap {
    static class EntrySet extends ImmutableSet {
        private final transient Object[] alternatingKeysAndValues;
        private final transient int keyOffset;
        private final transient ImmutableMap map;
        private final transient int size;

        public EntrySet(ImmutableMap immutableMap0, Object[] arr_object, int v, int v1) {
            super();
            this.map = immutableMap0;
            this.alternatingKeysAndValues = arr_object;
            this.keyOffset = v;
            this.size = v1;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean contains(Object object0) {
            if(object0 instanceof Map.Entry) {
                Object object1 = ((Map.Entry)object0).getKey();
                Object object2 = ((Map.Entry)object0).getValue();
                return object2 != null && object2.equals(this.map.get(object1));
            }
            return false;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] arr_object, int v) {
            return this.asList().copyIntoArray(arr_object, v);
        }

        @Override  // com.google.common.collect.ImmutableSet
        public ImmutableList createAsList() {
            return new ImmutableList() {
                {
                    EntrySet.this = regularImmutableMap$EntrySet0;
                    super();
                }

                @Override
                public Object get(int v) {
                    return this.get(v);
                }

                public Map.Entry get(int v) {
                    j0.checkElementIndex(v, EntrySet.this.size);
                    Object object0 = EntrySet.this.alternatingKeysAndValues[EntrySet.this.keyOffset + v * 2];
                    Objects.requireNonNull(object0);
                    Object object1 = EntrySet.this.alternatingKeysAndValues[v * 2 + (EntrySet.this.keyOffset ^ 1)];
                    Objects.requireNonNull(object1);
                    return new AbstractMap.SimpleImmutableEntry(object0, object1);
                }

                @Override  // com.google.common.collect.ImmutableCollection
                public boolean isPartialView() {
                    return true;
                }

                @Override
                public int size() {
                    return EntrySet.this.size;
                }
            };
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override  // com.google.common.collect.ImmutableSet
        public x7 iterator() {
            return this.asList().iterator();
        }

        @Override  // com.google.common.collect.ImmutableSet
        public Iterator iterator() {
            return this.iterator();
        }

        @Override
        public int size() {
            return this.size;
        }
    }

    static final class KeySet extends ImmutableSet {
        private final transient ImmutableList list;
        private final transient ImmutableMap map;

        public KeySet(ImmutableMap immutableMap0, ImmutableList immutableList0) {
            super();
            this.map = immutableMap0;
            this.list = immutableList0;
        }

        @Override  // com.google.common.collect.ImmutableSet
        public ImmutableList asList() {
            return this.list;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean contains(Object object0) {
            return this.map.get(object0) != null;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] arr_object, int v) {
            return this.asList().copyIntoArray(arr_object, v);
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override  // com.google.common.collect.ImmutableSet
        public x7 iterator() {
            return this.asList().iterator();
        }

        @Override  // com.google.common.collect.ImmutableSet
        public Iterator iterator() {
            return this.iterator();
        }

        @Override
        public int size() {
            return this.map.size();
        }
    }

    static final class KeysOrValuesAsList extends ImmutableList {
        private final transient Object[] alternatingKeysAndValues;
        private final transient int offset;
        private final transient int size;

        public KeysOrValuesAsList(Object[] arr_object, int v, int v1) {
            super();
            this.alternatingKeysAndValues = arr_object;
            this.offset = v;
            this.size = v1;
        }

        @Override
        public Object get(int v) {
            j0.checkElementIndex(v, this.size);
            Object object0 = this.alternatingKeysAndValues[v * 2 + this.offset];
            Objects.requireNonNull(object0);
            return object0;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override
        public int size() {
            return this.size;
        }
    }

    private static final byte ABSENT = -1;
    private static final int BYTE_MASK = 0xFF;
    private static final int BYTE_MAX_SIZE = 0x80;
    static final ImmutableMap EMPTY = null;
    private static final int SHORT_MASK = 0xFFFF;
    private static final int SHORT_MAX_SIZE = 0x8000;
    final transient Object[] alternatingKeysAndValues;
    private final transient Object hashTable;
    private static final long serialVersionUID;
    private final transient int size;

    static {
        RegularImmutableMap.EMPTY = new RegularImmutableMap(null, new Object[0], 0);
    }

    private RegularImmutableMap(Object object0, Object[] arr_object, int v) {
        super();
        this.hashTable = object0;
        this.alternatingKeysAndValues = arr_object;
        this.size = v;
    }

    public static RegularImmutableMap create(int v, Object[] arr_object) {
        return RegularImmutableMap.create(v, arr_object, null);
    }

    public static RegularImmutableMap create(int v, Object[] arr_object, V1 v10) {
        if(v == 0) {
            return (RegularImmutableMap)RegularImmutableMap.EMPTY;
        }
        if(v == 1) {
            Objects.requireNonNull(arr_object[0]);
            Objects.requireNonNull(arr_object[1]);
            return new RegularImmutableMap(null, arr_object, 1);
        }
        j0.checkPositionIndex(v, arr_object.length >> 1);
        Object object0 = RegularImmutableMap.createHashTable(arr_object, v, ImmutableSet.chooseTableSize(v), 0);
        if(object0 instanceof Object[]) {
            U1 u10 = (U1)((Object[])object0)[2];
            if(v10 == null) {
                throw u10.a();
            }
            v10.e = u10;
            Object object1 = ((Object[])object0)[0];
            int v1 = (int)(((Integer)((Object[])object0)[1]));
            return new RegularImmutableMap(object1, Arrays.copyOf(arr_object, v1 * 2), v1);
        }
        return new RegularImmutableMap(object0, arr_object, v);
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableSet createEntrySet() {
        return new EntrySet(this, this.alternatingKeysAndValues, 0, this.size);
    }

    private static Object createHashTable(Object[] arr_object, int v, int v1, int v2) {
        Object object0 = null;
        if(v == 1) {
            Objects.requireNonNull(arr_object[v2]);
            Objects.requireNonNull(arr_object[v2 ^ 1]);
            return null;
        }
        if(v1 <= 0x80) {
            byte[] arr_b = new byte[v1];
            Arrays.fill(arr_b, -1);
            int v4 = 0;
            for(int v3 = 0; v3 < v; ++v3) {
                int v5 = v3 * 2 + v2;
                int v6 = v4 * 2 + v2;
                Object object1 = arr_object[v5];
                Objects.requireNonNull(object1);
                Object object2 = arr_object[v5 ^ 1];
                Objects.requireNonNull(object2);
                for(int v7 = V6.t(object1.hashCode()); true; v7 = v8 + 1) {
                    int v8 = v7 & v1 - 1;
                    int v9 = arr_b[v8] & 0xFF;
                    if(v9 == 0xFF) {
                        arr_b[v8] = (byte)v6;
                        if(v4 < v3) {
                            arr_object[v6] = object1;
                            arr_object[v6 ^ 1] = object2;
                        }
                        ++v4;
                        break;
                    }
                    if(object1.equals(arr_object[v9])) {
                        Object object3 = arr_object[v9 ^ 1];
                        Objects.requireNonNull(object3);
                        object0 = new U1(object1, object2, object3);
                        arr_object[v9 ^ 1] = object2;
                        break;
                    }
                }
            }
            return v4 != v ? new Object[]{arr_b, v4, object0} : arr_b;
        }
        if(v1 <= 0x8000) {
            short[] arr_v = new short[v1];
            Arrays.fill(arr_v, -1);
            int v11 = 0;
            for(int v10 = 0; v10 < v; ++v10) {
                int v12 = v10 * 2 + v2;
                int v13 = v11 * 2 + v2;
                Object object4 = arr_object[v12];
                Objects.requireNonNull(object4);
                Object object5 = arr_object[v12 ^ 1];
                Objects.requireNonNull(object5);
                for(int v14 = V6.t(object4.hashCode()); true; v14 = v15 + 1) {
                    int v15 = v14 & v1 - 1;
                    int v16 = arr_v[v15] & 0xFFFF;
                    if(v16 == 0xFFFF) {
                        arr_v[v15] = (short)v13;
                        if(v11 < v10) {
                            arr_object[v13] = object4;
                            arr_object[v13 ^ 1] = object5;
                        }
                        ++v11;
                        break;
                    }
                    if(object4.equals(arr_object[v16])) {
                        Object object6 = arr_object[v16 ^ 1];
                        Objects.requireNonNull(object6);
                        object0 = new U1(object4, object5, object6);
                        arr_object[v16 ^ 1] = object5;
                        break;
                    }
                }
            }
            return v11 != v ? new Object[]{arr_v, v11, object0} : arr_v;
        }
        int[] arr_v1 = new int[v1];
        Arrays.fill(arr_v1, -1);
        int v18 = 0;
        for(int v17 = 0; v17 < v; ++v17) {
            int v19 = v17 * 2 + v2;
            int v20 = v18 * 2 + v2;
            Object object7 = arr_object[v19];
            Objects.requireNonNull(object7);
            Object object8 = arr_object[v19 ^ 1];
            Objects.requireNonNull(object8);
            for(int v21 = V6.t(object7.hashCode()); true; v21 = v22 + 1) {
                int v22 = v21 & v1 - 1;
                int v23 = arr_v1[v22];
                if(v23 == -1) {
                    arr_v1[v22] = v20;
                    if(v18 < v17) {
                        arr_object[v20] = object7;
                        arr_object[v20 ^ 1] = object8;
                    }
                    ++v18;
                    break;
                }
                if(object7.equals(arr_object[v23])) {
                    Object object9 = arr_object[v23 ^ 1];
                    Objects.requireNonNull(object9);
                    object0 = new U1(object7, object8, object9);
                    arr_object[v23 ^ 1] = object8;
                    break;
                }
            }
        }
        return v18 != v ? new Object[]{arr_v1, v18, object0} : arr_v1;
    }

    public static Object createHashTableOrThrow(Object[] arr_object, int v, int v1, int v2) {
        Object object0 = RegularImmutableMap.createHashTable(arr_object, v, v1, v2);
        if(object0 instanceof Object[]) {
            throw ((U1)((Object[])object0)[2]).a();
        }
        return object0;
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableSet createKeySet() {
        return new KeySet(this, new KeysOrValuesAsList(this.alternatingKeysAndValues, 0, this.size));
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableCollection createValues() {
        return new KeysOrValuesAsList(this.alternatingKeysAndValues, 1, this.size);
    }

    public static Object get(Object object0, Object[] arr_object, int v, int v1, Object object1) {
        Object object2 = null;
        if(object1 == null) {
            return null;
        }
        if(v == 1) {
            Object object3 = arr_object[v1];
            Objects.requireNonNull(object3);
            if(object3.equals(object1)) {
                object2 = arr_object[v1 ^ 1];
                Objects.requireNonNull(object2);
            }
            return object2;
        }
        if(object0 == null) {
            return null;
        }
        if(object0 instanceof byte[]) {
            int v2 = ((byte[])object0).length - 1;
            for(int v3 = V6.t(object1.hashCode()); true; v3 = v4 + 1) {
                int v4 = v3 & v2;
                int v5 = ((byte[])object0)[v4] & 0xFF;
                if(v5 == 0xFF) {
                    return null;
                }
                if(object1.equals(arr_object[v5])) {
                    return arr_object[v5 ^ 1];
                }
            }
        }
        if(object0 instanceof short[]) {
            int v6 = ((short[])object0).length - 1;
            for(int v7 = V6.t(object1.hashCode()); true; v7 = v8 + 1) {
                int v8 = v7 & v6;
                int v9 = ((short[])object0)[v8] & 0xFFFF;
                if(v9 == 0xFFFF) {
                    return null;
                }
                if(object1.equals(arr_object[v9])) {
                    return arr_object[v9 ^ 1];
                }
            }
        }
        int v10 = ((int[])object0).length - 1;
        for(int v11 = V6.t(object1.hashCode()); true; v11 = v12 + 1) {
            int v12 = v11 & v10;
            int v13 = ((int[])object0)[v12];
            if(v13 == -1) {
                return null;
            }
            if(object1.equals(arr_object[v13])) {
                return arr_object[v13 ^ 1];
            }
        }
    }

    @Override  // com.google.common.collect.ImmutableMap
    public Object get(Object object0) {
        Object object1 = RegularImmutableMap.get(this.hashTable, this.alternatingKeysAndValues, this.size, 0, object0);
        return object1 == null ? null : object1;
    }

    @Override  // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return false;
    }

    @Override
    public int size() {
        return this.size;
    }
}

