package androidx.glance.layout;

import U7.l;
import U7.p;
import android.content.res.Resources;
import androidx.glance.x;
import androidx.glance.y;
import g0.j;
import kotlin.jvm.internal.A;

public final class s implements x {
    public static final int $stable;
    public final q a;
    public final q b;
    public final q c;
    public final q d;
    public final q e;
    public final q f;

    public s() {
        this(null, null, null, null, null, null, 0x3F, null);
    }

    public s(q q0, q q1, q q2, q q3, q q4, q q5) {
        super();
        this.a = q0;
        this.b = q1;
        this.c = q2;
        this.d = q3;
        this.e = q4;
        this.f = q5;
    }

    public s(q q0, q q1, q q2, q q3, q q4, q q5, int v, kotlin.jvm.internal.s s0) {
        if((v & 1) != 0) {
            q0 = new q(0.0f, null, 3, null);
        }
        if((v & 2) != 0) {
            q1 = new q(0.0f, null, 3, null);
        }
        if((v & 4) != 0) {
            q2 = new q(0.0f, null, 3, null);
        }
        if((v & 8) != 0) {
            q3 = new q(0.0f, null, 3, null);
        }
        if((v & 16) != 0) {
            q4 = new q(0.0f, null, 3, null);
        }
        if((v & 0x20) != 0) {
            q5 = new q(0.0f, null, 3, null);
        }
        this(q0, q1, q2, q3, q4, q5);
    }

    @Override  // androidx.glance.x
    public boolean all(l l0) {
        return x.super.all(l0);
    }

    @Override  // androidx.glance.x
    public boolean any(l l0) {
        return x.super.any(l0);
    }

    public final q component1() {
        return this.a;
    }

    public final q component2() {
        return this.b;
    }

    public final q component3() {
        return this.c;
    }

    public final q component4() {
        return this.d;
    }

    public final q component5() {
        return this.e;
    }

    public final q component6() {
        return this.f;
    }

    public final s copy(q q0, q q1, q q2, q q3, q q4, q q5) {
        return new s(q0, q1, q2, q3, q4, q5);
    }

    public static s copy$default(s s0, q q0, q q1, q q2, q q3, q q4, q q5, int v, Object object0) {
        if((v & 1) != 0) {
            q0 = s0.a;
        }
        if((v & 2) != 0) {
            q1 = s0.b;
        }
        if((v & 4) != 0) {
            q2 = s0.c;
        }
        if((v & 8) != 0) {
            q3 = s0.d;
        }
        if((v & 16) != 0) {
            q4 = s0.e;
        }
        if((v & 0x20) != 0) {
            q5 = s0.f;
        }
        return s0.copy(q0, q1, q2, q3, q4, q5);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof s)) {
            return false;
        }
        if(!A.areEqual(this.a, ((s)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((s)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((s)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((s)object0).d)) {
            return false;
        }
        return A.areEqual(this.e, ((s)object0).e) ? A.areEqual(this.f, ((s)object0).f) : false;
    }

    @Override  // androidx.glance.x
    public Object foldIn(Object object0, p p0) {
        return x.super.foldIn(object0, p0);
    }

    @Override  // androidx.glance.x
    public Object foldOut(Object object0, p p0) {
        return x.super.foldOut(object0, p0);
    }

    public final q getBottom() {
        return this.f;
    }

    public final q getEnd() {
        return this.e;
    }

    public final q getLeft() {
        return this.a;
    }

    public final q getRight() {
        return this.d;
    }

    public final q getStart() {
        return this.b;
    }

    public final q getTop() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.f.hashCode() + (this.e.hashCode() + (this.d.hashCode() + (this.c.hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F;
    }

    public final s plus(s s0) {
        return new s(this.a.plus(s0.a), this.b.plus(s0.b), this.c.plus(s0.c), this.d.plus(s0.d), this.e.plus(s0.e), this.f.plus(s0.f));
    }

    @Override  // androidx.glance.x
    public y then(y y0) {
        return super.then(y0);
    }

    public final r toDp(Resources resources0) {
        float f = this.a.getDp-D9Ej5fM();
        float f1 = j.constructor-impl(PaddingKt.access$toDp(this.a.getResourceIds(), resources0) + f);
        float f2 = this.b.getDp-D9Ej5fM();
        float f3 = j.constructor-impl(PaddingKt.access$toDp(this.b.getResourceIds(), resources0) + f2);
        float f4 = this.c.getDp-D9Ej5fM();
        float f5 = j.constructor-impl(PaddingKt.access$toDp(this.c.getResourceIds(), resources0) + f4);
        float f6 = this.d.getDp-D9Ej5fM();
        float f7 = j.constructor-impl(PaddingKt.access$toDp(this.d.getResourceIds(), resources0) + f6);
        float f8 = this.e.getDp-D9Ej5fM();
        float f9 = j.constructor-impl(PaddingKt.access$toDp(this.e.getResourceIds(), resources0) + f8);
        float f10 = this.f.getDp-D9Ej5fM();
        return new r(f1, f3, f5, f7, f9, j.constructor-impl(PaddingKt.access$toDp(this.f.getResourceIds(), resources0) + f10), null);
    }

    @Override
    public String toString() {
        return "PaddingModifier(left=" + this.a + ", start=" + this.b + ", top=" + this.c + ", right=" + this.d + ", end=" + this.e + ", bottom=" + this.f + ')';
    }
}

