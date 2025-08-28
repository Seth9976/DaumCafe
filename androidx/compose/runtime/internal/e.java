package androidx.compose.runtime.internal;

import H.l;
import I.g;
import androidx.compose.runtime.B;
import androidx.compose.runtime.R0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.f2;

public final class e extends g implements R0 {
    public static final int $stable = 8;
    public androidx.compose.runtime.internal.g h;

    public e(androidx.compose.runtime.internal.g g0) {
        super(g0);
        this.h = g0;
    }

    @Override  // I.g, androidx.compose.runtime.R0
    public l build() {
        return this.build();
    }

    @Override  // I.g
    public I.e build() {
        return this.build();
    }

    @Override  // androidx.compose.runtime.R0
    public S0 build() {
        return this.build();
    }

    public androidx.compose.runtime.internal.g build() {
        androidx.compose.runtime.internal.g g0;
        if(this.getNode$runtime_release() == this.h.getNode$runtime_release()) {
            g0 = this.h;
        }
        else {
            this.c = new M.e();
            g0 = new androidx.compose.runtime.internal.g(this.getNode$runtime_release(), this.size());
        }
        this.h = g0;
        return g0;
    }

    public boolean containsKey(B b0) {
        return super.containsKey(b0);
    }

    @Override  // I.g
    public final boolean containsKey(Object object0) {
        return object0 instanceof B ? this.containsKey(((B)object0)) : false;
    }

    public boolean containsValue(f2 f20) {
        return super.containsValue(f20);
    }

    @Override
    public final boolean containsValue(Object object0) {
        return object0 instanceof f2 ? this.containsValue(((f2)object0)) : false;
    }

    public f2 get(B b0) {
        return (f2)super.get(b0);
    }

    public final f2 get(Object object0) {
        return object0 instanceof B ? this.get(((B)object0)) : null;
    }

    @Override  // I.g
    public final Object get(Object object0) {
        return !(object0 instanceof B) ? null : this.get(((B)object0));
    }

    public final androidx.compose.runtime.internal.g getMap$runtime_release() {
        return this.h;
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

    public f2 remove(B b0) {
        return (f2)super.remove(b0);
    }

    public final f2 remove(Object object0) {
        return object0 instanceof B ? this.remove(((B)object0)) : null;
    }

    @Override  // I.g
    public final Object remove(Object object0) {
        return !(object0 instanceof B) ? null : this.remove(((B)object0));
    }

    public final void setMap$runtime_release(androidx.compose.runtime.internal.g g0) {
        this.h = g0;
    }
}

