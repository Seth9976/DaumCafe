package net.daum.android.cafe.extension;

import U7.l;
import Z7.B;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.text.DecimalFormat;
import kotlin.jvm.internal.A;

public abstract class x {
    public static final int TEN_THOUSAND = 10000;
    public static final int THOUSAND = 1000;

    public static final int convertElseGet(int v, boolean z, l l0) {
        A.checkNotNullParameter(l0, "convert");
        return z ? ((Number)l0.invoke(v)).intValue() : v;
    }

    public static final String getFormattedCount(int v) {
        String s = new DecimalFormat("#,###,###").format(v);
        A.checkNotNullExpressionValue(s, "format(...)");
        return s;
    }

    public static final String getFormattedCountWithMax(int v, int v1) {
        int v2 = B.coerceAtMost(v, v1);
        if(v2 / 10000 > 0) {
            if(v2 / 10000 >= 100) {
                return x.getFormattedCount(v2 / 10000);
            }
            int v3 = v2 % 10000 / 1000;
            return v3 <= 0 ? x.getFormattedCount(v2 / 10000) : x.getFormattedCount(v2 / 10000) + "." + v3;
        }
        return x.getFormattedCount(v2);
    }

    public static final String getFormattedCountWithMaxAppendUnit(int v, int v1) {
        return a.p(x.getFormattedCountWithMax(v, v1), x.unitDividedBy10000(v, v1));
    }

    public static final String toHexColor(int v) {
        return j0.n(1, "#%06X", "format(...)", new Object[]{((int)(v & 0xFFFFFF))});
    }

    public static final String unitDividedBy10000(int v, int v1) {
        return (B.coerceAtMost(v, v1) / 10000 <= 0 ? "" : "만") + (v <= v1 ? "" : "+");
    }
}

