package androidx.compose.animation;

import U7.p;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.a1;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.g;
import androidx.compose.ui.w;
import g0.A;
import g0.B;

public abstract class k {
    public static final long a;

    static {
        k.a = B.IntSize(0x80000000, 0x80000000);
    }

    public static final w animateContentSize(w w0, H h0, p p0) {
        return f.clipToBounds(w0).then(new SizeAnimationModifierElement(h0, g.Companion.getTopStart(), p0));
    }

    public static final w animateContentSize(w w0, H h0, g g0, p p0) {
        return f.clipToBounds(w0).then(new SizeAnimationModifierElement(h0, g0, p0));
    }

    public static w animateContentSize$default(w w0, H h0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = androidx.compose.animation.core.f.spring$default(0.0f, 400.0f, A.box-impl(a1.getVisibilityThreshold(A.Companion)), 1, null);
        }
        if((v & 2) != 0) {
            p0 = null;
        }
        return k.animateContentSize(w0, h0, p0);
    }

    public static w animateContentSize$default(w w0, H h0, g g0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = androidx.compose.animation.core.f.spring$default(0.0f, 400.0f, A.box-impl(a1.getVisibilityThreshold(A.Companion)), 1, null);
        }
        if((v & 2) != 0) {
            g0 = g.Companion.getTopStart();
        }
        if((v & 4) != 0) {
            p0 = null;
        }
        return k.animateContentSize(w0, h0, g0, p0);
    }

    public static final long getInvalidSize() {
        return k.a;
    }

    public static final boolean isValid-ozmzZPI(long v) {
        return !A.equals-impl0(v, k.a);
    }
}

