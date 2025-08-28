package com.google.common.collect;

import com.google.common.base.j0;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;

public final class ImmutableSortedMap extends ImmutableSortedMapFauxverideShim implements NavigableMap {
    static class SerializedForm extends com.google.common.collect.ImmutableMap.SerializedForm {
        private final Comparator comparator;
        private static final long serialVersionUID;

        public SerializedForm(ImmutableSortedMap immutableSortedMap0) {
            super(immutableSortedMap0);
            this.comparator = immutableSortedMap0.comparator();
        }

        @Override  // com.google.common.collect.ImmutableMap$SerializedForm
        public V1 makeBuilder(int v) {
            return this.makeBuilder(v);
        }

        public n2 makeBuilder(int v) {
            return new n2(this.comparator);
        }
    }

    private static final ImmutableSortedMap NATURAL_EMPTY_MAP;
    private static final Comparator NATURAL_ORDER;
    private transient ImmutableSortedMap descendingMap;
    private final transient RegularImmutableSortedSet keySet;
    private static final long serialVersionUID;
    private final transient ImmutableList valueList;

    static {
        ImmutableSortedMap.NATURAL_ORDER = H5.natural();
        ImmutableSortedMap.NATURAL_EMPTY_MAP = new ImmutableSortedMap(ImmutableSortedSet.emptySet(H5.natural()), ImmutableList.of());
    }

    public ImmutableSortedMap(RegularImmutableSortedSet regularImmutableSortedSet0, ImmutableList immutableList0) {
        this(regularImmutableSortedSet0, immutableList0, null);
    }

    public ImmutableSortedMap(RegularImmutableSortedSet regularImmutableSortedSet0, ImmutableList immutableList0, ImmutableSortedMap immutableSortedMap0) {
        super();
        this.keySet = regularImmutableSortedSet0;
        this.valueList = immutableList0;
        this.descendingMap = immutableSortedMap0;
    }

    @Override
    public Map.Entry ceilingEntry(Object object0) {
        return this.tailMap(object0, true).firstEntry();
    }

    @Override
    public Object ceilingKey(Object object0) {
        return T4.f(this.ceilingEntry(object0));
    }

    @Override
    public Comparator comparator() {
        return this.keySet().comparator();
    }

    public static ImmutableSortedMap copyOf(Iterable iterable0) {
        return ImmutableSortedMap.copyOf(iterable0, ((H5)ImmutableSortedMap.NATURAL_ORDER));
    }

    public static ImmutableSortedMap copyOf(Iterable iterable0, Comparator comparator0) {
        return ImmutableSortedMap.fromEntries(((Comparator)j0.checkNotNull(comparator0)), false, iterable0);
    }

    public static ImmutableSortedMap copyOf(Map map0) {
        return ImmutableSortedMap.copyOfInternal(map0, ((H5)ImmutableSortedMap.NATURAL_ORDER));
    }

    public static ImmutableSortedMap copyOf(Map map0, Comparator comparator0) {
        return ImmutableSortedMap.copyOfInternal(map0, ((Comparator)j0.checkNotNull(comparator0)));
    }

    private static ImmutableSortedMap copyOfInternal(Map map0, Comparator comparator0) {
        boolean z = false;
        if(map0 instanceof SortedMap) {
            Comparator comparator1 = ((SortedMap)map0).comparator();
            if(comparator1 != null) {
                z = comparator0.equals(comparator1);
            }
            else if(comparator0 == ImmutableSortedMap.NATURAL_ORDER) {
                return !(map0 instanceof ImmutableSortedMap) || ((ImmutableSortedMap)map0).isPartialView() ? ImmutableSortedMap.fromEntries(comparator0, true, map0.entrySet()) : ((ImmutableSortedMap)map0);
            }
        }
        return !z || !(map0 instanceof ImmutableSortedMap) || ((ImmutableSortedMap)map0).isPartialView() ? ImmutableSortedMap.fromEntries(comparator0, z, map0.entrySet()) : ((ImmutableSortedMap)map0);
    }

