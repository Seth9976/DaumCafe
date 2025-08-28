package net.daum.android.cafe.v5.presentation.screen.composable.common;

import Ib.O2;
import U7.l;
import Z7.q;
import android.content.Context;
import android.view.View;
import androidx.compose.runtime.A0;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import g0.e;
import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import net.daum.android.cafe.widget.cafelayout.navigationbar.CafeSimpleTopNavigationBar;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

public final class c implements l {
    public final int b;
    public final Object c;
    public final Object d;

    public c(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                ((Integer)object0).intValue();
                int v = ((A0)this.d).getIntValue();
                return (int)(((e)this.c).roundToPx-0680j_4(d.a) + v);
            }
            case 1: {
                A.checkNotNullParameter(((Context)object0), "context");
                Object object3 = new CafeSimpleTopNavigationBar(((Context)object0), null, 0, 6, null);
                ((CafeSimpleTopNavigationBar)object3).setTemplate(((NavigationBarTemplate)this.c));
                ((CafeSimpleTopNavigationBar)object3).setMenuClickListener(((net.daum.android.cafe.widget.cafelayout.navigationbar.e)this.d));
                return object3;
            }
            case 2: {
                A.checkNotNullParameter(((View)object0), "it");
                String s = (String)this.c;
                String s1 = T.isBlank(s) ? "" : ", ";
                A.checkNotNullExpressionValue(((O2)this.d).numberPicker, "numberPicker");
                String[] arr_s = ((O2)this.d).numberPicker.getDisplayedValues();
                A.checkNotNullExpressionValue(arr_s, "getDisplayedValues(...)");
                int v1 = s0.indexOf(new q(((O2)this.d).numberPicker.getMinValue(), ((O2)this.d).numberPicker.getMaxValue()), ((O2)this.d).numberPicker.getValue());
                return v1 < 0 || v1 >= arr_s.length ? s + s1 + v1 : s + s1 + arr_s[v1];
            }
            default: {
                A.checkNotNullParameter(((M0)object0), "$this$layout");
                for(Object object1: ((ArrayList)this.c)) {
                    M0.placeRelative$default(((M0)object0), ((N0)object1), 0, 0, 0.0f, 4, null);
                }
                for(Object object2: ((ArrayList)this.d)) {
                    M0.placeRelative$default(((M0)object0), ((N0)object2), 0, 0, 0.0f, 4, null);
                }
                return L.INSTANCE;
            }
        }
    }
}

