package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map.Entry;

public class ImmutableListMultimap extends ImmutableMultimap implements h3 {
    private transient ImmutableListMultimap inverse;
    private static final long serialVersionUID;

    public ImmutableListMultimap(ImmutableMap immutableMap0, int v) {
        super(immutableMap0, v);
    }

    public static S1 builder() {
        return new S1();
    }

    public static ImmutableListMultimap copyOf(U4 u40) {
        if(u40.isEmpty()) {
            return ImmutableListMultimap.of();
        }
        return !(u40 instanceof ImmutableListMultimap) || ((ImmutableListMultimap)u40).isPartialView() ? ImmutableListMultimap.fromMapEntries(u40.asMap().entrySet(), null) : ((ImmutableListMultimap)u40);
    }

    public static ImmutableListMultimap copyOf(Iterable iterable0) {
        return new S1().putAll(iterable0).build();
    }

    public static ImmutableListMultimap fromMapEntries(Collection collection0, Comparator comparator0) {
        if(collection0.isEmpty()) {
            return ImmutableListMultimap.of();
        }
        V1 v10 = new V1(collection0.size());
        int v = 0;
        for(Object object0: collection0) {
            Object object1 = ((Map.Entry)object0).getKey();
            Collection collection1 = (Collection)((Map.Entry)object0).getValue();
            ImmutableList immutableList0 = comparator0 == null ? ImmutableList.copyOf(collection1) : ImmutableList.sortedCopyOf(comparator0, collection1);
            if(!immutableList0.isEmpty()) {
                v10.put(object1, immutableList0);
                v = immutableList0.size() + v;
            }
        }
        return new ImmutableListMultimap(v10.buildOrThrow(), v);
    }

    @Override  // com.google.common.collect.ImmutableMultimap
    public ImmutableCollection get(Object object0) {
        return this.get(object0);
    }

    public ImmutableList get(Object object0) {
        ImmutableList immutableList0 = (ImmutableList)this.map.get(object0);
        return immutableList0 == null ? ImmutableList.of() : immutableList0;
    }

    @Override  // com.google.common.collect.ImmutableMultimap, com.google.common.collect.h3
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.h3
    public List get(Object object0) {
        return this.get(object0);
    }

    public ImmutableListMultimap inverse() {
        ImmutableListMultimap immutableListMultimap0 = this.inverse;
        if(immutableListMultimap0 == null) {
            immutableListMultimap0 = this.invert();
            this.inverse = immutableListMultimap0;
        }
        return immutableListMultimap0;
    }

    @Override  // com.google.common.collect.ImmutableMultimap
    public ImmutableMultimap inverse() {
        return this.inverse();
    }

    private ImmutableListMultimap invert() {
        S1 s10 = ImmutableListMultimap.builder();
        for(Object object0: this.entries()) {
            s10.put(((Map.Entry)object0).getValue(), ((Map.Entry)object0).getKey());
        }
        ImmutableListMultimap immutableListMultimap0 = s10.build();
        immutableListMultimap0.inverse = this;
        return immutableListMultimap0;
    }

    public static ImmutableListMultimap of() {
        return EmptyImmutableListMultimap.INSTANCE;
    }

    public static ImmutableListMultimap of(Object object0, Object object1) {
        S1 s10 = ImmutableListMultimap.builder();
        s10.put(object0, object1);
        return s10.build();
    }

    public static ImmutableListMultimap of(Object object0, Object object1, Object object2, Object object3) {
        S1 s10 = ImmutableListMultimap.builder();
        s10.put(object0, object1);
        s10.put(object2, object3);
        return s10.build();
    }

    public static ImmutableListMultimap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        S1 s10 = ImmutableListMultimap.builder();
        s10.put(object0, object1);
        s10.put(object2, object3);
        s10.put(object4, object5);
        return s10.build();
    }

    public static ImmutableListMultimap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        S1 s10 = ImmutableListMultimap.builder();
        s10.put(object0, object1);
        s10.put(object2, object3);
        s10.put(object4, object5);
        s10.put(object6, object7);
        return s10.build();
    }

    public static ImmutableListMultimap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9) {
        S1 s10 = ImmutableListMultimap.builder();
        s10.put(object0, object1);
        s10.put(object2, object3);
        s10.put(object4, object5);
        s10.put(object6, object7);
        s10.put(object8, object9);
        return s10.build();
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        ImmutableMap immutableMap0;
        objectInputStream0.defaultReadObject();
        int v = objectInputStream0.readInt();
        if(v >= 0) {
            V1 v10 = ImmutableMap.builder();
            int v2 = 0;
            for(int v1 = 0; v1 < v; ++v1) {
                Object object0 = objectInputStream0.readObject();
                int v3 = objectInputStream0.readInt();
                if(v3 <= 0) {
                    throw new InvalidObjectException("Invalid value count " + v3);
                }
                R1 r10 = ImmutableList.builder();
                for(int v4 = 0; v4 < v3; ++v4) {
                    r10.add(objectInputStream0.readObject());
                }
                v10.put(object0, r10.build());
                v2 += v3;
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
                return;
            }
            catch(IllegalAccessException illegalAccessException0) {
                throw new AssertionError(illegalAccessException0);
            }
        }
        throw new InvalidObjectException("Invalid key count " + v);
    }

    @Override  // com.google.common.collect.ImmutableMultimap
    @Deprecated
    public ImmutableCollection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Deprecated
    public final ImmutableList removeAll(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.ImmutableMultimap, com.google.common.collect.h3
    @Deprecated
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.h3
    @Deprecated
    public List removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.ImmutableMultimap
    @Deprecated
    public ImmutableCollection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Deprecated
    public final ImmutableList replaceValues(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.ImmutableMultimap, com.google.common.collect.h3
    @Deprecated
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.h3
    @Deprecated
    public List replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        V6.z(this, objectOutputStream0);
    }
}