    public static ImmutableSortedMap copyOfSorted(SortedMap sortedMap0) {
        Comparator comparator0 = sortedMap0.comparator();
        if(comparator0 == null) {
            comparator0 = ImmutableSortedMap.NATURAL_ORDER;
        }
        return !(sortedMap0 instanceof ImmutableSortedMap) || ((ImmutableSortedMap)sortedMap0).isPartialView() ? ImmutableSortedMap.fromEntries(comparator0, true, sortedMap0.entrySet()) : ((ImmutableSortedMap)sortedMap0);
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableSet createEntrySet() {
        class EntrySet extends ImmutableMapEntrySet {
            public EntrySet(ImmutableSortedMap immutableSortedMap0) {
                ImmutableSortedMap.this = immutableSortedMap0;
                super();
            }

            @Override  // com.google.common.collect.ImmutableSet
            public ImmutableList createAsList() {
                return new ImmutableList() {
                    {
                        EntrySet.this = immutableSortedMap$1EntrySet0;
                        super();
                    }

                    @Override
                    public Object get(int v) {
                        return this.get(v);
                    }

                    public Map.Entry get(int v) {
                        return new AbstractMap.SimpleImmutableEntry(ImmutableSortedMap.this.keySet.asList().get(v), ImmutableSortedMap.this.valueList.get(v));
                    }

                    @Override  // com.google.common.collect.ImmutableCollection
                    public boolean isPartialView() {
                        return true;
                    }

                    @Override
                    public int size() {
                        return ImmutableSortedMap.this.size();
                    }
                };
            }

            @Override  // com.google.common.collect.ImmutableSet
            public x7 iterator() {
                return this.asList().iterator();
            }

            @Override  // com.google.common.collect.ImmutableSet
            public Iterator iterator() {
                return this.iterator();
            }

            @Override  // com.google.common.collect.ImmutableMapEntrySet
            public ImmutableMap map() {
                return ImmutableSortedMap.this;
            }
        }

        return this.isEmpty() ? ImmutableSet.of() : new EntrySet(this);
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableSet createKeySet() {
        throw new AssertionError("should never be called");
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableCollection createValues() {
        throw new AssertionError("should never be called");
    }

    public ImmutableSortedSet descendingKeySet() {
        return this.keySet.descendingSet();
    }

    @Override
    public NavigableSet descendingKeySet() {
        return this.descendingKeySet();
    }

    public ImmutableSortedMap descendingMap() {
        ImmutableSortedMap immutableSortedMap0 = this.descendingMap;
        if(immutableSortedMap0 == null) {
            return this.isEmpty() ? ImmutableSortedMap.emptyMap(H5.from(this.comparator()).reverse()) : new ImmutableSortedMap(((RegularImmutableSortedSet)this.keySet.descendingSet()), this.valueList.reverse(), this);
        }
        return immutableSortedMap0;
    }

    @Override
    public NavigableMap descendingMap() {
        return this.descendingMap();
    }

    // 去混淆评级： 低(20)
    public static ImmutableSortedMap emptyMap(Comparator comparator0) {
        return H5.natural().equals(comparator0) ? ImmutableSortedMap.of() : new ImmutableSortedMap(ImmutableSortedSet.emptySet(comparator0), ImmutableList.of());
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableSet entrySet() {
        return super.entrySet();
    }

    @Override  // com.google.common.collect.ImmutableMap
    public Set entrySet() {
        return this.entrySet();
    }

    // 去混淆评级： 低(20)
    @Override
    public Map.Entry firstEntry() {
        return this.isEmpty() ? null : ((Map.Entry)this.entrySet().asList().get(0));
    }

    @Override
    public Object firstKey() {
        return this.keySet().first();
    }

    @Override
    public Map.Entry floorEntry(Object object0) {
        return this.headMap(object0, true).lastEntry();
    }

    @Override
    public Object floorKey(Object object0) {
        return T4.f(this.floorEntry(object0));
    }

    private static ImmutableSortedMap fromEntries(Comparator comparator0, boolean z, Iterable iterable0) {
        Map.Entry[] arr_map$Entry = ImmutableMap.EMPTY_ENTRY_ARRAY;
        Collection collection0 = iterable0 instanceof Collection ? ((Collection)iterable0) : p3.newArrayList(iterable0.iterator());
        Map.Entry[] arr_map$Entry1 = (Map.Entry[])collection0.toArray(arr_map$Entry);
        return ImmutableSortedMap.fromEntries(comparator0, z, arr_map$Entry1, arr_map$Entry1.length);
    }

    private static ImmutableSortedMap fromEntries(Comparator comparator0, boolean z, Map.Entry[] arr_map$Entry, int v) {
        switch(v) {
            case 0: {
                return ImmutableSortedMap.emptyMap(comparator0);
            }
            case 1: {
                Map.Entry map$Entry4 = arr_map$Entry[0];
                Objects.requireNonNull(map$Entry4);
                return ImmutableSortedMap.of(comparator0, map$Entry4.getKey(), map$Entry4.getValue());
            }
            default: {
                Object[] arr_object = new Object[v];
                Object[] arr_object1 = new Object[v];
                if(z) {
                    for(int v1 = 0; v1 < v; ++v1) {
                        Map.Entry map$Entry0 = arr_map$Entry[v1];
                        Objects.requireNonNull(map$Entry0);
                        Object object0 = map$Entry0.getKey();
                        Object object1 = map$Entry0.getValue();
                        V6.e(object0, object1);
                        arr_object[v1] = object0;
                        arr_object1[v1] = object1;
                    }
                    return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.asImmutableList(arr_object), comparator0), ImmutableList.asImmutableList(arr_object1));
                }
                Arrays.sort(arr_map$Entry, 0, v, new m2(comparator0));
                Map.Entry map$Entry1 = arr_map$Entry[0];
                Objects.requireNonNull(map$Entry1);
                Object object2 = map$Entry1.getKey();
                arr_object[0] = object2;
                Object object3 = map$Entry1.getValue();
                arr_object1[0] = object3;
                V6.e(arr_object[0], object3);
                int v2 = 1;
                while(v2 < v) {
                    Map.Entry map$Entry2 = arr_map$Entry[v2 - 1];
                    Objects.requireNonNull(map$Entry2);
                    Map.Entry map$Entry3 = arr_map$Entry[v2];
                    Objects.requireNonNull(map$Entry3);
                    Object object4 = map$Entry3.getKey();
                    Object object5 = map$Entry3.getValue();
                    V6.e(object4, object5);
                    arr_object[v2] = object4;
                    arr_object1[v2] = object5;
                    ImmutableMap.checkNoConflict(comparator0.compare(object2, object4) != 0, "key", map$Entry2, map$Entry3);
                    ++v2;
                    object2 = object4;
                }
                return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.asImmutableList(arr_object), comparator0), ImmutableList.asImmutableList(arr_object1));
            }
        }
    }

