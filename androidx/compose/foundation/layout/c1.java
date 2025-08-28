package androidx.compose.foundation.layout;

import O.i;
import O.j;
import Q1.s;
import android.graphics.Insets;
import com.kakao.adfit.n.A;
import g0.J;
import g0.K;
import r.x0;

public final class c1 implements h1 {
    @Override  // androidx.compose.foundation.layout.h1
    public Insets adjustInsets(Insets insets0, int v) {
        return s.d(A.c(insets0), A.x(insets0), A.D(insets0), v);
    }

    @Override  // androidx.compose.foundation.layout.h1
    public long consumedOffsets-MK-Hz9U(long v) {
        return j.Offset(0.0f, i.getY-impl(v));
    }

    @Override  // androidx.compose.foundation.layout.h1
    public long consumedVelocity-QWom1Mo(long v, float f) {
        return K.Velocity(0.0f, J.getY-impl(v) + f);
    }

    @Override  // androidx.compose.foundation.layout.h1
    public float hideMotion(float f, float f1) {
        return h1.super.hideMotion(f, f1);
    }

    @Override  // androidx.compose.foundation.layout.h1
    public float motionOf(float f, float f1) {
        return -f1;
    }

    @Override  // androidx.compose.foundation.layout.h1
    public float showMotion(float f, float f1) {
        return h1.super.showMotion(f, f1);
    }

    @Override  // androidx.compose.foundation.layout.h1
    public int valueOf(Insets insets0) {
        return x0.a(insets0);
    }
}

