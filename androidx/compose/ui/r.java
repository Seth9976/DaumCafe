package androidx.compose.ui;

import U7.l;
import U7.p;
import U7.q;
import kotlin.jvm.internal.A;

public final class r extends m {
    public final String e;
    public final Object f;
    public final Object g;
    public final Object h;

    public r(String s, Object object0, Object object1, Object object2, l l0, q q0) {
        super(l0, q0);
        this.e = s;
        this.f = object0;
        this.g = object1;
        this.h = object2;
    }

    @Override  // androidx.compose.ui.m
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.m
    public boolean any(l l0) {
        return super.any(l0);
    }

    // 去混淆评级： 中等(50)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof r && A.areEqual(this.e, ((r)object0).e) && A.areEqual(this.f, ((r)object0).f) && A.areEqual(this.g, ((r)object0).g) && A.areEqual(this.h, ((r)object0).h);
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

    public final Object getKey3() {
        return this.h;
    }

    @Override
    public int hashCode() {
        int v = this.e.hashCode();
        int v1 = 0;
        int v2 = this.f == null ? 0 : this.f.hashCode();
        int v3 = this.g == null ? 0 : this.g.hashCode();
        Object object0 = this.h;
        if(object0 != null) {
            v1 = object0.hashCode();
        }
        return ((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v1;
    }

    @Override  // androidx.compose.ui.m
    public w then(w w0) {
        return super.then(w0);
    }
}