    private static ImmutableSortedMap fromEntries(Map.Entry[] arr_map$Entry) {
        return ImmutableSortedMap.fromEntries(H5.natural(), false, arr_map$Entry, arr_map$Entry.length);
    }

    @Override  // com.google.common.collect.ImmutableMap
    public Object get(Object object0) {
        int v = this.keySet.indexOf(object0);
        return v == -1 ? null : this.valueList.get(v);
    }

    private ImmutableSortedMap getSubMap(int v, int v1) {
        if(v == 0 && v1 == this.size()) {
            return this;
        }
        return v == v1 ? ImmutableSortedMap.emptyMap(this.comparator()) : new ImmutableSortedMap(this.keySet.getSubSet(v, v1), this.valueList.subList(v, v1));
    }

    public ImmutableSortedMap headMap(Object object0) {
        return this.headMap(object0, false);
    }

    public ImmutableSortedMap headMap(Object object0, boolean z) {
        Object object1 = j0.checkNotNull(object0);
        return this.getSubMap(0, this.keySet.headIndex(object1, z));
    }

    @Override
    public NavigableMap headMap(Object object0, boolean z) {
        return this.headMap(object0, z);
    }

    @Override
    public SortedMap headMap(Object object0) {
        return this.headMap(object0);
    }

    @Override
    public Map.Entry higherEntry(Object object0) {
        return this.tailMap(object0, false).firstEntry();
    }

