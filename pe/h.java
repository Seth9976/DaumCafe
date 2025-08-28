package pe;

import F7.a;
import io.reactivex.BackpressureStrategy;
import java.lang.reflect.Type;
import retrofit2.j;
import v7.A;
import v7.M;

public final class h implements j {
    public final Type a;
    public final M b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public h(Type type0, M m0, boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        super();
        this.a = type0;
        this.b = m0;
        this.c = z;
        this.d = z1;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = z6;
    }

    @Override  // retrofit2.j
    public Object adapt(retrofit2.h h0) {
        A a0 = this.c ? new d(h0, 0) : new d(h0, 1);
        if(this.d) {
            a0 = new b(a0, 1);
        }
        else if(this.e) {
            a0 = new b(a0, 0);
        }
        M m0 = this.b;
        if(m0 != null) {
            a0 = a0.subscribeOn(m0);
        }
        if(this.f) {
            return a0.toFlowable(BackpressureStrategy.LATEST);
        }
        if(this.g) {
            return a0.singleOrError();
        }
        if(this.h) {
            return a0.singleElement();
        }
        return this.i ? a0.ignoreElements() : a.onAssembly(a0);
    }

    @Override  // retrofit2.j
    public Type responseType() {
        return this.a;
    }
}

