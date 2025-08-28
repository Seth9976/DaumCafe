package net.daum.android.cafe.v5.presentation.screen.composable.util;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.B;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.w;
import androidx.compose.ui.text.z;
import g0.d;
import g0.e;
import kotlin.jvm.internal.A;

public abstract class p {
    public static final w calculateParagraph(String s, int v, k0 k00, s s1, e e0) {
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(k00, "style");
        A.checkNotNullParameter(s1, "fontFamilyResolver");
        A.checkNotNullParameter(e0, "density");
        z z0 = p.calculateParagraphIntrinsics(s, e0, k00, s1);
        return B.Paragraph-_EkL_-Y$default(z0, d.Constraints$default(0, ((int)(((float)Math.ceil(z0.getMaxIntrinsicWidth())))), 0, 0, 13, null), v, false, 8, null);
    }

    public static w calculateParagraph$default(String s, int v, k0 k00, s s1, e e0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 1;
        }
        return p.calculateParagraph(s, v, k00, s1, e0);
    }

    public static final z calculateParagraphIntrinsics(String s, e e0, k0 k00, s s1) {
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(e0, "density");
        A.checkNotNullParameter(k00, "style");
        A.checkNotNullParameter(s1, "fontFamilyResolver");
        return androidx.compose.ui.text.A.ParagraphIntrinsics$default(s, k00, null, null, e0, s1, 12, null);
    }

    public static final float maxParagraphIntrinsicsWidth(String s, e e0, k0 k00, s s1, o o0, int v, int v1) {
        A.checkNotNullParameter(s, "text");
        if((v1 & 2) != 0) {
            e0 = (e)((androidx.compose.runtime.s)o0).consume(CompositionLocalsKt.getLocalDensity());
        }
        if((v1 & 4) != 0) {
            k00 = (k0)((androidx.compose.runtime.s)o0).consume(TextKt.getLocalTextStyle());
        }
        if((v1 & 8) != 0) {
            s1 = (s)((androidx.compose.runtime.s)o0).consume(CompositionLocalsKt.getLocalFontFamilyResolver());
        }
        return e0.toDp-u2uoSUM(p.calculateParagraphIntrinsics(s, e0, k00, s1).getMaxIntrinsicWidth());
    }

    public static final int paragraphBaseline(String s, int v, k0 k00, s s1, e e0, o o0, int v1, int v2) {
        A.checkNotNullParameter(s, "text");
        if((v2 & 2) != 0) {
            v = 1;
        }
        if((v2 & 4) != 0) {
            k00 = (k0)((androidx.compose.runtime.s)o0).consume(TextKt.getLocalTextStyle());
        }
        if((v2 & 8) != 0) {
            s1 = (s)((androidx.compose.runtime.s)o0).consume(CompositionLocalsKt.getLocalFontFamilyResolver());
        }
        if((v2 & 16) != 0) {
            e0 = (e)((androidx.compose.runtime.s)o0).consume(CompositionLocalsKt.getLocalDensity());
        }
        return (int)((AndroidParagraph)p.calculateParagraph(s, v, k00, s1, e0)).getFirstBaseline();
    }
}

