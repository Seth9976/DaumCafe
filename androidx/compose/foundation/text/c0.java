package androidx.compose.foundation.text;

import androidx.compose.ui.text.Z;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.e;
import java.util.List;
import kotlin.jvm.internal.A;

public abstract class c0 {
    public static final boolean canReuse-7_7YC6M(a0 a00, i i0, k0 k00, List list0, int v, boolean z, int v1, e e0, LayoutDirection layoutDirection0, s s0, long v2) {
        Z z1 = a00.getLayoutInput();
        if(a00.getMultiParagraph().getIntrinsics().getHasStaleResolvedFonts()) {
            return false;
        }
        if(!A.areEqual(z1.getText(), i0) || !z1.getStyle().hasSameLayoutAffectingAttributes(k00) || !A.areEqual(z1.getPlaceholders(), list0) || z1.getMaxLines() != v || z1.getSoftWrap() != z || !Q.equals-impl0(z1.getOverflow-gIe3tQ8(), v1) || !A.areEqual(z1.getDensity(), e0) || z1.getLayoutDirection() != layoutDirection0 || !A.areEqual(z1.getFontFamilyResolver(), s0) || c.getMinWidth-impl(v2) != c.getMinWidth-impl(z1.getConstraints-msEJaDk())) {
            return false;
        }
        return z || Q.equals-impl0(v1, Q.Companion.getEllipsis-gIe3tQ8()) ? c.getMaxWidth-impl(v2) == c.getMaxWidth-impl(z1.getConstraints-msEJaDk()) && c.getMaxHeight-impl(v2) == c.getMaxHeight-impl(z1.getConstraints-msEJaDk()) : true;
    }
}

