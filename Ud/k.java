package ud;

import android.os.Build.VERSION;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.M;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.q;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.font.u;
import androidx.compose.ui.text.googlefonts.d;
import androidx.compose.ui.text.googlefonts.e;
import androidx.compose.ui.text.googlefonts.g;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.r;
import androidx.compose.ui.text.style.v;
import g0.F;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.a;

public abstract class k {
    public static final t a;
    public static final v b;
    public static final k0 c;
    public static final Z0 d;

    static {
        d d0 = new d("com.google.android.gms.fonts", "com.google.android.gms", P0.com_google_android_gms_fonts_certs);
        e e0 = new e("Roboto", false, 2, null);
        k.a = u.FontFamily(new q[]{g.Font-wCLgNak(e0, d0, T.Companion.getBold(), H.Companion.getNormal-_-LCdwA()), g.Font-wCLgNak(e0, d0, T.Companion.getMedium(), H.Companion.getNormal-_-LCdwA()), g.Font-wCLgNak(e0, d0, T.Companion.getLight(), H.Companion.getNormal-_-LCdwA())});
        v v0 = new v(r.Companion.getCenter-PIaL0Z0(), androidx.compose.ui.text.style.u.Companion.getNone-EVpEnUU(), null);
        k.b = v0;
        k0 k00 = k0.Companion.getDefault();
        M m0 = new M(false, 1, null);
        k.c = k0.copy-p1EtxEg$default(k00, 0L, 0L, T.Companion.getNormal(), null, null, null, null, (Build.VERSION.SDK_INT < 34 ? F.getSp(-0.3) : F.getSp(0)), null, null, null, 0L, null, null, null, 0, 0, F.getEm(1.5), null, m0, v0, 0, 0, null, 0xE5FF7B, null);
        k.d = CompositionLocalKt.staticCompositionLocalOf(new a(10));
    }

    public static final k0 access$withFontStyle(k0 k00, t t0) {
        return k00.getFontFamily() == null ? k0.copy-p1EtxEg$default(k00, 0L, 0L, null, null, null, t0, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFDF, null) : k0.copy-p1EtxEg$default(k00, 0L, 0L, null, null, null, k00.getFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFDF, null);
    }

    public static final k0 bold(k0 k00, boolean z) {
        A.checkNotNullParameter(k00, "<this>");
        return z ? k0.copy-p1EtxEg$default(k00, 0L, 0L, T.Companion.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFB, null) : k0.copy-p1EtxEg$default(k00, 0L, 0L, k00.getFontWeight(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFB, null);
    }

    public static k0 bold$default(k0 k00, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        return k.bold(k00, z);
    }

    public static final k0 color-4WTKRHQ(k0 k00, long v) {
        A.checkNotNullParameter(k00, "$this$color");
        return k0.copy-p1EtxEg$default(k00, v, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null);
    }

    public static final ud.d createCafeTypography() {
        return new ud.d(null, k0.copy-p1EtxEg$default(k.c, 0L, F.getSp(24), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), k0.copy-p1EtxEg$default(k.c, 0L, F.getSp(20), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), k0.copy-p1EtxEg$default(k.c, 0L, F.getSp(18), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), k0.copy-p1EtxEg$default(k.c, 0L, F.getSp(17), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), k0.copy-p1EtxEg$default(k.c, 0L, F.getSp(16), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), k0.copy-p1EtxEg$default(k.c, 0L, F.getSp(15), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), k0.copy-p1EtxEg$default(k.c, 0L, F.getSp(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), k0.copy-p1EtxEg$default(k.c, 0L, F.getSp(13), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), k0.copy-p1EtxEg$default(k.c, 0L, F.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), k0.copy-p1EtxEg$default(k.c, 0L, F.getSp(11), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), 1, null);
    }

    public static final v getDefaultLineHeightStyle() {
        return k.b;
    }

    public static final k0 getDefaultTextStyle() {
        return k.c;
    }

    public static final Z0 getLocalCafeTypography() {
        return k.d;
    }

    public static final t getRobotoFont() {
        return k.a;
    }

    public static final k0 nonScaledSp(k0 k00, boolean z, o o0, int v, int v1) {
        A.checkNotNullParameter(k00, "<this>");
        if(((v1 & 1) == 0 ? z : true)) {
            ((s)o0).startReplaceGroup(1438309079);
            long v2 = f.nonScaledSp-o2QH7mI(k00.getFontSize-XSAIIZE(), ((s)o0), 0);
            ((s)o0).endReplaceGroup();
            return k0.copy-p1EtxEg$default(k00, 0L, v2, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null);
        }
        ((s)o0).startReplaceGroup(1438309682);
        ((s)o0).endReplaceGroup();
        return k0.copy-p1EtxEg$default(k00, 0L, k00.getFontSize-XSAIIZE(), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null);
    }
}

