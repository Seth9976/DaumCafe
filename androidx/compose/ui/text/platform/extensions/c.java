package androidx.compose.ui.text.platform.extensions;

import U7.q;
import U7.r;
import W7.d;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan.Standard;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.graphics.r1;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.g;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.ui.text.style.J;
import androidx.compose.ui.text.style.b;
import androidx.compose.ui.text.style.u;
import androidx.compose.ui.text.style.v;
import androidx.compose.ui.text.style.z;
import d0.f;
import d0.h;
import d0.i;
import d0.n;
import d0.o;
import d0.p;
import g0.E;
import g0.F;
import g0.G;
import g0.H;
import g0.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.text.Y;

public abstract class c {
    public static final float a(long v, float f, e e0) {
        long v1 = E.getType-UIouoOA(v);
        G g0 = H.Companion;
        if(H.equals-impl0(v1, g0.getSp-UIouoOA())) {
            return ((double)e0.getFontScale()) > 1.05 ? E.getValue-impl(v) / E.getValue-impl(e0.toSp-kPz2Gy4(f)) * f : e0.toPx--R2X_6o(v);
        }
        return H.equals-impl0(v1, g0.getEm-UIouoOA()) ? E.getValue-impl(v) * f : NaNf;
    }

    public static final void flattenFontStylesAndApply(S s0, List list0, q q0) {
        if(list0.size() <= 1) {
            if(!list0.isEmpty()) {
                S s1 = (S)((g)list0.get(0)).getItem();
                if(s0 != null) {
                    s1 = s0.merge(s1);
                }
                q0.invoke(s1, ((g)list0.get(0)).getStart(), ((g)list0.get(0)).getEnd());
            }
            return;
        }
        int v = list0.size();
        Integer[] arr_integer = new Integer[v * 2];
        for(int v1 = 0; v1 < v * 2; ++v1) {
            arr_integer[v1] = 0;
        }
        int v2 = list0.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            g g0 = (g)list0.get(v3);
            arr_integer[v3] = g0.getStart();
            arr_integer[v3 + v] = g0.getEnd();
        }
        kotlin.collections.G.sort(arr_integer);
        int v4 = ((Number)b0.first(arr_integer)).intValue();
        for(int v5 = 0; v5 < v * 2; ++v5) {
            Integer integer0 = arr_integer[v5];
            int v6 = (int)integer0;
            if(v6 != v4) {
                int v7 = list0.size();
                S s2 = s0;
                for(int v8 = 0; v8 < v7; ++v8) {
                    g g1 = (g)list0.get(v8);
                    if(g1.getStart() != g1.getEnd() && AnnotatedStringKt.intersect(v4, v6, g1.getStart(), g1.getEnd())) {
                        S s3 = (S)g1.getItem();
                        s2 = s2 == null ? s3 : s2.merge(s3);
                    }
                }
                if(s2 != null) {
                    q0.invoke(s2, v4, integer0);
                }
                v4 = v6;
            }
        }
    }

    public static final void setBackground-RPmYEkk(Spannable spannable0, long v, int v1, int v2) {
        if(v != 16L) {
            c.setSpan(spannable0, new BackgroundColorSpan(e0.toArgb-8_81llA(v)), v1, v2);
        }
    }

    public static final void setColor-RPmYEkk(Spannable spannable0, long v, int v1, int v2) {
        if(v != 16L) {
            c.setSpan(spannable0, new ForegroundColorSpan(e0.toArgb-8_81llA(v)), v1, v2);
        }
    }

    public static final void setFontSize-KmRG4DE(Spannable spannable0, long v, e e0, int v1, int v2) {
        long v3 = E.getType-UIouoOA(v);
        G g0 = H.Companion;
        if(H.equals-impl0(v3, g0.getSp-UIouoOA())) {
            c.setSpan(spannable0, new AbsoluteSizeSpan(d.roundToInt(e0.toPx--R2X_6o(v)), false), v1, v2);
            return;
        }
        if(H.equals-impl0(v3, g0.getEm-UIouoOA())) {
            c.setSpan(spannable0, new RelativeSizeSpan(E.getValue-impl(v)), v1, v2);
        }
    }

    public static final void setLineHeight-KmRG4DE(Spannable spannable0, long v, float f, e e0, v v1) {
        float f1 = c.a(v, f, e0);
        if(!Float.isNaN(f1)) {
            c.setSpan(spannable0, new i(f1, 0, (spannable0.length() != 0 && Y.last(spannable0) != 10 ? spannable0.length() : spannable0.length() + 1), u.isTrimFirstLineTop-impl$ui_text_release(v1.getTrim-EVpEnUU()), u.isTrimLastLineBottom-impl$ui_text_release(v1.getTrim-EVpEnUU()), v1.getAlignment-PIaL0Z0()), 0, spannable0.length());
        }
    }

    public static final void setLineHeight-r9BaKPg(Spannable spannable0, long v, float f, e e0) {
        float f1 = c.a(v, f, e0);
        if(!Float.isNaN(f1)) {
            c.setSpan(spannable0, new h(f1), 0, spannable0.length());
        }
    }

    public static final void setLocaleList(Spannable spannable0, f0.g g0, int v, int v1) {
        if(g0 != null) {
            c.setSpan(spannable0, a.INSTANCE.localeSpan(g0), v, v1);
        }
    }

    public static final void setSpan(Spannable spannable0, Object object0, int v, int v1) {
        spannable0.setSpan(object0, v, v1, 33);
    }

    public static final void setSpanStyles(Spannable spannable0, k0 k00, List list0, e e0, r r0) {
        d0.g g4;
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v = list0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            Object object0 = list0.get(v2);
            if(androidx.compose.ui.text.platform.extensions.d.hasFontAttributes(((S)((g)object0).getItem())) || ((S)((g)object0).getItem()).getFontSynthesis-ZQGJjVo() != null) {
                arrayList0.add(object0);
            }
        }
        c.flattenFontStylesAndApply((androidx.compose.ui.text.platform.extensions.d.hasFontAttributes(k00.toSpanStyle()) || k00.getFontSynthesis-ZQGJjVo() != null ? new S(0L, 0L, k00.getFontWeight(), k00.getFontStyle-4Lr2A7w(), k00.getFontSynthesis-ZQGJjVo(), k00.getFontFamily(), null, 0L, null, null, null, 0L, null, null, null, null, 0xFFC3, null) : null), arrayList0, new SpannableExtensions_androidKt.setFontAttributes.1(spannable0, r0));
        int v3 = list0.size();
        boolean z = false;
        for(int v4 = 0; v4 < v3; ++v4) {
            g g0 = (g)list0.get(v4);
            int v5 = g0.getStart();
            int v6 = g0.getEnd();
            if(v5 >= 0 && v5 < spannable0.length() && v6 > v5 && v6 <= spannable0.length()) {
                int v7 = g0.getStart();
                int v8 = g0.getEnd();
                Object object1 = g0.getItem();
                b b0 = ((S)object1).getBaselineShift-5SSeXJ0();
                if(b0 != null) {
                    c.setSpan(spannable0, new d0.a(b0.unbox-impl()), v7, v8);
                }
                c.setColor-RPmYEkk(spannable0, ((S)object1).getColor-0d7_KjU(), v7, v8);
                P p0 = ((S)object1).getBrush();
                float f = ((S)object1).getAlpha();
                if(p0 != null) {
                    if(p0 instanceof x1) {
                        c.setColor-RPmYEkk(spannable0, ((x1)p0).getValue-0d7_KjU(), v7, v8);
                    }
                    else if(p0 instanceof r1) {
                        c.setSpan(spannable0, new ShaderBrushSpan(((r1)p0), f), v7, v8);
                    }
                }
                c.setTextDecoration(spannable0, ((S)object1).getTextDecoration(), v7, v8);
                c.setFontSize-KmRG4DE(spannable0, ((S)object1).getFontSize-XSAIIZE(), e0, v7, v8);
                String s = ((S)object1).getFontFeatureSettings();
                if(s != null) {
                    c.setSpan(spannable0, new d0.b(s), v7, v8);
                }
                androidx.compose.ui.text.style.G g1 = ((S)object1).getTextGeometricTransform();
                if(g1 != null) {
                    c.setSpan(spannable0, new ScaleXSpan(g1.getScaleX()), v7, v8);
                    c.setSpan(spannable0, new o(g1.getSkewX()), v7, v8);
                }
                c.setLocaleList(spannable0, ((S)object1).getLocaleList(), v7, v8);
                c.setBackground-RPmYEkk(spannable0, ((S)object1).getBackground-0d7_KjU(), v7, v8);
                u1 u10 = ((S)object1).getShadow();
                if(u10 != null) {
                    c.setSpan(spannable0, new n(e0.toArgb-8_81llA(u10.getColor-0d7_KjU()), O.i.getX-impl(u10.getOffset-F1C5BW0()), O.i.getY-impl(u10.getOffset-F1C5BW0()), androidx.compose.ui.text.platform.extensions.d.correctBlurRadius(u10.getBlurRadius())), v7, v8);
                }
                j j0 = ((S)object1).getDrawStyle();
                if(j0 != null) {
                    c.setSpan(spannable0, new androidx.compose.ui.text.platform.style.a(j0), v7, v8);
                }
                S s1 = (S)g0.getItem();
                if(H.equals-impl0(E.getType-UIouoOA(s1.getLetterSpacing-XSAIIZE()), H.Companion.getSp-UIouoOA()) || H.equals-impl0(E.getType-UIouoOA(s1.getLetterSpacing-XSAIIZE()), H.Companion.getEm-UIouoOA())) {
                    z = true;
                }
            }
        }
        if(z) {
            int v9 = list0.size();
            for(int v1 = 0; v1 < v9; ++v1) {
                g g2 = (g)list0.get(v1);
                int v10 = g2.getStart();
                int v11 = g2.getEnd();
                S s2 = (S)g2.getItem();
                if(v10 >= 0 && v10 < spannable0.length() && v11 > v10 && v11 <= spannable0.length()) {
                    long v12 = s2.getLetterSpacing-XSAIIZE();
                    long v13 = E.getType-UIouoOA(v12);
                    G g3 = H.Companion;
                    if(H.equals-impl0(v13, g3.getSp-UIouoOA())) {
                        g4 = new d0.g(e0.toPx--R2X_6o(v12));
                    }
                    else if(H.equals-impl0(v13, g3.getEm-UIouoOA())) {
                        g4 = new f(E.getValue-impl(v12));
                    }
                    else {
                        g4 = null;
                    }
                    if(g4 != null) {
                        c.setSpan(spannable0, g4, v10, v11);
                    }
                }
            }
        }
    }

    public static final void setTextDecoration(Spannable spannable0, z z0, int v, int v1) {
        if(z0 != null) {
            c.setSpan(spannable0, new p(z0.contains(z.Companion.getUnderline()), z0.contains(z.Companion.getLineThrough())), v, v1);
        }
    }

    public static final void setTextIndent(Spannable spannable0, J j0, float f, e e0) {
        float f2;
        if(j0 != null && (!E.equals-impl0(j0.getFirstLine-XSAIIZE(), F.getSp(0)) || !E.equals-impl0(j0.getRestLine-XSAIIZE(), F.getSp(0))) && !F.isUnspecified--R2X_6o(j0.getFirstLine-XSAIIZE()) && !F.isUnspecified--R2X_6o(j0.getRestLine-XSAIIZE())) {
            long v = E.getType-UIouoOA(j0.getFirstLine-XSAIIZE());
            G g0 = H.Companion;
            float f1 = 0.0f;
            if(H.equals-impl0(v, g0.getSp-UIouoOA())) {
                f2 = e0.toPx--R2X_6o(j0.getFirstLine-XSAIIZE());
            }
            else {
                f2 = H.equals-impl0(v, g0.getEm-UIouoOA()) ? E.getValue-impl(j0.getFirstLine-XSAIIZE()) * f : 0.0f;
            }
            long v1 = E.getType-UIouoOA(j0.getRestLine-XSAIIZE());
            if(H.equals-impl0(v1, g0.getSp-UIouoOA())) {
                f1 = e0.toPx--R2X_6o(j0.getRestLine-XSAIIZE());
            }
            else if(H.equals-impl0(v1, g0.getEm-UIouoOA())) {
                f1 = E.getValue-impl(j0.getRestLine-XSAIIZE()) * f;
            }
            c.setSpan(spannable0, new LeadingMarginSpan.Standard(((int)(((float)Math.ceil(f2)))), ((int)(((float)Math.ceil(f1))))), 0, spannable0.length());
        }
    }
}

