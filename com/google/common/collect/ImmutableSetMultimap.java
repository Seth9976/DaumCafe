package com.google.common.collect;

import com.google.common.base.c0;
import com.google.common.base.j0;
import com.google.common.base.z;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class ImmutableSetMultimap extends ImmutableMultimap implements U5 {
    static final class EntrySet extends ImmutableSet {
        private final transient ImmutableSetMultimap multimap;

        public EntrySet(ImmutableSetMultimap immutableSetMultimap0) {
            super();
            this.multimap = immutableSetMultimap0;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean contains(Object object0) {
            if(object0 instanceof Map.Entry) {
                Object object1 = ((Map.Entry)object0).getKey();
                Object object2 = ((Map.Entry)object0).getValue();
                return this.multimap.containsEntry(object1, object2);
            }
            return false;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override  // com.google.common.collect.ImmutableSet
        public x7 iterator() {
            return this.multimap.entryIterator();
        }

        @Override  // com.google.common.collect.ImmutableSet
        public Iterator iterator() {
            return this.iterator();
        }

        @Override
        public int size() {
            return this.multimap.size();
        }
    }

    private final transient ImmutableSet emptySet;
    private transient ImmutableSet entries;
    private transient ImmutableSetMultimap inverse;
    private static final long serialVersionUID;

    public ImmutableSetMultimap(ImmutableMap immutableMap0, int v, Comparator comparator0) {
        super(immutableMap0, v);
        this.emptySet = ImmutableSetMultimap.emptySet(comparator0);
    }

    public static k2 builder() {
        return new k2();
    }

    public static ImmutableSetMultimap copyOf(U4 u40) {
        return ImmutableSetMultimap.copyOf(u40, null);
    }

    private static ImmutableSetMultimap copyOf(U4 u40, Comparator comparator0) {
        j0.checkNotNull(u40);
        if(u40.isEmpty() && comparator0 == null) {
            return ImmutableSetMultimap.of();
        }
        return !(u40 instanceof ImmutableSetMultimap) || ((ImmutableSetMultimap)u40).isPartialView() ? ImmutableSetMultimap.fromMapEntries(u40.asMap().entrySet(), comparator0) : ((ImmutableSetMultimap)u40);
    }

    public static ImmutableSetMultimap copyOf(Iterable iterable0) {
        return new k2().putAll(iterable0).build();
    }

    private static ImmutableSet emptySet(Comparator comparator0) {
        return comparator0 == null ? ImmutableSet.of() : ImmutableSortedSet.emptySet(comparator0);
    }

    @Override  // com.google.common.collect.ImmutableMultimap
    public ImmutableCollection entries() {
        return this.entries();
    }

    public ImmutableSet entries() {
        ImmutableSet immutableSet0 = this.entries;
        if(immutableSet0 == null) {
            immutableSet0 = new EntrySet(this);
            this.entries = immutableSet0;
        }
        return immutableSet0;
    }

    @Override  // com.google.common.collect.ImmutableMultimap, com.google.common.collect.U5
    public Collection entries() {
        return this.entries();
    }

    @Override  // com.google.common.collect.U5
    public Set entries() {
        return this.entries();
    }

    public static ImmutableSetMultimap fromMapEntries(Collection collection0, Comparator comparator0) {
        if(collection0.isEmpty()) {
            return ImmutableSetMultimap.of();
        }
        V1 v10 = new V1(collection0.size());
        int v = 0;
        for(Object object0: collection0) {
            Object object1 = ((Map.Entry)object0).getKey();
            ImmutableSet immutableSet0 = ImmutableSetMultimap.valueSet(comparator0, ((Collection)((Map.Entry)object0).getValue()));
            if(!immutableSet0.isEmpty()) {
                v10.put(object1, immutableSet0);
                v = immutableSet0.size() + v;
            }
        }
        return new ImmutableSetMultimap(v10.buildOrThrow(), v, comparator0);
    }

    @Override  // com.google.common.collect.ImmutableMultimap
    public ImmutableCollection get(Object object0) {
        return this.get(object0);
    }

    public ImmutableSet get(Object object0) {
        return (ImmutableSet)c0.firstNonNull(((ImmutableSet)this.map.get(object0)), this.emptySet);
    }

    @Override  // com.google.common.collect.ImmutableMultimap, com.google.common.collect.U5
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.U5
    public Set get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.ImmutableMultimap
    public ImmutableMultimap inverse() {
        return this.inverse();
    }

    public ImmutableSetMultimap inverse() {
        ImmutableSetMultimap immutableSetMultimap0 = this.inverse;
        if(immutableSetMultimap0 == null) {
            immutableSetMultimap0 = this.invert();
            this.inverse = immutableSetMultimap0;
        }
        return immutableSetMultimap0;
    }

    private ImmutableSetMultimap invert() {
        k2 k20 = ImmutableSetMultimap.builder();
        for(Object object0: this.entries()) {
            k20.put(((Map.Entry)object0).getValue(), ((Map.Entry)object0).getKey());
        }
        ImmutableSetMultimap immutableSetMultimap0 = k20.build();
        immutableSetMultimap0.inverse = this;
        return immutableSetMultimap0;
    }

    public static ImmutableSetMultimap of() {
        return EmptyImmutableSetMultimap.INSTANCE;
    }

    public static ImmutableSetMultimap of(Object object0, Object object1) {
        k2 k20 = ImmutableSetMultimap.builder();
        k20.put(object0, object1);
        return k20.build();
    }

    public static ImmutableSetMultimap of(Object object0, Object object1, Object object2, Object object3) {
        k2 k20 = ImmutableSetMultimap.builder();
        k20.put(object0, object1);
        k20.put(object2, object3);
        return k20.build();
    }

    public static ImmutableSetMultimap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        k2 k20 = ImmutableSetMultimap.builder();
        k20.put(object0, object1);
        k20.put(object2, object3);
        k20.put(object4, object5);
        return k20.build();
    }

    public static ImmutableSetMultimap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        k2 k20 = ImmutableSetMultimap.builder();
        k20.put(object0, object1);
        k20.put(object2, object3);
        k20.put(object4, object5);
        k20.put(object6, object7);
        return k20.build();
    }

    public static ImmutableSetMultimap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9) {
        k2 k20 = ImmutableSetMultimap.builder();
        k20.put(object0, object1);
        k20.put(object2, object3);
        k20.put(object4, object5);
        k20.put(object6, object7);
        k20.put(object8, object9);
        return k20.build();
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        ImmutableMap immutableMap0;
        objectInputStream0.defaultReadObject();
        Comparator comparator0 = (Comparator)objectInputStream0.readObject();
        int v = objectInputStream0.readInt();
        if(v < 0) {
            throw new InvalidObjectException("Invalid key count " + v);
        }
        V1 v10 = ImmutableMap.builder();
        int v1 = 0;
        int v2 = 0;
        while(v1 < v) {
            Object object0 = objectInputStream0.readObject();
            int v3 = objectInputStream0.readInt();
            if(v3 <= 0) {
                throw new InvalidObjectException("Invalid value count " + v3);
            }
            j2 j20 = ImmutableSetMultimap.valuesBuilder(comparator0);
            for(int v4 = 0; v4 < v3; ++v4) {
                j20.add(objectInputStream0.readObject());
            }
            ImmutableSet immutableSet0 = j20.build();
            if(immutableSet0.size() == v3) {
                v10.put(object0, immutableSet0);
                v2 += v3;
                ++v1;
                continue;
            }
            String s = String.valueOf(object0);
            throw new InvalidObjectException(z.k(s.length() + 40, "Duplicate key-value pairs exist for key ", s));
        }
        try {
            immutableMap0 = v10.buildOrThrow();
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            throw (InvalidObjectException)new InvalidObjectException(illegalArgumentException0.getMessage()).initCause(illegalArgumentException0);
        }
        c2.a.d(this, immutableMap0);
        c2.b.getClass();
        try {
            ((Field)c2.b.a).set(this, v2);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new AssertionError(illegalAccessException0);
        }
        ImmutableSet immutableSet1 = ImmutableSetMultimap.emptySet(comparator0);
        l2.a.d(this, immutableSet1);
    }

    @Override  // com.google.common.collect.ImmutableMultimap
    @Deprecated
    public ImmutableCollection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Deprecated
    public final ImmutableSet removeAll(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.ImmutableMultimap, com.google.common.collect.U5
    @Deprecated
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.U5
    @Deprecated
    public Set removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.ImmutableMultimap
    @Deprecated
    public ImmutableCollection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Deprecated
    public final ImmutableSet replaceValues(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.ImmutableMultimap, com.google.common.collect.U5
    @Deprecated
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.U5
    @Deprecated
    public Set replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    // 去混淆评级： 低(20)
    public Comparator valueComparator() {
        return this.emptySet instanceof ImmutableSortedSet ? ((ImmutableSortedSet)this.emptySet).comparator() : null;
    }

    private static ImmutableSet valueSet(Comparator comparator0, Collection collection0) {
        return comparator0 == null ? ImmutableSet.copyOf(collection0) : ImmutableSortedSet.copyOf(comparator0, collection0);
    }

    private static j2 valuesBuilder(Comparator comparator0) {
        return comparator0 == null ? new j2() : new p2(comparator0);
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeObject(this.valueComparator());
        V6.z(this, objectOutputStream0);
    }
}

