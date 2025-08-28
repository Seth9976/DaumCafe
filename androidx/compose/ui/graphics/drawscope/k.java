package androidx.compose.ui.graphics.drawscope;

import O.j;
import O.r;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.Z;

public interface k {
    static long access$getCenter-F1C5BW0$jd(k k0) {
        return k0.super.getCenter-F1C5BW0();
    }

    void clipPath-mtrdD-E(U0 arg1, int arg2);

    static void clipPath-mtrdD-E$default(k k0, U0 u00, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if((v1 & 2) != 0) {
            v = Z.Companion.getIntersect-rtfAjoo();
        }
        ((d)k0).clipPath-mtrdD-E(u00, v);
    }

    void clipRect-N_I0leg(float arg1, float arg2, float arg3, float arg4, int arg5);

    static void clipRect-N_I0leg$default(k k0, float f, float f1, float f2, float f3, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if((v1 & 1) != 0) {
            f = 0.0f;
        }
        if((v1 & 2) != 0) {
            f1 = 0.0f;
        }
        if((v1 & 4) != 0) {
            f2 = r.getWidth-impl(((d)k0).getSize-NH-jbRc());
        }
        if((v1 & 8) != 0) {
            f3 = r.getHeight-impl(((d)k0).getSize-NH-jbRc());
        }
        if((v1 & 16) != 0) {
            v = Z.Companion.getIntersect-rtfAjoo();
        }
        ((d)k0).clipRect-N_I0leg(f, f1, f2, f3, v);
    }

    default long getCenter-F1C5BW0() {
        return j.Offset(r.getWidth-impl(((d)this).getSize-NH-jbRc()) / 2.0f, r.getHeight-impl(((d)this).getSize-NH-jbRc()) / 2.0f);
    }

    long getSize-NH-jbRc();

    void inset(float arg1, float arg2, float arg3, float arg4);

    void rotate-Uv8p0NA(float arg1, long arg2);

    static void rotate-Uv8p0NA$default(k k0, float f, long v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rotate-Uv8p0NA");
        }
        if((v1 & 2) != 0) {
            v = ((d)k0).getCenter-F1C5BW0();
        }
        ((d)k0).rotate-Uv8p0NA(f, v);
    }

    void scale-0AR0LA0(float arg1, float arg2, long arg3);

    static void scale-0AR0LA0$default(k k0, float f, float f1, long v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scale-0AR0LA0");
        }
        if((v1 & 4) != 0) {
            v = ((d)k0).getCenter-F1C5BW0();
        }
        ((d)k0).scale-0AR0LA0(f, f1, v);
    }

    void transform-58bKbWc(float[] arg1);

    void translate(float arg1, float arg2);

    static void translate$default(k k0, float f, float f1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: translate");
        }
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        ((d)k0).translate(f, f1);
    }
}

