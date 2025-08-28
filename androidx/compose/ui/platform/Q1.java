package androidx.compose.ui.platform;

import O.b;
import O.l;
import O.o;
import androidx.compose.ui.graphics.B;
import androidx.compose.ui.graphics.L0;
import androidx.compose.ui.graphics.M0;
import androidx.compose.ui.graphics.N0;
import androidx.compose.ui.graphics.O0;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.r;
import kotlin.NoWhenBranchMatchedException;

public abstract class q1 {
    public static final boolean a(U0 u00, float f, float f1, U0 u01, U0 u02) {
        l l0 = new l(f - 0.005f, f1 - 0.005f, f + 0.005f, f1 + 0.005f);
        if(u01 == null) {
            u01 = B.Path();
        }
        U0.addRect$default(u01, l0, null, 2, null);
        if(u02 == null) {
            u02 = B.Path();
        }
        ((r)u02).op-N5in7k0(u00, u01, c1.Companion.getIntersect-b3I0S0c());
        ((r)u02).reset();
        ((r)u01).reset();
        return !((r)u02).isEmpty();
    }

    public static final boolean b(float f, float f1, long v, float f2, float f3) {
        float f4 = b.getX-impl(v);
        float f5 = b.getY-impl(v);
        return (f1 - f3) * (f1 - f3) / (f5 * f5) + (f - f2) * (f - f2) / (f4 * f4) <= 1.0f;
    }

    public static final boolean isInOutline(O0 o00, float f, float f1, U0 u00, U0 u01) {
        if(o00 instanceof M0) {
            l l0 = ((M0)o00).getRect();
            return l0.getLeft() <= f && f < l0.getRight() && l0.getTop() <= f1 && f1 < l0.getBottom();
        }
        if(o00 instanceof N0) {
            o o0 = ((N0)o00).getRoundRect();
            if(f >= o0.getLeft() && f < o0.getRight() && f1 >= o0.getTop() && f1 < o0.getBottom()) {
                if(b.getX-impl(o0.getTopRightCornerRadius-kKHJgLs()) + b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs()) <= o0.getWidth() && b.getX-impl(o0.getBottomRightCornerRadius-kKHJgLs()) + b.getX-impl(o0.getBottomLeftCornerRadius-kKHJgLs()) <= o0.getWidth() && b.getY-impl(o0.getBottomLeftCornerRadius-kKHJgLs()) + b.getY-impl(o0.getTopLeftCornerRadius-kKHJgLs()) <= o0.getHeight() && b.getY-impl(o0.getBottomRightCornerRadius-kKHJgLs()) + b.getY-impl(o0.getTopRightCornerRadius-kKHJgLs()) <= o0.getHeight()) {
                    float f2 = b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs()) + o0.getLeft();
                    float f3 = b.getY-impl(o0.getTopLeftCornerRadius-kKHJgLs()) + o0.getTop();
                    float f4 = o0.getRight() - b.getX-impl(o0.getTopRightCornerRadius-kKHJgLs());
                    float f5 = b.getY-impl(o0.getTopRightCornerRadius-kKHJgLs()) + o0.getTop();
                    float f6 = o0.getRight() - b.getX-impl(o0.getBottomRightCornerRadius-kKHJgLs());
                    float f7 = o0.getBottom() - b.getY-impl(o0.getBottomRightCornerRadius-kKHJgLs());
                    float f8 = o0.getBottom() - b.getY-impl(o0.getBottomLeftCornerRadius-kKHJgLs());
                    float f9 = b.getX-impl(o0.getBottomLeftCornerRadius-kKHJgLs()) + o0.getLeft();
                    if(f < f2 && f1 < f3) {
                        return q1.b(f, f1, o0.getTopLeftCornerRadius-kKHJgLs(), f2, f3);
                    }
                    if(f < f9 && f1 > f8) {
                        return q1.b(f, f1, o0.getBottomLeftCornerRadius-kKHJgLs(), f9, f8);
                    }
                    if(f > f4 && f1 < f5) {
                        return q1.b(f, f1, o0.getTopRightCornerRadius-kKHJgLs(), f4, f5);
                    }
                    return f <= f6 || f1 <= f7 ? true : q1.b(f, f1, o0.getBottomRightCornerRadius-kKHJgLs(), f6, f7);
                }
                U0 u02 = u01 == null ? B.Path() : u01;
                U0.addRoundRect$default(u02, o0, null, 2, null);
                return q1.a(u02, f, f1, u00, u01);
            }
            return false;
        }
        if(!(o00 instanceof L0)) {
            throw new NoWhenBranchMatchedException();
        }
        return q1.a(((L0)o00).getPath(), f, f1, u00, u01);
    }

    public static boolean isInOutline$default(O0 o00, float f, float f1, U0 u00, U0 u01, int v, Object object0) {
        if((v & 8) != 0) {
            u00 = null;
        }
        if((v & 16) != 0) {
            u01 = null;
        }
        return q1.isInOutline(o00, f, f1, u00, u01);
    }
}

