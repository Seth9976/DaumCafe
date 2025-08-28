package androidx.compose.ui.graphics.vector;

import U7.l;
import androidx.compose.ui.graphics.P;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.widget.errorlayout.d;

public abstract class g {
    public static final Object access$peek(ArrayList arrayList0) {
        return d.b(arrayList0, 1);
    }

    public static final Object access$pop(ArrayList arrayList0) {
        return arrayList0.remove(arrayList0.size() - 1);
    }

    public static final boolean access$push(ArrayList arrayList0, Object object0) {
        return arrayList0.add(object0);
    }

    public static final androidx.compose.ui.graphics.vector.d group(androidx.compose.ui.graphics.vector.d d0, String s, float f, float f1, float f2, float f3, float f4, float f5, float f6, List list0, l l0) {
        d0.addGroup(s, f, f1, f2, f3, f4, f5, f6, list0);
        l0.invoke(d0);
        d0.clearGroup();
        return d0;
    }

    public static androidx.compose.ui.graphics.vector.d group$default(androidx.compose.ui.graphics.vector.d d0, String s, float f, float f1, float f2, float f3, float f4, float f5, float f6, List list0, l l0, int v, Object object0) {
        d0.addGroup(((v & 1) == 0 ? s : ""), ((v & 2) == 0 ? f : 0.0f), ((v & 4) == 0 ? f1 : 0.0f), ((v & 8) == 0 ? f2 : 0.0f), ((v & 16) == 0 ? f3 : 1.0f), ((v & 0x20) == 0 ? f4 : 1.0f), ((v & 0x40) == 0 ? f5 : 0.0f), ((v & 0x80) == 0 ? f6 : 0.0f), ((v & 0x100) == 0 ? list0 : K.getEmptyPath()));
        l0.invoke(d0);
        d0.clearGroup();
        return d0;
    }

    public static final androidx.compose.ui.graphics.vector.d path-R_LF-3I(androidx.compose.ui.graphics.vector.d d0, String s, P p0, float f, P p1, float f1, float f2, int v, int v1, float f3, int v2, l l0) {
        h h0 = new h();
        l0.invoke(h0);
        return androidx.compose.ui.graphics.vector.d.addPath-oIyEayM$default(d0, h0.getNodes(), v2, s, p0, f, p1, f1, f2, v, v1, f3, 0.0f, 0.0f, 0.0f, 0x3800, null);
    }

    public static androidx.compose.ui.graphics.vector.d path-R_LF-3I$default(androidx.compose.ui.graphics.vector.d d0, String s, P p0, float f, P p1, float f1, float f2, int v, int v1, float f3, int v2, l l0, int v3, Object object0) {
        h h0 = new h();
        l0.invoke(h0);
        return androidx.compose.ui.graphics.vector.d.addPath-oIyEayM$default(d0, h0.getNodes(), ((v3 & 0x200) == 0 ? v2 : K.getDefaultFillType()), ((v3 & 1) == 0 ? s : ""), ((v3 & 2) == 0 ? p0 : null), ((v3 & 4) == 0 ? f : 1.0f), ((v3 & 8) == 0 ? p1 : null), ((v3 & 16) == 0 ? f1 : 1.0f), ((v3 & 0x20) == 0 ? f2 : 0.0f), ((v3 & 0x40) == 0 ? v : K.getDefaultStrokeLineCap()), ((v3 & 0x80) == 0 ? v1 : K.getDefaultStrokeLineJoin()), ((v3 & 0x100) == 0 ? f3 : 4.0f), 0.0f, 0.0f, 0.0f, 0x3800, null);
    }
}

