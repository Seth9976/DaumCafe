package androidx.glance.semantics;

import U7.l;
import U7.p;
import androidx.glance.x;
import androidx.glance.y;
import kotlin.jvm.internal.A;

public final class a implements x {
    public static final int $stable;
    public final SemanticsConfiguration a;

    public a(SemanticsConfiguration semanticsConfiguration0) {
        super();
        this.a = semanticsConfiguration0;
    }

    @Override  // androidx.glance.x
    public boolean all(l l0) {
        return x.super.all(l0);
    }

    @Override  // androidx.glance.x
    public boolean any(l l0) {
        return x.super.any(l0);
    }

    public final SemanticsConfiguration component1() {
        return this.a;
    }

    public final a copy(SemanticsConfiguration semanticsConfiguration0) {
        return new a(semanticsConfiguration0);
    }

    public static a copy$default(a a0, SemanticsConfiguration semanticsConfiguration0, int v, Object object0) {
        if((v & 1) != 0) {
            semanticsConfiguration0 = a0.a;
        }
        return a0.copy(semanticsConfiguration0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? A.areEqual(this.a, ((a)object0).a) : false;
    }

    @Override  // androidx.glance.x
    public Object foldIn(Object object0, p p0) {
        return x.super.foldIn(object0, p0);
    }

    @Override  // androidx.glance.x
    public Object foldOut(Object object0, p p0) {
        return x.super.foldOut(object0, p0);
    }

    public final SemanticsConfiguration getConfiguration() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // androidx.glance.x
    public y then(y y0) {
        return super.then(y0);
    }

    @Override
    public String toString() {
        return "SemanticsModifier(configuration=" + this.a + ')';
    }
}

