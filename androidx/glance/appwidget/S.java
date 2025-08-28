package androidx.glance.appwidget;

import B.e;
import U7.l;
import U7.p;
import androidx.glance.x;
import androidx.glance.y;

public final class s implements x {
    public static final int $stable;
    public final boolean a;

    public s(boolean z) {
        super();
        this.a = z;
    }

    @Override  // androidx.glance.x
    public boolean all(l l0) {
        return x.super.all(l0);
    }

    @Override  // androidx.glance.x
    public boolean any(l l0) {
        return x.super.any(l0);
    }

    public final boolean component1() {
        return this.a;
    }

    public final s copy(boolean z) {
        return new s(z);
    }

    public static s copy$default(s s0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = s0.a;
        }
        return s0.copy(z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof s ? this.a == ((s)object0).a : false;
    }

    @Override  // androidx.glance.x
    public Object foldIn(Object object0, p p0) {
        return x.super.foldIn(object0, p0);
    }

    @Override  // androidx.glance.x
    public Object foldOut(Object object0, p p0) {
        return x.super.foldOut(object0, p0);
    }

    public final boolean getClip() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.a);
    }

    @Override  // androidx.glance.x
    public y then(y y0) {
        return super.then(y0);
    }

    @Override
    public String toString() {
        return e.s(new StringBuilder("ClipToOutlineModifier(clip="), this.a, ')');
    }
}

