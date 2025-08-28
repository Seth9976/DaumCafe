package com.google.common.collect;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

public abstract class ImmutableMap implements Serializable, Map {
    static abstract class IteratorBasedImmutableMap extends ImmutableMap {
        public IteratorBasedImmutableMap() {
            super();
        }

        @Override  // com.google.common.collect.ImmutableMap
        public ImmutableSet createEntrySet() {
            class EntrySetImpl extends ImmutableMapEntrySet {
                public EntrySetImpl(IteratorBasedImmutableMap immutableMap$IteratorBasedImmutableMap0) {
                    IteratorBasedImmutableMap.this = immutableMap$IteratorBasedImmutableMap0;
                    super();
                }

                @Override  // com.google.common.collect.ImmutableSet
                public x7 iterator() {
                    return IteratorBasedImmutableMap.this.entryIterator();
                }

                @Override  // com.google.common.collect.ImmutableSet
                public Iterator iterator() {
                    return this.iterator();
                }

                @Override  // com.google.common.collect.ImmutableMapEntrySet
                public ImmutableMap map() {
                    return IteratorBasedImmutableMap.this;
                }
            }

            return new EntrySetImpl(this);
        }

        @Override  // com.google.common.collect.ImmutableMap
        public ImmutableSet createKeySet() {
            return new ImmutableMapKeySet(this);
        }

        @Override  // com.google.common.collect.ImmutableMap
        public ImmutableCollection createValues() {
            return new ImmutableMapValues(this);
        }

        public abstract x7 entryIterator();

        @Override  // com.google.common.collect.ImmutableMap
        public Set entrySet() {
            return super.entrySet();
        }

        @Override  // com.google.common.collect.ImmutableMap
        public Set keySet() {
            return super.keySet();
        }

        @Override  // com.google.common.collect.ImmutableMap
        public Collection values() {
            return super.values();
        }
    }

    final class MapViewOfValuesAsSingletonSets extends IteratorBasedImmutableMap {
        private MapViewOfValuesAsSingletonSets(ImmutableMap immutableMap0) {
            ImmutableMap.this = immutableMap0;
            super();
        }

        public MapViewOfValuesAsSingletonSets(ImmutableMap immutableMap0, T1 t10) {
            this(immutableMap0);
        }

        @Override  // com.google.common.collect.ImmutableMap
        public boolean containsKey(Object object0) {
            return ImmutableMap.this.containsKey(object0);
        }

        @Override  // com.google.common.collect.ImmutableMap$IteratorBasedImmutableMap
        public ImmutableSet createKeySet() {
            return ImmutableMap.this.keySet();
        }

        @Override  // com.google.common.collect.ImmutableMap$IteratorBasedImmutableMap
        public x7 entryIterator() {
            return new X1(ImmutableMap.this.entrySet().iterator());
        }

        public ImmutableSet get(Object object0) {
            Object object1 = ImmutableMap.this.get(object0);
            return object1 == null ? null : ImmutableSet.of(object1);
        }

        @Override  // com.google.common.collect.ImmutableMap
        public Object get(Object object0) {
            return this.get(object0);
        }

        @Override  // com.google.common.collect.ImmutableMap
        public int hashCode() {
            return ImmutableMap.this.hashCode();
        }

        @Override  // com.google.common.collect.ImmutableMap
        public boolean isHashCodeFast() {
            return ImmutableMap.this.isHashCodeFast();
        }

        @Override  // com.google.common.collect.ImmutableMap
        public boolean isPartialView() {
            return ImmutableMap.this.isPartialView();
        }

        @Override
        public int size() {
            return ImmutableMap.this.size();
        }
    }

    static class SerializedForm implements Serializable {
        private static final boolean USE_LEGACY_SERIALIZATION = true;
        private final Object keys;
        private static final long serialVersionUID;
        private final Object values;

        public SerializedForm(ImmutableMap immutableMap0) {
            super();
            Object[] arr_object = new Object[immutableMap0.size()];
            Object[] arr_object1 = new Object[immutableMap0.size()];
            int v = 0;
            for(Object object0: immutableMap0.entrySet()) {
                arr_object[v] = ((Map.Entry)object0).getKey();
                arr_object1[v] = ((Map.Entry)object0).getValue();
                ++v;
            }
            this.keys = arr_object;
            this.values = arr_object1;
        }

