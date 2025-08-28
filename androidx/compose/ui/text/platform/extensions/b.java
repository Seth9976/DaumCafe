package androidx.compose.ui.text.platform.extensions;

import V0.H;
import android.text.Spannable;
import androidx.compose.ui.text.E;
import androidx.compose.ui.text.F;
import androidx.compose.ui.text.g;
import d0.l;
import g0.G;
import g0.e;
import java.util.List;

public abstract class b {
    public static final void setPlaceholders(Spannable spannable0, List list0, e e0) {
        int v10;
        int v8;
        int v6;
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            g g0 = (g)list0.get(v1);
            E e1 = (E)g0.component1();
            int v2 = g0.component2();
            int v3 = g0.component3();
            Object[] arr_object = spannable0.getSpans(v2, v3, H.class);
            for(int v4 = 0; v4 < arr_object.length; ++v4) {
                spannable0.removeSpan(((H)arr_object[v4]));
            }
            float f = g0.E.getValue-impl(e1.getWidth-XSAIIZE());
            long v5 = g0.E.getType-UIouoOA(e1.getWidth-XSAIIZE());
            G g1 = g0.H.Companion;
            if(g0.H.equals-impl0(v5, g1.getSp-UIouoOA())) {
                v6 = 0;
            }
            else {
                v6 = g0.H.equals-impl0(v5, g1.getEm-UIouoOA()) ? 1 : 2;
            }
            float f1 = g0.E.getValue-impl(e1.getHeight-XSAIIZE());
            long v7 = g0.E.getType-UIouoOA(e1.getHeight-XSAIIZE());
            if(g0.H.equals-impl0(v7, g1.getSp-UIouoOA())) {
                v8 = 0;
            }
            else {
                v8 = g0.H.equals-impl0(v7, g1.getEm-UIouoOA()) ? 1 : 2;
            }
            float f2 = e0.getFontScale();
            float f3 = e0.getDensity();
            int v9 = e1.getPlaceholderVerticalAlign-J6kI3mc();
            F f4 = androidx.compose.ui.text.G.Companion;
            if(androidx.compose.ui.text.G.equals-impl0(v9, f4.getAboveBaseline-J6kI3mc())) {
                v10 = 0;
            }
            else if(androidx.compose.ui.text.G.equals-impl0(v9, f4.getTop-J6kI3mc())) {
                v10 = 1;
            }
            else if(androidx.compose.ui.text.G.equals-impl0(v9, f4.getBottom-J6kI3mc())) {
                v10 = 2;
            }
            else if(androidx.compose.ui.text.G.equals-impl0(v9, f4.getCenter-J6kI3mc())) {
                v10 = 3;
            }
            else if(androidx.compose.ui.text.G.equals-impl0(v9, f4.getTextTop-J6kI3mc())) {
                v10 = 4;
            }
            else if(androidx.compose.ui.text.G.equals-impl0(v9, f4.getTextBottom-J6kI3mc())) {
                v10 = 5;
            }
            else {
                if(!androidx.compose.ui.text.G.equals-impl0(v9, f4.getTextCenter-J6kI3mc())) {
                    throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
                }
                v10 = 6;
            }
            c.setSpan(spannable0, new l(f, v6, f1, v8, f2 * f3, v10), v2, v3);
        }
    }
}

