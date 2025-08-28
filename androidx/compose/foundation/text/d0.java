package androidx.compose.foundation.text;

import O.i;
import O.j;
import O.l;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.text.a0;
import kotlin.jvm.internal.s;

public final class d0 {
    public static final int $stable = 8;
    public final a0 a;
    public N b;
    public N c;

    public d0(a0 a00, N n0, N n1) {
        super();
        this.a = a00;
        this.b = n0;
        this.c = n1;
    }

    public d0(a0 a00, N n0, N n1, int v, s s0) {
        if((v & 2) != 0) {
            n0 = null;
        }
        if((v & 4) != 0) {
            n1 = null;
        }
        this(a00, n0, n1);
    }

    public final long a(long v) {
        l l0;
        N n0 = this.b;
        if(n0 != null) {
            if(n0.isAttached()) {
                N n1 = this.c;
                l0 = null;
                if(n1 != null) {
                    l0 = N.localBoundingBoxOf$default(n1, n0, false, 2, null);
                    return l0 == null ? e0.access$coerceIn-3MmeM6k(v, l.Companion.getZero()) : e0.access$coerceIn-3MmeM6k(v, l0);
                }
            }
            else {
                l0 = l.Companion.getZero();
            }
            return l0 == null ? e0.access$coerceIn-3MmeM6k(v, l.Companion.getZero()) : e0.access$coerceIn-3MmeM6k(v, l0);
        }
        return e0.access$coerceIn-3MmeM6k(v, l.Companion.getZero());
    }

    public final N getDecorationBoxCoordinates() {
        return this.c;
    }

    public final N getInnerTextFieldCoordinates() {
        return this.b;
    }

    public final int getLineEnd(int v, boolean z) {
        return this.a.getLineEnd(v, z);
    }

    public static int getLineEnd$default(d0 d00, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        return d00.getLineEnd(v, z);
    }

    public final int getLineForVerticalPosition(float f) {
        float f1 = i.getY-impl(this.translateDecorationToInnerCoordinates-MK-Hz9U$foundation_release(this.a(j.Offset(0.0f, f))));
        return this.a.getLineForVerticalPosition(f1);
    }

    public final int getOffsetForPosition-3MmeM6k(long v, boolean z) {
        if(z) {
            v = this.a(v);
        }
        long v1 = this.translateDecorationToInnerCoordinates-MK-Hz9U$foundation_release(v);
        return this.a.getOffsetForPosition-k-4lQ0M(v1);
    }

    public static int getOffsetForPosition-3MmeM6k$default(d0 d00, long v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = true;
        }
        return d00.getOffsetForPosition-3MmeM6k(v, z);
    }

    public final a0 getValue() {
        return this.a;
    }

    public final boolean isPositionOnText-k-4lQ0M(long v) {
        long v1 = this.translateDecorationToInnerCoordinates-MK-Hz9U$foundation_release(this.a(v));
        int v2 = this.a.getLineForVerticalPosition(i.getY-impl(v1));
        return i.getX-impl(v1) >= this.a.getLineLeft(v2) && i.getX-impl(v1) <= this.a.getLineRight(v2);
    }

    public final void setDecorationBoxCoordinates(N n0) {
        this.c = n0;
    }

    public final void setInnerTextFieldCoordinates(N n0) {
        this.b = n0;
    }

    public final long translateDecorationToInnerCoordinates-MK-Hz9U$foundation_release(long v) {
        N n0 = null;
        N n1 = this.b;
        if(n1 != null) {
            if(!n1.isAttached()) {
                n1 = null;
            }
            if(n1 != null) {
                N n2 = this.c;
                if(n2 != null) {
                    if(n2.isAttached()) {
                        n0 = n2;
                    }
                    return n0 == null ? v : n1.localPositionOf-R5De75A(n0, v);
                }
            }
        }
        return v;
    }

    public final long translateInnerToDecorationCoordinates-MK-Hz9U$foundation_release(long v) {
        N n0 = null;
        N n1 = this.b;
        if(n1 != null) {
            if(!n1.isAttached()) {
                n1 = null;
            }
            if(n1 != null) {
                N n2 = this.c;
                if(n2 != null) {
                    if(n2.isAttached()) {
                        n0 = n2;
                    }
                    return n0 == null ? v : n0.localPositionOf-R5De75A(n1, v);
                }
            }
        }
        return v;
    }
}

