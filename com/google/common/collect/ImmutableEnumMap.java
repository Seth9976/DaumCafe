package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.EnumMap;
import java.util.Map.Entry;

final class ImmutableEnumMap extends IteratorBasedImmutableMap {
    static class EnumSerializedForm implements Serializable {
        final EnumMap delegate;
        private static final long serialVersionUID;

        public EnumSerializedForm(EnumMap enumMap0) {
            super();
            this.delegate = enumMap0;
        }

        public Object readResolve() {
            return new ImmutableEnumMap(this.delegate, null);
        }
    }

    private final transient EnumMap delegate;

    private ImmutableEnumMap(EnumMap enumMap0) {
        super();
        this.delegate = enumMap0;
        j0.checkArgument(!enumMap0.isEmpty());
    }

    public ImmutableEnumMap(EnumMap enumMap0, P1 p10) {
        this(enumMap0);
    }

    public static ImmutableMap asImmutable(EnumMap enumMap0) {
        switch(enumMap0.size()) {
            case 0: {
                return ImmutableMap.of();
            }
            case 1: {
                Map.Entry map$Entry0 = (Map.Entry)D2.getOnlyElement(enumMap0.entrySet());
                return ImmutableMap.of(((Enum)map$Entry0.getKey()), map$Entry0.getValue());
            }
            default: {
                return new ImmutableEnumMap(enumMap0);
            }
        }
    }

    @Override  // com.google.common.collect.ImmutableMap
    public boolean containsKey(Object object0) {
        return this.delegate.containsKey(object0);
    }

    @Override  // com.google.common.collect.ImmutableMap$IteratorBasedImmutableMap
    public x7 entryIterator() {
        return new h4(this.delegate.entrySet().iterator());
    }

    @Override  // com.google.common.collect.ImmutableMap
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof ImmutableEnumMap) {
            object0 = ((ImmutableEnumMap)object0).delegate;
        }
        return this.delegate.equals(object0);
    }

    @Override  // com.google.common.collect.ImmutableMap
    public Object get(Object object0) {
        return this.delegate.get(object0);
    }

    @Override  // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return false;
    }

    @Override  // com.google.common.collect.ImmutableMap
    public x7 keyIterator() {
        return S2.unmodifiableIterator(this.delegate.keySet().iterator());
    }

    @Override
    public int size() {
        return this.delegate.size();
    }

    @Override  // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return new EnumSerializedForm(this.delegate);
    }
}