        public final Object legacyReadResolve() {
            Object[] arr_object = (Object[])this.keys;
            Object[] arr_object1 = (Object[])this.values;
            V1 v10 = this.makeBuilder(arr_object.length);
            for(int v = 0; v < arr_object.length; ++v) {
                v10.put(arr_object[v], arr_object1[v]);
            }
            return v10.buildOrThrow();
        }

        public V1 makeBuilder(int v) {
            return new V1(v);
        }

        public final Object readResolve() {
            Object object0 = this.keys;
            if(!(object0 instanceof ImmutableSet)) {
                return this.legacyReadResolve();
            }
            V1 v10 = this.makeBuilder(((ImmutableSet)object0).size());
            x7 x70 = ((ImmutableSet)object0).iterator();
            x7 x71 = ((ImmutableCollection)this.values).iterator();
            while(x70.hasNext()) {
                Object object1 = x70.next();
                Object object2 = x71.next();
                v10.put(object1, object2);
            }
            return v10.buildOrThrow();
        }
    }

    static final Map.Entry[] EMPTY_ENTRY_ARRAY;
    private transient ImmutableSet entrySet;
    private transient ImmutableSet keySet;
    private transient ImmutableSetMultimap multimapView;
    private transient ImmutableCollection values;

    static {
        ImmutableMap.EMPTY_ENTRY_ARRAY = new Map.Entry[0];
    }

    public ImmutableMap() {
        super();
    }

    public ImmutableSetMultimap asMultimap() {
        if(this.isEmpty()) {
            return ImmutableSetMultimap.of();
        }
        ImmutableSetMultimap immutableSetMultimap0 = this.multimapView;
        if(immutableSetMultimap0 == null) {
            immutableSetMultimap0 = new ImmutableSetMultimap(new MapViewOfValuesAsSingletonSets(this, null), this.size(), null);
            this.multimapView = immutableSetMultimap0;
        }
        return immutableSetMultimap0;
    }

    public static V1 builder() {
        return new V1();
    }

    public static V1 builderWithExpectedSize(int v) {
        V6.f(v, "expectedSize");
        return new V1(v);
    }

    public static void checkNoConflict(boolean z, String s, Object object0, Object object1) {
        if(!z) {
            throw ImmutableMap.conflictException(s, object0, object1);
        }
    }

    @Override
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public static IllegalArgumentException conflictException(String s, Object object0, Object object1) {
        String s1 = String.valueOf(object0);
        String s2 = String.valueOf(object1);
        StringBuilder stringBuilder0 = new StringBuilder(s2.length() + (s1.length() + a.d(34, s)));
        stringBuilder0.append("Multiple entries with same ");
        stringBuilder0.append(s);
        stringBuilder0.append(": ");
        stringBuilder0.append(s1);
        return new IllegalArgumentException(j0.r(stringBuilder0, " and ", s2));
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.get(object0) != null;
    }

    @Override
    public boolean containsValue(Object object0) {
        return this.values().contains(object0);
    }

    public static ImmutableMap copyOf(Iterable iterable0) {
        V1 v10 = new V1((iterable0 instanceof Collection ? ((Collection)iterable0).size() : 4));
        v10.putAll(iterable0);
        return v10.build();
    }

    // 去混淆评级： 低(30)
    public static ImmutableMap copyOf(Map map0) {
        return !(map0 instanceof ImmutableMap) || map0 instanceof SortedMap || ((ImmutableMap)map0).isPartialView() ? ImmutableMap.copyOf(map0.entrySet()) : ((ImmutableMap)map0);
    }

    public abstract ImmutableSet createEntrySet();

    public abstract ImmutableSet createKeySet();

    public abstract ImmutableCollection createValues();

    public static Map.Entry entryOf(Object object0, Object object1) {
        V6.e(object0, object1);
        return new AbstractMap.SimpleImmutableEntry(object0, object1);
    }

