package androidx.compose.foundation;

import U7.l;
import android.os.Build.VERSION;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.w;
import g0.j;
import g0.q;

public abstract class Z {
    public static final SemanticsPropertyKey a;

    static {
        Z.a = new SemanticsPropertyKey("MagnifierPositionInRoot", null, 2, null);
    }

    // 去混淆评级： 低(20)
    public static final boolean equalsIncludingNaN(float f, float f1) {
        return !Float.isNaN(f) || !Float.isNaN(f1) ? f == f1 : true;
    }

    public static final SemanticsPropertyKey getMagnifierPositionInRoot() {
        return Z.a;
    }

    public static final boolean isPlatformMagnifierSupported(int v) {
        return v >= 28;
    }

    public static boolean isPlatformMagnifierSupported$default(int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = Build.VERSION.SDK_INT;
        }
        return Z.isPlatformMagnifierSupported(v);
    }

    public static final w magnifier-UpNRX3w(w w0, l l0, l l1, l l2, float f, long v, float f1, float f2, boolean z) {
        return Z.magnifier-jPUL71Q$default(w0, l0, l1, l2, f, false, v, f1, f2, z, null, 0x200, null);
    }

    public static w magnifier-UpNRX3w$default(w w0, l l0, l l1, l l2, float f, long v, float f1, float f2, boolean z, int v1, Object object0) {
        l l3 = null;
        l l4 = (v1 & 2) == 0 ? l1 : null;
        if((v1 & 4) == 0) {
            l3 = l2;
        }
        float f3 = (v1 & 8) == 0 ? f : NaNf;
        long v2 = (v1 & 16) == 0 ? v : q.Companion.getUnspecified-MYxV2XQ();
        float f4 = (v1 & 0x20) == 0 ? f1 : j.Companion.getUnspecified-D9Ej5fM();
        float f5 = (v1 & 0x40) == 0 ? f2 : j.Companion.getUnspecified-D9Ej5fM();
        return (v1 & 0x80) == 0 ? Z.magnifier-UpNRX3w(w0, l0, l4, l3, f3, v2, f4, f5, z) : Z.magnifier-UpNRX3w(w0, l0, l4, l3, f3, v2, f4, f5, true);
    }

    public static final w magnifier-jPUL71Q(w w0, l l0, l l1, l l2, float f, boolean z, long v, float f1, float f2, boolean z1, p0 p00) {
        if(Z.isPlatformMagnifierSupported$default(0, 1, null)) {
            return p00 == null ? w0.then(new MagnifierElement(l0, l1, l2, f, z, v, f1, f2, z1, p0.Companion.getForCurrentPlatform(), null)) : w0.then(new MagnifierElement(l0, l1, l2, f, z, v, f1, f2, z1, p00, null));
        }
        return w0;
    }

    public static w magnifier-jPUL71Q$default(w w0, l l0, l l1, l l2, float f, boolean z, long v, float f1, float f2, boolean z1, p0 p00, int v1, Object object0) {
        p0 p01 = null;
        long v2 = (v1 & 0x20) == 0 ? v : q.Companion.getUnspecified-MYxV2XQ();
        float f3 = (v1 & 0x40) == 0 ? f1 : j.Companion.getUnspecified-D9Ej5fM();
        float f4 = (v1 & 0x80) == 0 ? f2 : j.Companion.getUnspecified-D9Ej5fM();
        if((v1 & 0x200) == 0) {
            p01 = p00;
        }
        return Z.magnifier-jPUL71Q(w0, l0, ((v1 & 2) == 0 ? l1 : null), ((v1 & 4) == 0 ? l2 : null), ((v1 & 8) == 0 ? f : NaNf), ((v1 & 16) == 0 ? z : false), v2, f3, f4, ((v1 & 0x100) == 0 ? z1 : true), p01);
    }
}

