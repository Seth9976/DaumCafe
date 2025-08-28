package net.daum.android.cafe.activity.cafe.home;

import Q4.i;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import v9.r;
import v9.v;

public final class x implements i {
    public final int a;
    public final d b;

    public x(d d0, int v) {
        this.a = v;
        this.b = d0;
        super();
    }

    @Override  // Q4.i
    public final void onOffsetChanged(AppBarLayout appBarLayout0, int v) {
        if(this.a != 0) {
            GeneralCafeHomeDelegate generalCafeHomeDelegate0 = (GeneralCafeHomeDelegate)this.b;
            v v1 = generalCafeHomeDelegate0.g;
            CafeLayout cafeLayout0 = null;
            if(v1 == null) {
                A.throwUninitializedPropertyAccessException("customHeaderView");
                v1 = null;
            }
            float f = 1.0f - ((float)(-v)) * 1.5f / ((float)v1.getUnfoldHeight());
            v v2 = generalCafeHomeDelegate0.g;
            if(v2 == null) {
                A.throwUninitializedPropertyAccessException("customHeaderView");
                v2 = null;
            }
            v2.onChangedOffset(f);
            CafeLayout cafeLayout1 = generalCafeHomeDelegate0.e;
            if(cafeLayout1 == null) {
                A.throwUninitializedPropertyAccessException("cafeLayout");
            }
            else {
                cafeLayout0 = cafeLayout1;
            }
            net.daum.android.cafe.widget.cafelayout.navigationbar.i i0 = cafeLayout0.getNavigationBar();
            if(i0 != null) {
                List list0 = i0.getSubButtons();
                if(list0 != null) {
                    for(Object object0: list0) {
                        ((View)object0).setAlpha(f);
                    }
                }
            }
            if(f <= 0.3f) {
                generalCafeHomeDelegate0.c(false);
                return;
            }
            if(f >= 1.0f) {
                generalCafeHomeDelegate0.c(true);
            }
            return;
        }
        boolean z = true;
        FanCafeHomeDelegate fanCafeHomeDelegate0 = (FanCafeHomeDelegate)this.b;
        r r0 = fanCafeHomeDelegate0.g;
        CafeLayout cafeLayout2 = null;
        if(r0 == null) {
            A.throwUninitializedPropertyAccessException("customHeaderView");
            r0 = null;
        }
        float f1 = 1.0f - ((float)(-v)) * 1.5f / ((float)r0.getUnfoldHeight());
        r r1 = fanCafeHomeDelegate0.g;
        if(r1 == null) {
            A.throwUninitializedPropertyAccessException("customHeaderView");
            r1 = null;
        }
        r1.onChangedOffset(f1);
        CafeLayout cafeLayout3 = fanCafeHomeDelegate0.e;
        if(cafeLayout3 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
        }
        else {
            cafeLayout2 = cafeLayout3;
        }
        net.daum.android.cafe.widget.cafelayout.navigationbar.i i1 = cafeLayout2.getNavigationBar();
        if(i1 != null) {
            List list1 = i1.getSubButtons();
            if(list1 != null) {
                for(Object object1: list1) {
                    ((View)object1).setAlpha(f1);
                }
            }
        }
        if(f1 <= 0.0f) {
            z = false;
        }
        else if(f1 < 1.0f) {
            return;
        }
        fanCafeHomeDelegate0.c(z);
    }
}