    public ImmutableSet entrySet() {
        ImmutableSet immutableSet0 = this.entrySet;
        if(immutableSet0 == null) {
            immutableSet0 = this.createEntrySet();
            this.entrySet = immutableSet0;
        }
        return immutableSet0;
    }

    @Override
    public Set entrySet() {
        return this.entrySet();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Map ? this.entrySet().equals(((Map)object0).entrySet()) : false;
    }

    @Override
    public abstract Object get(Object arg1);

    @Override
    public final Object getOrDefault(Object object0, Object object1) {
        Object object2 = this.get(object0);
        return object2 == null ? object1 : object2;
    }

    @Override
    public int hashCode() {
        return m6.b(this.entrySet());
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    public boolean isHashCodeFast() {
        return false;
    }

    public abstract boolean isPartialView();

    public x7 keyIterator() {
        return new T1(this.entrySet().iterator());
    }

    public ImmutableSet keySet() {
        ImmutableSet immutableSet0 = this.keySet;
        if(immutableSet0 == null) {
            immutableSet0 = this.createKeySet();
            this.keySet = immutableSet0;
        }
        return immutableSet0;
    }

    @Override
    public Set keySet() {
        return this.keySet();
    }

    public static ImmutableMap of() {
        return RegularImmutableMap.EMPTY;
    }

    public static ImmutableMap of(Object object0, Object object1) {
        V6.e(object0, object1);
        return RegularImmutableMap.create(1, new Object[]{object0, object1});
    }

    public static ImmutableMap of(Object object0, Object object1, Object object2, Object object3) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        return RegularImmutableMap.create(2, new Object[]{object0, object1, object2, object3});
    }

    public static ImmutableMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        return RegularImmutableMap.create(3, new Object[]{object0, object1, object2, object3, object4, object5});
    }

    public static ImmutableMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        return RegularImmutableMap.create(4, new Object[]{object0, object1, object2, object3, object4, object5, object6, object7});
    }

    public static ImmutableMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        V6.e(object8, object9);
        return RegularImmutableMap.create(5, new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9});
    }

    public static ImmutableMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        V6.e(object8, object9);
        V6.e(object10, object11);
        return RegularImmutableMap.create(6, new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11});
    }

    public static ImmutableMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        V6.e(object8, object9);
        V6.e(object10, object11);
        V6.e(object12, object13);
        return RegularImmutableMap.create(7, new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13});
    }

    public static ImmutableMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        V6.e(object8, object9);
        V6.e(object10, object11);
        V6.e(object12, object13);
        V6.e(object14, object15);
        return RegularImmutableMap.create(8, new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15});
    }

    public static ImmutableMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        V6.e(object8, object9);
        V6.e(object10, object11);
        V6.e(object12, object13);
        V6.e(object14, object15);
        V6.e(object16, object17);
        return RegularImmutableMap.create(9, new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17});
    }

    public static ImmutableMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17, Object object18, Object object19) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        V6.e(object8, object9);
        V6.e(object10, object11);
        V6.e(object12, object13);
        V6.e(object14, object15);
        V6.e(object16, object17);
        V6.e(object18, object19);
        return RegularImmutableMap.create(10, new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17, object18, object19});
    }

    @SafeVarargs
    public static ImmutableMap ofEntries(Map.Entry[] arr_map$Entry) {
        return ImmutableMap.copyOf(Arrays.asList(arr_map$Entry));
    }

    @Override
    @Deprecated
    public final Object put(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Override
    @Deprecated
    public final void putAll(Map map0) {
        throw new UnsupportedOperationException();
    }

    @Override
    @Deprecated
    public final Object remove(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public String toString() {
        return T4.i(this);
    }

    public ImmutableCollection values() {
        ImmutableCollection immutableCollection0 = this.values;
        if(immutableCollection0 == null) {
            immutableCollection0 = this.createValues();
            this.values = immutableCollection0;
        }
        return immutableCollection0;
    }

    @Override
    public Collection values() {
        return this.values();
    }

    public Object writeReplace() {
        return new SerializedForm(this);
    }
}

