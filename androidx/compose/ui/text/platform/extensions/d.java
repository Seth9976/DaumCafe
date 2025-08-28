package androidx.compose.ui.text.platform.extensions;

import U7.r;
import android.graphics.Typeface;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.font.J;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.style.M;
import androidx.compose.ui.text.style.N;
import androidx.compose.ui.text.style.O;
import androidx.compose.ui.text.style.b;
import f0.g;
import g0.E;
import g0.G;
import g0.H;
import g0.e;
import kotlin.jvm.internal.A;

public abstract class d {
    public static final S applySpanStyle(AndroidTextPaint androidTextPaint0, S s0, r r0, e e0, boolean z) {
        long v = E.getType-UIouoOA(s0.getFontSize-XSAIIZE());
        G g0 = H.Companion;
        if(H.equals-impl0(v, g0.getSp-UIouoOA())) {
            androidTextPaint0.setTextSize(e0.toPx--R2X_6o(s0.getFontSize-XSAIIZE()));
        }
        else if(H.equals-impl0(v, g0.getEm-UIouoOA())) {
            androidTextPaint0.setTextSize(E.getValue-impl(s0.getFontSize-XSAIIZE()) * androidTextPaint0.getTextSize());
        }
        if(d.hasFontAttributes(s0)) {
            androidx.compose.ui.text.font.H h0 = s0.getFontStyle-4Lr2A7w();
            J j0 = s0.getFontSynthesis-ZQGJjVo();
            androidTextPaint0.setTypeface(((Typeface)r0.invoke(s0.getFontFamily(), (s0.getFontWeight() == null ? T.Companion.getNormal() : s0.getFontWeight()), androidx.compose.ui.text.font.H.box-impl((h0 == null ? androidx.compose.ui.text.font.H.Companion.getNormal-_-LCdwA() : h0.unbox-impl())), J.box-impl((j0 == null ? J.Companion.getAll-GVVA2EU() : j0.unbox-impl())))));
        }
        if(s0.getLocaleList() != null && !A.areEqual(s0.getLocaleList(), g.Companion.getCurrent())) {
            a.INSTANCE.setTextLocales(androidTextPaint0, s0.getLocaleList());
        }
        if(s0.getFontFeatureSettings() != null && !A.areEqual(s0.getFontFeatureSettings(), "")) {
            androidTextPaint0.setFontFeatureSettings(s0.getFontFeatureSettings());
        }
        if(s0.getTextGeometricTransform() != null && !A.areEqual(s0.getTextGeometricTransform(), androidx.compose.ui.text.style.G.Companion.getNone$ui_text_release())) {
            androidTextPaint0.setTextScaleX(s0.getTextGeometricTransform().getScaleX() * androidTextPaint0.getTextScaleX());
            androidTextPaint0.setTextSkewX(s0.getTextGeometricTransform().getSkewX() + androidTextPaint0.getTextSkewX());
        }
        androidTextPaint0.setColor-8_81llA(s0.getColor-0d7_KjU());
        P p0 = s0.getBrush();
        float f = s0.getAlpha();
        androidTextPaint0.setBrush-12SF9DM(p0, O.r.Companion.getUnspecified-NH-jbRc(), f);
        androidTextPaint0.setShadow(s0.getShadow());
        androidTextPaint0.setTextDecoration(s0.getTextDecoration());
        androidTextPaint0.setDrawStyle(s0.getDrawStyle());
        if(H.equals-impl0(E.getType-UIouoOA(s0.getLetterSpacing-XSAIIZE()), g0.getSp-UIouoOA()) && E.getValue-impl(s0.getLetterSpacing-XSAIIZE()) != 0.0f) {
            float f1 = androidTextPaint0.getTextSize();
            float f2 = androidTextPaint0.getTextScaleX() * f1;
            float f3 = e0.toPx--R2X_6o(s0.getLetterSpacing-XSAIIZE());
            if(f2 != 0.0f) {
                androidTextPaint0.setLetterSpacing(f3 / f2);
            }
        }
        else if(H.equals-impl0(E.getType-UIouoOA(s0.getLetterSpacing-XSAIIZE()), g0.getEm-UIouoOA())) {
            androidTextPaint0.setLetterSpacing(E.getValue-impl(s0.getLetterSpacing-XSAIIZE()));
        }
        long v1 = s0.getLetterSpacing-XSAIIZE();
        long v2 = s0.getBackground-0d7_KjU();
        b b0 = s0.getBaselineShift-5SSeXJ0();
        boolean z1 = false;
        boolean z2 = z && H.equals-impl0(E.getType-UIouoOA(v1), g0.getSp-UIouoOA()) && E.getValue-impl(v1) != 0.0f;
        a0 a00 = b0.Companion;
        boolean z3 = !b0.equals-impl0(v2, a00.getUnspecified-0d7_KjU()) && !b0.equals-impl0(v2, a00.getTransparent-0d7_KjU());
        if(b0 != null && !b.equals-impl0(b0.unbox-impl(), b.Companion.getNone-y9eOQZs())) {
            z1 = true;
        }
        if(z2 || z3 || z1) {
            if(!z2) {
                v1 = E.Companion.getUnspecified-XSAIIZE();
            }
            if(!z3) {
                v2 = a00.getUnspecified-0d7_KjU();
            }
            return z1 ? new S(0L, 0L, null, null, null, null, null, v1, b0, null, null, v2, null, null, null, null, 0xF67F, null) : new S(0L, 0L, null, null, null, null, null, v1, null, null, null, v2, null, null, null, null, 0xF67F, null);
        }
        return null;
    }

    public static S applySpanStyle$default(AndroidTextPaint androidTextPaint0, S s0, r r0, e e0, boolean z, int v, Object object0) {
        if((v & 8) != 0) {
            z = false;
        }
        return d.applySpanStyle(androidTextPaint0, s0, r0, e0, z);
    }

    public static final float correctBlurRadius(float f) {
        return f == 0.0f ? 1.401298E-45f : f;
    }

    public static final boolean hasFontAttributes(S s0) {
        return s0.getFontFamily() != null || s0.getFontStyle-4Lr2A7w() != null || s0.getFontWeight() != null;
    }

    public static final void setTextMotion(AndroidTextPaint androidTextPaint0, O o0) {
        if(o0 == null) {
            o0 = O.Companion.getStatic();
        }
        androidTextPaint0.setFlags((o0.getSubpixelTextPositioning$ui_text_release() ? androidTextPaint0.getFlags() | 0x80 : androidTextPaint0.getFlags() & 0xFFFFFF7F));
        int v = o0.getLinearity-4e0Vf04$ui_text_release();
        M m0 = N.Companion;
        if(N.equals-impl0(v, m0.getLinear-4e0Vf04())) {
            androidTextPaint0.setFlags(androidTextPaint0.getFlags() | 0x40);
            androidTextPaint0.setHinting(0);
            return;
        }
        if(N.equals-impl0(v, m0.getFontHinting-4e0Vf04())) {
            androidTextPaint0.getFlags();
            androidTextPaint0.setHinting(1);
            return;
        }
        if(N.equals-impl0(v, m0.getNone-4e0Vf04())) {
            androidTextPaint0.getFlags();
            androidTextPaint0.setHinting(0);
            return;
        }
        androidTextPaint0.getFlags();
    }
}

