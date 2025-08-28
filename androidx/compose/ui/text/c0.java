package androidx.compose.ui.text;

import Z7.B;
import androidx.compose.ui.text.style.Q;
import g0.c;
import g0.d;
import kotlin.jvm.internal.s;

public final class c0 {
    public c0(s s0) {
        super();
    }

    public static final a0 access$layout(c0 c00, Z z0) {
        c00.getClass();
        MultiParagraphIntrinsics multiParagraphIntrinsics0 = new MultiParagraphIntrinsics(z0.getText(), m0.resolveDefaults(z0.getStyle(), z0.getLayoutDirection()), z0.getPlaceholders(), z0.getDensity(), z0.getFontFamilyResolver());
        int v = c.getMinWidth-impl(z0.getConstraints-msEJaDk());
        int v1 = !z0.getSoftWrap() && !Q.equals-impl0(z0.getOverflow-gIe3tQ8(), Q.Companion.getEllipsis-gIe3tQ8()) || !c.getHasBoundedWidth-impl(z0.getConstraints-msEJaDk()) ? 0x7FFFFFFF : c.getMaxWidth-impl(z0.getConstraints-msEJaDk());
        int v2 = z0.getSoftWrap() || !Q.equals-impl0(z0.getOverflow-gIe3tQ8(), Q.Companion.getEllipsis-gIe3tQ8()) ? z0.getMaxLines() : 1;
        if(v != v1) {
            v1 = B.coerceIn(androidx.compose.ui.text.B.ceilToInt(multiParagraphIntrinsics0.getMaxIntrinsicWidth()), v, v1);
        }
        MultiParagraph multiParagraph0 = new MultiParagraph(multiParagraphIntrinsics0, c.Companion.fitPrioritizingWidth-Zbe2FdA(0, v1, 0, c.getMaxHeight-impl(z0.getConstraints-msEJaDk())), v2, Q.equals-impl0(z0.getOverflow-gIe3tQ8(), Q.Companion.getEllipsis-gIe3tQ8()), null);
        return new a0(z0, multiParagraph0, d.constrain-4WqzIAM(z0.getConstraints-msEJaDk(), g0.B.IntSize(((int)(((float)Math.ceil(multiParagraph0.getWidth())))), ((int)(((float)Math.ceil(multiParagraph0.getHeight())))))), null);
    }
}

