package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Map;

public final class ImmutableClassToInstanceMap extends r1 implements g0, Serializable {
    private static final ImmutableClassToInstanceMap EMPTY;
    private final ImmutableMap delegate;

    static {
        ImmutableClassToInstanceMap.EMPTY = new ImmutableClassToInstanceMap(ImmutableMap.of());
    }

    private ImmutableClassToInstanceMap(ImmutableMap immutableMap0) {
        super();
        this.delegate = immutableMap0;
    }

    public ImmutableClassToInstanceMap(ImmutableMap immutableMap0, L1 l10) {
        this(immutableMap0);
    }

    public static M1 builder() {
        return new M1();
    }

    // 去混淆评级： 低(20)
    public static ImmutableClassToInstanceMap copyOf(Map map0) {
        return map0 instanceof ImmutableClassToInstanceMap ? ((ImmutableClassToInstanceMap)map0) : new M1().putAll(map0).build();
    }

    @Override  // com.google.common.collect.w1
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.r1
    public Map delegate() {
        return this.delegate;
    }

    @Override  // com.google.common.collect.g0
    public Object getInstance(Class class0) {
        Object object0 = j0.checkNotNull(class0);
        return this.delegate.get(object0);
    }

    public static ImmutableClassToInstanceMap of() {
        return ImmutableClassToInstanceMap.EMPTY;
    }

    public static ImmutableClassToInstanceMap of(Class class0, Object object0) {
        return new ImmutableClassToInstanceMap(ImmutableMap.of(class0, object0));
    }

    @Override  // com.google.common.collect.g0
    @Deprecated
    public Object putInstance(Class class0, Object object0) {
        throw new UnsupportedOperationException();
    }

    // 去混淆评级： 低(20)
    public Object readResolve() {
        return this.isEmpty() ? ImmutableClassToInstanceMap.of() : this;
    }
}

