package androidx.compose.runtime.internal;

import H.k;
import I.e;
import I.v;
import I.w;
import androidx.compose.runtime.B;
import androidx.compose.runtime.G;
import androidx.compose.runtime.R0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.f2;
import kotlin.jvm.internal.A;

public final class g extends e implements S0 {
    public static final int $stable;
    public static final f Companion;
    public static final g g;

    static {
        g.Companion = new f(null);
        w w0 = w.Companion.getEMPTY$runtime_release();
        A.checkNotNull(w0, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        g.g = new g(w0, 0);
    }

    public g(w w0, int v) {
        super(w0, v);
    }

    public static final g access$getEmpty$cp() {
        return g.g;
    }

    @Override  // I.e, androidx.compose.runtime.S0
    public k builder() {
        return this.builder();
    }

    @Override  // I.e
    public I.g builder() {
        return this.builder();
    }

    @Override  // androidx.compose.runtime.S0
    public R0 builder() {
        return this.builder();
    }

    public androidx.compose.runtime.internal.e builder() {
        return new androidx.compose.runtime.internal.e(this);
    }

    public boolean containsKey(B b0) {
        return super.containsKey(b0);
    }

    @Override  // I.e
    public final boolean containsKey(Object object0) {
        return object0 instanceof B ? this.containsKey(((B)object0)) : false;
    }

    public boolean containsValue(f2 f20) {
        return super.containsValue(f20);
    }

    @Override  // kotlin.collections.m
    public final boolean containsValue(Object object0) {
        return object0 instanceof f2 ? this.containsValue(((f2)object0)) : false;
    }

    public f2 get(B b0) {
        return (f2)super.get(b0);
    }

    public final f2 get(Object object0) {
        return object0 instanceof B ? this.get(((B)object0)) : null;
    }

    @Override  // androidx.compose.runtime.S0
    public Object get(B b0) {
        return G.read(this, b0);
    }

    @Override  // I.e
    public final Object get(Object object0) {
        return !(object0 instanceof B) ? null : this.get(((B)object0));
    }

    @Override  // androidx.compose.runtime.S0
    public Object getCurrentValue(B b0) {
        return S0.super.getCurrentValue(b0);
    }

    @Override  // I.e, androidx.compose.runtime.S0
    public H.f getEntries() {
        return super.getEntries();
    }

    public f2 getOrDefault(B b0, f2 f20) {
        return (f2)super.getOrDefault(b0, f20);
    }

    public final f2 getOrDefault(Object object0, f2 f20) {
        return object0 instanceof B ? this.getOrDefault(((B)object0), f20) : f20;
    }

    @Override
    public final Object getOrDefault(Object object0, Object object1) {
        return !(object0 instanceof B) ? object1 : this.getOrDefault(((B)object0), ((f2)object1));
    }

    @Override  // androidx.compose.runtime.S0
    public S0 putValue(B b0, f2 f20) {
        v v0 = this.getNode$runtime_release().put(b0.hashCode(), b0, f20, 0);
        return v0 == null ? this : new g(v0.getNode(), v0.getSizeDelta() + this.size());
    }
}

