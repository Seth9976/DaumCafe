package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.J;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.X;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.g;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.n0;
import androidx.compose.ui.text.o0;
import androidx.compose.ui.text.platform.extensions.c;
import androidx.compose.ui.text.q;
import androidx.compose.ui.text.r;
import androidx.compose.ui.text.style.y;
import androidx.compose.ui.text.style.z;
import g0.e;
import java.util.List;
import kotlin.jvm.internal.A;

public abstract class a {
    public static final SpannableString toAccessibilitySpannableString(i i0, e e0, s s0, v v0) {
        SpannableString spannableString0 = new SpannableString(i0.getText());
        List list0 = i0.getSpanStylesOrNull$ui_text_release();
        if(list0 != null) {
            int v1 = list0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                g g0 = (g)list0.get(v2);
                int v3 = g0.component2();
                int v4 = g0.component3();
                S s1 = S.copy-GSF8kmg$default(((S)g0.component1()), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0xFFDF, null);
                c.setColor-RPmYEkk(spannableString0, s1.getColor-0d7_KjU(), v3, v4);
                int v5 = v4;
                int v6 = v3;
                c.setFontSize-KmRG4DE(spannableString0, s1.getFontSize-XSAIIZE(), e0, v3, v5);
                if(s1.getFontWeight() != null || s1.getFontStyle-4Lr2A7w() != null) {
                    H h0 = s1.getFontStyle-4Lr2A7w();
                    spannableString0.setSpan(new StyleSpan(androidx.compose.ui.text.font.g.getAndroidTypefaceStyle-FO1MlWM((s1.getFontWeight() == null ? T.Companion.getNormal() : s1.getFontWeight()), (h0 == null ? H.Companion.getNormal-_-LCdwA() : h0.unbox-impl()))), v6, v5, 33);
                }
                if(s1.getFontFamily() != null) {
                    if(s1.getFontFamily() instanceof X) {
                        spannableString0.setSpan(new TypefaceSpan(((X)s1.getFontFamily()).getName()), v6, v5, 33);
                    }
                    else {
                        J j0 = s1.getFontSynthesis-ZQGJjVo();
                        Object object0 = s.resolve-DPcqOEQ$default(s0, s1.getFontFamily(), null, 0, (j0 == null ? J.Companion.getAll-GVVA2EU() : j0.unbox-impl()), 6, null).getValue();
                        A.checkNotNull(object0, "null cannot be cast to non-null type android.graphics.Typeface");
                        spannableString0.setSpan(j.INSTANCE.createTypefaceSpan(((Typeface)object0)), v6, v5, 33);
                    }
                }
                if(s1.getTextDecoration() != null) {
                    y y0 = z.Companion;
                    if(s1.getTextDecoration().contains(y0.getUnderline())) {
                        spannableString0.setSpan(new UnderlineSpan(), v6, v5, 33);
                    }
                    if(s1.getTextDecoration().contains(y0.getLineThrough())) {
                        spannableString0.setSpan(new StrikethroughSpan(), v6, v5, 33);
                    }
                }
                if(s1.getTextGeometricTransform() != null) {
                    spannableString0.setSpan(new ScaleXSpan(s1.getTextGeometricTransform().getScaleX()), v6, v5, 33);
                }
                c.setLocaleList(spannableString0, s1.getLocaleList(), v6, v5);
                c.setBackground-RPmYEkk(spannableString0, s1.getBackground-0d7_KjU(), v6, v5);
            }
        }
        List list1 = i0.getTtsAnnotations(0, i0.length());
        int v7 = list1.size();
        for(int v8 = 0; v8 < v7; ++v8) {
            g g1 = (g)list1.get(v8);
            spannableString0.setSpan(androidx.compose.ui.text.platform.extensions.e.toSpan(((n0)g1.component1())), g1.component2(), g1.component3(), 33);
        }
        List list2 = i0.getUrlAnnotations(0, i0.length());
        int v9 = list2.size();
        for(int v10 = 0; v10 < v9; ++v10) {
            g g2 = (g)list2.get(v10);
            spannableString0.setSpan(v0.toURLSpan(((o0)g2.component1())), g2.component2(), g2.component3(), 33);
        }
        List list3 = i0.getLinkAnnotations(0, i0.length());
        int v11 = list3.size();
        for(int v12 = 0; v12 < v11; ++v12) {
            g g3 = (g)list3.get(v12);
            if(g3.getStart() != g3.getEnd()) {
                r r0 = (r)g3.getItem();
                if(r0 instanceof q) {
                    r0.getLinkInteractionListener();
                    Object object1 = g3.getItem();
                    A.checkNotNull(object1, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                    spannableString0.setSpan(v0.toURLSpan(new g(((q)object1), g3.getStart(), g3.getEnd())), g3.getStart(), g3.getEnd(), 33);
                }
                else {
                    spannableString0.setSpan(v0.toClickableSpan(g3), g3.getStart(), g3.getEnd(), 33);
                }
            }
        }
        return spannableString0;
    }
}

