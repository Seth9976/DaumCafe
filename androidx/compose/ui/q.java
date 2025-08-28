package androidx.compose.ui;

import U7.l;
import U7.p;
import kotlin.jvm.internal.A;

public final class q extends m {
    public final String e;
    public final Object f;
    public final Object g;

    public q(String s, Object object0, Object object1, l l0, U7.q q0) {
        super(l0, q0);
        this.e = s;
        this.f = object0;
        this.g = object1;
    }

    @Override  // androidx.compose.ui.m
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.m
    public boolean any(l l0) {
        return super.any(l0);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof q && A.areEqual(this.e, ((q)object0).e) && A.areEqual(this.f, ((q)object0).f) && A.areEqual(this.g, ((q)object0).g);
    }

    @Override  // androidx.compose.ui.m
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.m
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final String getFqName() {
        return this.e;
    }

    public final Object getKey1() {
        return this.f;
    }

    public final Object getKey2() {
        return this.g;
    }

    @Override
    public int hashCode() {
        int v = this.e.hashCode();
        int v1 = 0;
        int v2 = this.f == null ? 0 : this.f.hashCode();
        Object object0 = this.g;
        if(object0 != null) {
            v1 = object0.hashCode();
        }
        return (v * 0x1F + v2) * 0x1F + v1;
    }

    @Override  // androidx.compose.ui.m
    public w then(w w0) {
        return super.then(w0);
    }
}

