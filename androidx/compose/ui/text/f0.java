package androidx.compose.ui.text;

import O.i;
import O.l;
import O.m;
import O.s;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.text.style.E;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.text.style.z;
import g0.A;

public final class f0 {
    public static final int $stable;
    public static final f0 INSTANCE;

    static {
        f0.INSTANCE = new f0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void paint(T t0, a0 a00) {
        boolean z = a00.getHasVisualOverflow() && !Q.equals-impl0(a00.getLayoutInput().getOverflow-gIe3tQ8(), Q.Companion.getVisible-gIe3tQ8());
        if(z) {
            l l0 = m.Rect-tz77jQw(i.Companion.getZero-F1C5BW0(), s.Size(A.getWidth-impl(a00.getSize-YbymL2g()), A.getHeight-impl(a00.getSize-YbymL2g())));
            t0.save();
            T.clipRect-mtrdD-E$default(t0, l0, 0, 2, null);
        }
        S s0 = a00.getLayoutInput().getStyle().getSpanStyle$ui_text_release();
        z z1 = s0.getTextDecoration();
        if(z1 == null) {
            z1 = z.Companion.getNone();
        }
        u1 u10 = s0.getShadow() == null ? u1.Companion.getNone() : s0.getShadow();
        j j0 = s0.getDrawStyle();
        if(j0 == null) {
            j0 = androidx.compose.ui.graphics.drawscope.m.INSTANCE;
        }
        try {
            P p0 = s0.getBrush();
            if(p0 == null) {
                MultiParagraph.paint-LG529CI$default(a00.getMultiParagraph(), t0, (s0.getTextForegroundStyle$ui_text_release() == E.INSTANCE ? b0.Companion.getBlack-0d7_KjU() : s0.getTextForegroundStyle$ui_text_release().getColor-0d7_KjU()), u10, z1, j0, 0, 0x20, null);
                goto label_23;
            label_20:
                if(!z) {
                    throw throwable0;
                }
                goto label_21;
            }
            else {
                MultiParagraph.paint-hn5TExg$default(a00.getMultiParagraph(), t0, p0, (s0.getTextForegroundStyle$ui_text_release() == E.INSTANCE ? 1.0f : s0.getTextForegroundStyle$ui_text_release().getAlpha()), u10, z1, j0, 0, 0x40, null);
            }
            goto label_23;
        }
        catch(Throwable throwable0) {
            goto label_20;
        }
    label_21:
        t0.restore();
        throw throwable0;
    label_23:
        if(z) {
            t0.restore();
        }
    }
}

