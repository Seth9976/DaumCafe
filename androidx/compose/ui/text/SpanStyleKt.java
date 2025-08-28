package androidx.compose.ui.text;

import U7.a;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.graphics.drawscope.m;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.J;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.W;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.style.C;
import androidx.compose.ui.text.style.G;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.b;
import androidx.compose.ui.text.style.c;
import androidx.compose.ui.text.style.z;
import f0.g;
import g0.E;
import g0.F;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class SpanStyleKt {
    public static final long a;
    public static final long b;
    public static final long c;
    public static final TextForegroundStyle d;

    static {
        SpanStyleKt.a = F.getSp(14);
        SpanStyleKt.b = F.getSp(0);
        SpanStyleKt.c = b0.Companion.getTransparent-0d7_KjU();
        long v = b0.Companion.getBlack-0d7_KjU();
        SpanStyleKt.d = TextForegroundStyle.Companion.from-8_81llA(v);
    }

    public static final S fastMerge-dSHsh3o(S s0, long v, P p0, float f, long v1, T t0, H h0, J j0, t t1, String s1, long v2, b b0, G g0, g g1, long v3, z z0, u1 u10, K k0, j j1) {
        K k1;
        u1 u11;
        z z2;
        j j2;
        long v4;
        G g2;
        if(!F.isUnspecified--R2X_6o(v1) && !E.equals-impl0(v1, s0.getFontSize-XSAIIZE())) {
            g2 = g0;
            v4 = v3;
            j2 = j1;
        }
        else if((p0 != null || v == 16L || b0.equals-impl0(v, s0.getTextForegroundStyle$ui_text_release().getColor-0d7_KjU())) && (h0 == null || A.areEqual(h0, s0.getFontStyle-4Lr2A7w())) && (t0 == null || A.areEqual(t0, s0.getFontWeight())) && (t1 == null || t1 == s0.getFontFamily()) && (F.isUnspecified--R2X_6o(v2) || E.equals-impl0(v2, s0.getLetterSpacing-XSAIIZE())) && (z0 == null || A.areEqual(z0, s0.getTextDecoration())) && A.areEqual(p0, s0.getTextForegroundStyle$ui_text_release().getBrush()) && (p0 == null || f == s0.getTextForegroundStyle$ui_text_release().getAlpha()) && (j0 == null || A.areEqual(j0, s0.getFontSynthesis-ZQGJjVo())) && (s1 == null || A.areEqual(s1, s0.getFontFeatureSettings())) && (b0 == null || A.areEqual(b0, s0.getBaselineShift-5SSeXJ0()))) {
            g2 = g0;
            if(g2 != null && !A.areEqual(g2, s0.getTextGeometricTransform()) || g1 != null && !A.areEqual(g1, s0.getLocaleList())) {
                v4 = v3;
                j2 = j1;
            }
            else {
                v4 = v3;
                if(v4 != 16L && !b0.equals-impl0(v4, s0.getBackground-0d7_KjU()) || u10 != null && !A.areEqual(u10, s0.getShadow()) || k0 != null && !A.areEqual(k0, s0.getPlatformStyle())) {
                    j2 = j1;
                }
                else {
                    j2 = j1;
                    if(j2 == null || A.areEqual(j2, s0.getDrawStyle())) {
                        return s0;
                    }
                }
            }
        }
        else {
            g2 = g0;
            v4 = v3;
            j2 = j1;
        }
        TextForegroundStyle textForegroundStyle0 = s0.getTextForegroundStyle$ui_text_release().merge((p0 == null ? TextForegroundStyle.Companion.from-8_81llA(v) : TextForegroundStyle.Companion.from(p0, f)));
        t t2 = t1 == null ? s0.getFontFamily() : t1;
        long v5 = F.isUnspecified--R2X_6o(v1) ? s0.getFontSize-XSAIIZE() : v1;
        if(t0 == null) {
            t0 = s0.getFontWeight();
        }
        if(h0 == null) {
            h0 = s0.getFontStyle-4Lr2A7w();
        }
        if(j0 == null) {
            j0 = s0.getFontSynthesis-ZQGJjVo();
        }
        String s2 = s1 == null ? s0.getFontFeatureSettings() : s1;
        long v6 = F.isUnspecified--R2X_6o(v2) ? s0.getLetterSpacing-XSAIIZE() : v2;
        if(b0 == null) {
            b0 = s0.getBaselineShift-5SSeXJ0();
        }
        if(g2 == null) {
            g2 = s0.getTextGeometricTransform();
        }
        g g3 = g1 == null ? s0.getLocaleList() : g1;
        if(v4 == 16L) {
            v4 = s0.getBackground-0d7_KjU();
        }
        z z1 = z0 == null ? s0.getTextDecoration() : z0;
        if(u10 == null) {
            u10 = s0.getShadow();
        }
        if(s0.getPlatformStyle() == null) {
            z2 = z1;
            u11 = u10;
            k1 = k0;
        }
        else {
            u11 = u10;
            if(k0 != null) {
            }
            z2 = z1;
            k1 = s0.getPlatformStyle();
        }
        if(j2 == null) {
            j2 = s0.getDrawStyle();
        }
        return new S(textForegroundStyle0, v5, t0, h0, j0, t2, s2, v6, b0, g2, g3, v4, z2, u11, k1, j2, null);
    }

    public static final S lerp(S s0, S s1, float f) {
        TextForegroundStyle textForegroundStyle0 = C.lerp(s0.getTextForegroundStyle$ui_text_release(), s1.getTextForegroundStyle$ui_text_release(), f);
        Object object0 = SpanStyleKt.lerpDiscrete(s0.getFontFamily(), s1.getFontFamily(), f);
        long v = SpanStyleKt.lerpTextUnitInheritable-C3pnCVY(s0.getFontSize-XSAIIZE(), s1.getFontSize-XSAIIZE(), f);
        T t0 = W.lerp((s0.getFontWeight() == null ? T.Companion.getNormal() : s0.getFontWeight()), (s1.getFontWeight() == null ? T.Companion.getNormal() : s1.getFontWeight()), f);
        Object object1 = SpanStyleKt.lerpDiscrete(s0.getFontStyle-4Lr2A7w(), s1.getFontStyle-4Lr2A7w(), f);
        Object object2 = SpanStyleKt.lerpDiscrete(s0.getFontSynthesis-ZQGJjVo(), s1.getFontSynthesis-ZQGJjVo(), f);
        Object object3 = SpanStyleKt.lerpDiscrete(s0.getFontFeatureSettings(), s1.getFontFeatureSettings(), f);
        long v1 = SpanStyleKt.lerpTextUnitInheritable-C3pnCVY(s0.getLetterSpacing-XSAIIZE(), s1.getLetterSpacing-XSAIIZE(), f);
        b b0 = s0.getBaselineShift-5SSeXJ0();
        b b1 = s1.getBaselineShift-5SSeXJ0();
        float f1 = c.lerp-jWV1Mfo((b0 == null ? 0.0f : b0.unbox-impl()), (b1 == null ? 0.0f : b1.unbox-impl()), f);
        G g0 = androidx.compose.ui.text.style.H.lerp((s0.getTextGeometricTransform() == null ? G.Companion.getNone$ui_text_release() : s0.getTextGeometricTransform()), (s1.getTextGeometricTransform() == null ? G.Companion.getNone$ui_text_release() : s1.getTextGeometricTransform()), f);
        Object object4 = SpanStyleKt.lerpDiscrete(s0.getLocaleList(), s1.getLocaleList(), f);
        long v2 = e0.lerp-jxsXWHM(s0.getBackground-0d7_KjU(), s1.getBackground-0d7_KjU(), f);
        z z0 = (z)SpanStyleKt.lerpDiscrete(s0.getTextDecoration(), s1.getTextDecoration(), f);
        u1 u10 = v1.lerp((s0.getShadow() == null ? new u1(0L, 0L, 0.0f, 7, null) : s0.getShadow()), (s1.getShadow() == null ? new u1(0L, 0L, 0.0f, 7, null) : s1.getShadow()), f);
        K k0 = s0.getPlatformStyle();
        K k1 = s1.getPlatformStyle();
        if(k0 == null && k1 == null) {
            return new S(textForegroundStyle0, v, t0, ((H)object1), ((J)object2), ((t)object0), ((String)object3), v1, b.box-impl(f1), g0, ((g)object4), v2, z0, u10, null, ((j)SpanStyleKt.lerpDiscrete(s0.getDrawStyle(), s1.getDrawStyle(), f)), null);
        }
        if(k0 == null) {
            k0 = K.Companion.getDefault();
        }
        if(k1 == null) {
            K.Companion.getDefault();
        }
        return new S(textForegroundStyle0, v, t0, ((H)object1), ((J)object2), ((t)object0), ((String)object3), v1, b.box-impl(f1), g0, ((g)object4), v2, z0, u10, k0, ((j)SpanStyleKt.lerpDiscrete(s0.getDrawStyle(), s1.getDrawStyle(), f)), null);
    }

    public static final Object lerpDiscrete(Object object0, Object object1, float f) {
        return ((double)f) < 0.5 ? object0 : object1;
    }

    // 去混淆评级： 低(20)
    public static final long lerpTextUnitInheritable-C3pnCVY(long v, long v1, float f) {
        return F.isUnspecified--R2X_6o(v) || F.isUnspecified--R2X_6o(v1) ? ((E)SpanStyleKt.lerpDiscrete(E.box-impl(v), E.box-impl(v1), f)).unbox-impl() : F.lerp-C3pnCVY(v, v1, f);
    }

    public static final S resolveSpanStyleDefaults(S s0) {
        TextForegroundStyle textForegroundStyle0 = s0.getTextForegroundStyle$ui_text_release().takeOrElse(androidx.compose.ui.text.SpanStyleKt.resolveSpanStyleDefaults.1.INSTANCE);
        long v = F.isUnspecified--R2X_6o(s0.getFontSize-XSAIIZE()) ? SpanStyleKt.a : s0.getFontSize-XSAIIZE();
        T t0 = s0.getFontWeight() == null ? T.Companion.getNormal() : s0.getFontWeight();
        H h0 = s0.getFontStyle-4Lr2A7w();
        H h1 = H.box-impl((h0 == null ? H.Companion.getNormal-_-LCdwA() : h0.unbox-impl()));
        J j0 = s0.getFontSynthesis-ZQGJjVo();
        J j1 = J.box-impl((j0 == null ? J.Companion.getAll-GVVA2EU() : j0.unbox-impl()));
        t t1 = s0.getFontFamily();
        if(t1 == null) {
            t1 = t.Companion.getDefault();
        }
        String s1 = s0.getFontFeatureSettings() == null ? "" : s0.getFontFeatureSettings();
        long v1 = F.isUnspecified--R2X_6o(s0.getLetterSpacing-XSAIIZE()) ? SpanStyleKt.b : s0.getLetterSpacing-XSAIIZE();
        b b0 = s0.getBaselineShift-5SSeXJ0();
        b b1 = b.box-impl((b0 == null ? b.Companion.getNone-y9eOQZs() : b0.unbox-impl()));
        G g0 = s0.getTextGeometricTransform() == null ? G.Companion.getNone$ui_text_release() : s0.getTextGeometricTransform();
        g g1 = s0.getLocaleList() == null ? g.Companion.getCurrent() : s0.getLocaleList();
        long v2 = s0.getBackground-0d7_KjU() == 16L ? SpanStyleKt.c : s0.getBackground-0d7_KjU();
        z z0 = s0.getTextDecoration() == null ? z.Companion.getNone() : s0.getTextDecoration();
        u1 u10 = s0.getShadow() == null ? u1.Companion.getNone() : s0.getShadow();
        K k0 = s0.getPlatformStyle();
        j j2 = s0.getDrawStyle();
        if(j2 == null) {
            j2 = m.INSTANCE;
        }
        return new S(textForegroundStyle0, v, t0, h1, j1, t1, s1, v1, b1, g0, g1, v2, z0, u10, k0, j2, null);

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.text.SpanStyleKt.resolveSpanStyleDefaults.1 extends Lambda implements a {
            public static final androidx.compose.ui.text.SpanStyleKt.resolveSpanStyleDefaults.1 INSTANCE;

            static {
                androidx.compose.ui.text.SpanStyleKt.resolveSpanStyleDefaults.1.INSTANCE = new androidx.compose.ui.text.SpanStyleKt.resolveSpanStyleDefaults.1();
            }

            public androidx.compose.ui.text.SpanStyleKt.resolveSpanStyleDefaults.1() {
                super(0);
            }

            public final TextForegroundStyle invoke() {
                return SpanStyleKt.d;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }
}

