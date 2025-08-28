package a1;

import B.e;
import U7.l;
import U7.p;
import androidx.glance.x;
import androidx.glance.y;
import kotlin.jvm.internal.s;

public final class c implements x {
    public static final int $stable;
    public final a a;
    public final int b;

    public c(a a0, int v) {
        super();
        this.a = a0;
        this.b = v;
    }

    public c(a a0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            v = 0;
        }
        this(a0, v);
    }

    @Override  // androidx.glance.x
    public boolean all(l l0) {
        return x.super.all(l0);
    }

    @Override  // androidx.glance.x
    public boolean any(l l0) {
        return x.super.any(l0);
    }

    @Override  // androidx.glance.x
    public Object foldIn(Object object0, p p0) {
        return x.super.foldIn(object0, p0);
    }

    @Override  // androidx.glance.x
    public Object foldOut(Object object0, p p0) {
        return x.super.foldOut(object0, p0);
    }

    public final a getAction() {
        return this.a;
    }

    public final int getRippleOverride() {
        return this.b;
    }

    @Override  // androidx.glance.x
    public y then(y y0) {
        return super.then(y0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ActionModifier(action=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", rippleOverride=");
        return e.r(stringBuilder0, this.b, ')');
    }
}

