package androidx.compose.runtime;

import U7.l;
import U7.p;
import androidx.collection.ScatterSet;
import androidx.collection.Y;
import androidx.collection.l0;
import androidx.compose.runtime.tooling.f;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class RecomposeScopeImpl implements b1, u1 {
    public static final int $stable;
    public static final c1 Companion;
    public int a;
    public f1 b;
    public d c;
    public p d;
    public int e;
    public Y f;
    public l0 g;

    static {
        RecomposeScopeImpl.Companion = new c1(null);
        RecomposeScopeImpl.$stable = 8;
    }

    public RecomposeScopeImpl(f1 f10) {
        super();
        this.b = f10;
    }

    public static boolean a(V v0, l0 l00) {
        A.checkNotNull(v0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        M1 m10 = ((T)v0).getPolicy();
        if(m10 == null) {
            m10 = N1.structuralEqualityPolicy();
        }
        return !m10.equivalent(((S)((T)v0).getCurrentRecord()).getCurrentValue(), l00.get(((T)v0)));
    }

    public static final f access$getObserver$p(RecomposeScopeImpl recomposeScopeImpl0) {
        recomposeScopeImpl0.getClass();
        return null;
    }

    public static final void access$setObserver$p(RecomposeScopeImpl recomposeScopeImpl0, f f0) {
        recomposeScopeImpl0.getClass();
    }

    public final void adoptedBy(f1 f10) {
        this.b = f10;
    }

    public final void b(boolean z) {
        if(z) {
            this.a |= 0x20;
            return;
        }
        this.a &= -33;
    }

    public final void compose(o o0) {
        L l0;
        p p0 = this.d;
        if(p0 == null) {
            l0 = null;
        }
        else {
            p0.invoke(o0, 1);
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            throw new IllegalStateException("Invalid restart scope");
        }
    }

    public final l end(int v) {
        Y y0 = this.f;
        if(y0 != null && !this.getSkipped$runtime_release()) {
            Object[] arr_object = y0.keys;
            int[] arr_v = y0.values;
            long[] arr_v1 = y0.metadata;
            int v1 = arr_v1.length - 2;
            if(v1 >= 0) {
                int v2 = 0;
                while(true) {
                    long v3 = arr_v1[v2];
                    if((~v3 << 7 & v3 & 0x8080808080808080L) != 0x8080808080808080L) {
                        int v4 = 8 - (~(v2 - v1) >>> 0x1F);
                        for(int v5 = 0; v5 < v4; ++v5) {
                            if((0xFFL & v3) < 0x80L) {
                                int v6 = (v2 << 3) + v5;
                                Object object0 = arr_object[v6];
                                if(arr_v[v6] != v) {
                                    return new l(v, y0) {
                                        final Y $instances;
                                        final int $token;

                                        {
                                            RecomposeScopeImpl.this = recomposeScopeImpl0;
                                            this.$token = v;
                                            this.$instances = y0;
                                            super(1);
                                        }

                                        @Override  // U7.l
                                        public Object invoke(Object object0) {
                                            this.invoke(((u)object0));
                                            return L.INSTANCE;
                                        }

                                        public final void invoke(u u0) {
                                            if(RecomposeScopeImpl.this.e == this.$token && A.areEqual(this.$instances, RecomposeScopeImpl.this.f) && u0 instanceof z) {
                                                Y y0 = this.$instances;
                                                int v = this.$token;
                                                RecomposeScopeImpl recomposeScopeImpl0 = RecomposeScopeImpl.this;
                                                long[] arr_v = y0.metadata;
                                                int v1 = arr_v.length - 2;
                                                if(v1 >= 0) {
                                                    int v2 = 0;
                                                    while(true) {
                                                        long v3 = arr_v[v2];
                                                        if((~v3 << 7 & v3 & 0x8080808080808080L) != 0x8080808080808080L) {
                                                            int v4 = 8 - (~(v2 - v1) >>> 0x1F);
                                                            for(int v5 = 0; v5 < v4; ++v5) {
                                                                if((0xFFL & v3) < 0x80L) {
                                                                    int v6 = (v2 << 3) + v5;
                                                                    Object object0 = y0.keys[v6];
                                                                    boolean z = y0.values[v6] != v;
                                                                    if(z) {
                                                                        ((z)u0).removeObservation$runtime_release(object0, recomposeScopeImpl0);
                                                                        if(object0 instanceof V) {
                                                                            ((z)u0).removeDerivedStateObservation$runtime_release(((V)object0));
                                                                            l0 l00 = recomposeScopeImpl0.g;
                                                                            if(l00 != null) {
                                                                                l00.remove(object0);
                                                                            }
                                                                        }
                                                                    }
                                                                    if(z) {
                                                                        y0.removeValueAt(v6);
                                                                    }
                                                                }
                                                                v3 >>= 8;
                                                            }
                                                            if(v4 == 8) {
                                                                goto label_30;
                                                            }
                                                            break;
                                                        }
                                                    label_30:
                                                        if(v2 == v1) {
                                                            break;
                                                        }
                                                        ++v2;
                                                    }
                                                }
                                            }
                                        }
                                    };
                                }
                            }
                            v3 >>= 8;
                        }
                        if(v4 == 8) {
                            goto label_22;
                        }
                        break;
                    }
                label_22:
                    if(v2 == v1) {
                        break;
                    }
                    ++v2;
                }
            }
        }
        return null;
    }

    public final d getAnchor() {
        return this.c;
    }

    public final boolean getCanRecompose() {
        return this.d != null;
    }

    public final boolean getDefaultsInScope() {
        return (this.a & 2) != 0;
    }

    public final boolean getDefaultsInvalid() {
        return (this.a & 4) != 0;
    }

    public final boolean getForcedRecompose() {
        return (this.a & 0x40) != 0;
    }

    public final boolean getRequiresRecompose() {
        return (this.a & 8) != 0;
    }

    public final boolean getSkipped$runtime_release() {
        return (this.a & 16) != 0;
    }

    public final boolean getUsed() {
        return (this.a & 1) != 0;
    }

    public final boolean getValid() {
        if(this.b != null) {
            return this.c == null ? false : this.c.getValid();
        }
        return false;
    }

    @Override  // androidx.compose.runtime.b1
    public void invalidate() {
        f1 f10 = this.b;
        if(f10 != null) {
            f10.invalidate(this, null);
        }
    }

    public final InvalidationResult invalidateForResult(Object object0) {
        f1 f10 = this.b;
        if(f10 != null) {
            InvalidationResult invalidationResult0 = f10.invalidate(this, object0);
            return invalidationResult0 == null ? InvalidationResult.IGNORED : invalidationResult0;
        }
        return InvalidationResult.IGNORED;
    }

    public final boolean isConditional() {
        return this.g != null;
    }

    public final boolean isInvalidFor(Object object0) {
        if(object0 == null) {
            return true;
        }
        l0 l00 = this.g;
        if(l00 == null) {
            return true;
        }
        if(object0 instanceof V) {
            return RecomposeScopeImpl.a(((V)object0), l00);
        }
        if(object0 instanceof ScatterSet) {
            if(((ScatterSet)object0).isNotEmpty()) {
                Object[] arr_object = ((ScatterSet)object0).elements;
                long[] arr_v = ((ScatterSet)object0).metadata;
                int v = arr_v.length - 2;
                if(v >= 0) {
                    int v1 = 0;
                    while(true) {
                        long v2 = arr_v[v1];
                        if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                            int v3 = 8 - (~(v1 - v) >>> 0x1F);
                            int v4 = 0;
                            while(v4 < v3) {
                                if((0xFFL & v2) < 0x80L) {
                                    Object object1 = arr_object[(v1 << 3) + v4];
                                    if(object1 instanceof V && !RecomposeScopeImpl.a(((V)object1), l00)) {
                                        goto label_22;
                                    }
                                    return true;
                                }
                            label_22:
                                v2 >>= 8;
                                ++v4;
                            }
                            if(v3 == 8) {
                                goto label_26;
                            }
                            break;
                        }
                    label_26:
                        if(v1 == v) {
                            break;
                        }
                        ++v1;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final androidx.compose.runtime.tooling.d observe$runtime_release(f f0) {
        Object object0 = e1.access$getCallbackLock$p();
        __monitor_enter(object0);
        __monitor_exit(object0);
        return new d1(this);
    }

    public final void recordDerivedStateValue(V v0, Object object0) {
        l0 l00 = this.g;
        if(l00 == null) {
            l00 = new l0(0, 1, null);
            this.g = l00;
        }
        l00.set(v0, object0);
    }

    public final boolean recordRead(Object object0) {
        if((this.a & 0x20) != 0) {
            return false;
        }
        Y y0 = this.f;
        if(y0 == null) {
            y0 = new Y(0, 1, null);
            this.f = y0;
        }
        return y0.put(object0, this.e, -1) == this.e;
    }

    public final void release() {
        f1 f10 = this.b;
        if(f10 != null) {
            f10.recomposeScopeReleased(this);
        }
        this.b = null;
        this.f = null;
        this.g = null;
    }

    public final void rereadTrackedInstances() {
        f1 f10 = this.b;
        if(f10 != null) {
            Y y0 = this.f;
            if(y0 != null) {
                this.b(true);
                Object[] arr_object = y0.keys;
                int[] arr_v = y0.values;
                long[] arr_v1 = y0.metadata;
                int v = arr_v1.length - 2;
                if(v >= 0) {
                    try {
                        int v1 = 0;
                        while(true) {
                            long v2 = arr_v1[v1];
                            if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                                goto label_25;
                            }
                            int v3 = 8 - (~(v1 - v) >>> 0x1F);
                            for(int v4 = 0; v4 < v3; ++v4) {
                                if((0xFFL & v2) < 0x80L) {
                                    int v5 = (v1 << 3) + v4;
                                    Object object0 = arr_object[v5];
                                    int v6 = arr_v[v5];
                                    f10.recordReadOf(object0);
                                }
                                v2 >>= 8;
                            }
                            if(v3 == 8) {
                            label_25:
                                if(v1 != v) {
                                    ++v1;
                                    continue;
                                }
                            }
                            break;
                        }
                    }
                    catch(Throwable throwable0) {
                        this.b(false);
                        throw throwable0;
                    }
                }
                this.b(false);
            }
        }
    }

    public final void scopeSkipped() {
        this.a |= 16;
    }

    public final void setAnchor(d d0) {
        this.c = d0;
    }

    public final void setDefaultsInScope(boolean z) {
        if(z) {
            this.a |= 2;
            return;
        }
        this.a &= -3;
    }

    public final void setDefaultsInvalid(boolean z) {
        if(z) {
            this.a |= 4;
            return;
        }
        this.a &= -5;
    }

    public final void setForcedRecompose(boolean z) {
        if(z) {
            this.a |= 0x40;
            return;
        }
        this.a &= -65;
    }

    public final void setRequiresRecompose(boolean z) {
        if(z) {
            this.a |= 8;
            return;
        }
        this.a &= -9;
    }

    public final void setUsed(boolean z) {
        if(z) {
            this.a |= 1;
            return;
        }
        this.a &= -2;
    }

    public final void start(int v) {
        this.e = v;
        this.a &= -17;
    }

    @Override  // androidx.compose.runtime.u1
    public void updateScope(p p0) {
        this.d = p0;
    }
}