    @Override
    public Object higherKey(Object object0) {
        return T4.f(this.higherEntry(object0));
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return this.keySet.isPartialView() || this.valueList.isPartialView();
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableSet keySet() {
        return this.keySet();
    }

    public ImmutableSortedSet keySet() {
        return this.keySet;
    }

    @Override  // com.google.common.collect.ImmutableMap
    public Set keySet() {
        return this.keySet();
    }

    // 去混淆评级： 低(20)
    @Override
    public Map.Entry lastEntry() {
        return this.isEmpty() ? null : ((Map.Entry)this.entrySet().asList().get(this.size() - 1));
    }

    @Override
    public Object lastKey() {
        return this.keySet().last();
    }

    @Override
    public Map.Entry lowerEntry(Object object0) {
        return this.headMap(object0, false).lastEntry();
    }

    @Override
    public Object lowerKey(Object object0) {
        return T4.f(this.lowerEntry(object0));
    }

    public static n2 naturalOrder() {
        return new n2(H5.natural());
    }

    public ImmutableSortedSet navigableKeySet() {
        return this.keySet;
    }

    @Override
    public NavigableSet navigableKeySet() {
        return this.navigableKeySet();
    }

    public static ImmutableSortedMap of() {
        return ImmutableSortedMap.NATURAL_EMPTY_MAP;
    }

    public static ImmutableSortedMap of(Comparable comparable0, Object object0) {
        return ImmutableSortedMap.of(H5.natural(), comparable0, object0);
    }

    public static ImmutableSortedMap of(Comparable comparable0, Object object0, Comparable comparable1, Object object1) {
        return ImmutableSortedMap.fromEntries(new Map.Entry[]{ImmutableMap.entryOf(comparable0, object0), ImmutableMap.entryOf(comparable1, object1)});
    }

    public static ImmutableSortedMap of(Comparable comparable0, Object object0, Comparable comparable1, Object object1, Comparable comparable2, Object object2) {
        return ImmutableSortedMap.fromEntries(new Map.Entry[]{ImmutableMap.entryOf(comparable0, object0), ImmutableMap.entryOf(comparable1, object1), ImmutableMap.entryOf(comparable2, object2)});
    }

    public static ImmutableSortedMap of(Comparable comparable0, Object object0, Comparable comparable1, Object object1, Comparable comparable2, Object object2, Comparable comparable3, Object object3) {
        return ImmutableSortedMap.fromEntries(new Map.Entry[]{ImmutableMap.entryOf(comparable0, object0), ImmutableMap.entryOf(comparable1, object1), ImmutableMap.entryOf(comparable2, object2), ImmutableMap.entryOf(comparable3, object3)});
    }

    public static ImmutableSortedMap of(Comparable comparable0, Object object0, Comparable comparable1, Object object1, Comparable comparable2, Object object2, Comparable comparable3, Object object3, Comparable comparable4, Object object4) {
        return ImmutableSortedMap.fromEntries(new Map.Entry[]{ImmutableMap.entryOf(comparable0, object0), ImmutableMap.entryOf(comparable1, object1), ImmutableMap.entryOf(comparable2, object2), ImmutableMap.entryOf(comparable3, object3), ImmutableMap.entryOf(comparable4, object4)});
    }

    public static ImmutableSortedMap of(Comparable comparable0, Object object0, Comparable comparable1, Object object1, Comparable comparable2, Object object2, Comparable comparable3, Object object3, Comparable comparable4, Object object4, Comparable comparable5, Object object5) {
        return ImmutableSortedMap.fromEntries(new Map.Entry[]{ImmutableMap.entryOf(comparable0, object0), ImmutableMap.entryOf(comparable1, object1), ImmutableMap.entryOf(comparable2, object2), ImmutableMap.entryOf(comparable3, object3), ImmutableMap.entryOf(comparable4, object4), ImmutableMap.entryOf(comparable5, object5)});
    }

    public static ImmutableSortedMap of(Comparable comparable0, Object object0, Comparable comparable1, Object object1, Comparable comparable2, Object object2, Comparable comparable3, Object object3, Comparable comparable4, Object object4, Comparable comparable5, Object object5, Comparable comparable6, Object object6) {
        return ImmutableSortedMap.fromEntries(new Map.Entry[]{ImmutableMap.entryOf(comparable0, object0), ImmutableMap.entryOf(comparable1, object1), ImmutableMap.entryOf(comparable2, object2), ImmutableMap.entryOf(comparable3, object3), ImmutableMap.entryOf(comparable4, object4), ImmutableMap.entryOf(comparable5, object5), ImmutableMap.entryOf(comparable6, object6)});
    }

    public static ImmutableSortedMap of(Comparable comparable0, Object object0, Comparable comparable1, Object object1, Comparable comparable2, Object object2, Comparable comparable3, Object object3, Comparable comparable4, Object object4, Comparable comparable5, Object object5, Comparable comparable6, Object object6, Comparable comparable7, Object object7) {
        return ImmutableSortedMap.fromEntries(new Map.Entry[]{ImmutableMap.entryOf(comparable0, object0), ImmutableMap.entryOf(comparable1, object1), ImmutableMap.entryOf(comparable2, object2), ImmutableMap.entryOf(comparable3, object3), ImmutableMap.entryOf(comparable4, object4), ImmutableMap.entryOf(comparable5, object5), ImmutableMap.entryOf(comparable6, object6), ImmutableMap.entryOf(comparable7, object7)});
    }

    public static ImmutableSortedMap of(Comparable comparable0, Object object0, Comparable comparable1, Object object1, Comparable comparable2, Object object2, Comparable comparable3, Object object3, Comparable comparable4, Object object4, Comparable comparable5, Object object5, Comparable comparable6, Object object6, Comparable comparable7, Object object7, Comparable comparable8, Object object8) {
        return ImmutableSortedMap.fromEntries(new Map.Entry[]{ImmutableMap.entryOf(comparable0, object0), ImmutableMap.entryOf(comparable1, object1), ImmutableMap.entryOf(comparable2, object2), ImmutableMap.entryOf(comparable3, object3), ImmutableMap.entryOf(comparable4, object4), ImmutableMap.entryOf(comparable5, object5), ImmutableMap.entryOf(comparable6, object6), ImmutableMap.entryOf(comparable7, object7), ImmutableMap.entryOf(comparable8, object8)});
    }

    public static ImmutableSortedMap of(Comparable comparable0, Object object0, Comparable comparable1, Object object1, Comparable comparable2, Object object2, Comparable comparable3, Object object3, Comparable comparable4, Object object4, Comparable comparable5, Object object5, Comparable comparable6, Object object6, Comparable comparable7, Object object7, Comparable comparable8, Object object8, Comparable comparable9, Object object9) {
        return ImmutableSortedMap.fromEntries(new Map.Entry[]{ImmutableMap.entryOf(comparable0, object0), ImmutableMap.entryOf(comparable1, object1), ImmutableMap.entryOf(comparable2, object2), ImmutableMap.entryOf(comparable3, object3), ImmutableMap.entryOf(comparable4, object4), ImmutableMap.entryOf(comparable5, object5), ImmutableMap.entryOf(comparable6, object6), ImmutableMap.entryOf(comparable7, object7), ImmutableMap.entryOf(comparable8, object8), ImmutableMap.entryOf(comparable9, object9)});
    }

    private static ImmutableSortedMap of(Comparator comparator0, Object object0, Object object1) {
        return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.of(object0), ((Comparator)j0.checkNotNull(comparator0))), ImmutableList.of(object1));
    }

    public static n2 orderedBy(Comparator comparator0) {
        return new n2(comparator0);
    }

    @Override
    @Deprecated
    public final Map.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override
    @Deprecated
    public final Map.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    public static n2 reverseOrder() {
        return new n2(H5.natural().reverse());
    }

    @Override
    public int size() {
        return this.valueList.size();
    }

    public ImmutableSortedMap subMap(Object object0, Object object1) {
        return this.subMap(object0, true, object1, false);
    }

    public ImmutableSortedMap subMap(Object object0, boolean z, Object object1, boolean z1) {
        j0.checkNotNull(object0);
        j0.checkNotNull(object1);
        j0.checkArgument(this.comparator().compare(object0, object1) <= 0, "expected fromKey <= toKey but %s > %s", object0, object1);
        return this.headMap(object1, z1).tailMap(object0, z);
    }

    @Override
    public NavigableMap subMap(Object object0, boolean z, Object object1, boolean z1) {
        return this.subMap(object0, z, object1, z1);
    }

    @Override
    public SortedMap subMap(Object object0, Object object1) {
        return this.subMap(object0, object1);
    }

    public ImmutableSortedMap tailMap(Object object0) {
        return this.tailMap(object0, true);
    }

    public ImmutableSortedMap tailMap(Object object0, boolean z) {
        Object object1 = j0.checkNotNull(object0);
        return this.getSubMap(this.keySet.tailIndex(object1, z), this.size());
    }

    @Override
    public NavigableMap tailMap(Object object0, boolean z) {
        return this.tailMap(object0, z);
    }

    @Override
    public SortedMap tailMap(Object object0) {
        return this.tailMap(object0);
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableCollection values() {
        return this.valueList;
    }

    @Override  // com.google.common.collect.ImmutableMap
    public Collection values() {
        return this.values();
    }

    @Override  // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return new SerializedForm(this);
    }
}

