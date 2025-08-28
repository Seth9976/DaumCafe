package net.daum.android.cafe.activity.homemain;

import Ib.f;
import U0.e;
import android.view.View;
import kotlin.jvm.internal.A;

public final class p implements e {
    public final HomeMainActivity a;

    public p(HomeMainActivity homeMainActivity0) {
        super();
        this.a = homeMainActivity0;
    }

    @Override  // U0.e
    public void onDrawerClosed(View view0) {
        A.checkNotNullParameter(view0, "drawerView");
        HomeMainActivity homeMainActivity0 = this.a;
        f f0 = homeMainActivity0.C;
        if(f0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f0 = null;
        }
        if(A.areEqual(view0, f0.drawerLeftPopular)) {
            homeMainActivity0.i().event(new d(1));
        }
    }

    @Override  // U0.e
    public void onDrawerOpened(View view0) {
        A.checkNotNullParameter(view0, "drawerView");
        HomeMainActivity homeMainActivity0 = this.a;
        f f0 = homeMainActivity0.C;
        f f1 = null;
        if(f0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f0 = null;
        }
        if(A.areEqual(view0, f0.drawerLeftPopular)) {
            homeMainActivity0.i().event(new d(0));
            return;
        }
        f f2 = homeMainActivity0.C;
        if(f2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            f1 = f2;
        }
        if(A.areEqual(view0, f1.drawerRightOcafe)) {
            homeMainActivity0.i().event(net.daum.android.cafe.activity.homemain.e.INSTANCE);
        }
    }

    @Override  // U0.e
    public void onDrawerSlide(View view0, float f) {
        A.checkNotNullParameter(view0, "drawerView");
        HomeMainActivity homeMainActivity0 = this.a;
        f f1 = homeMainActivity0.C;
        f f2 = null;
        if(f1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f1 = null;
        }
        if(A.areEqual(view0, f1.drawerLeftPopular)) {
            f f3 = homeMainActivity0.C;
            if(f3 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                f2 = f3;
            }
            float f4 = f * ((float)view0.getWidth());
            f2.flFullContent.setTranslationX(f4);
        }
    }

    @Override  // U0.e
    public void onDrawerStateChanged(int v) {
    }
}

