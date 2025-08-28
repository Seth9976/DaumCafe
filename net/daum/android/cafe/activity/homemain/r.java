package net.daum.android.cafe.activity.homemain;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class r implements i {
    public final HomeMainActivity b;

    public r(HomeMainActivity homeMainActivity0) {
        super();
        this.b = homeMainActivity0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((f)object0), d0);
    }

    public final Object emit(f f0, d d0) {
        Ib.f f1 = null;
        HomeMainActivity homeMainActivity0 = this.b;
        if(f0 instanceof b) {
            MainTab mainTab0 = ((b)f0).getTab();
            homeMainActivity0.startActivity(m.newIntentForUserSelectedTab$default(HomeMainActivity.Companion, this.b, mainTab0, null, null, 12, null));
            return L.INSTANCE;
        }
        if(A.areEqual(f0, c.INSTANCE)) {
            Ib.f f2 = homeMainActivity0.C;
            if(f2 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                f1 = f2;
            }
            f1.drawerLayout.openDrawer(0x800005);
            return L.INSTANCE;
        }
        if(A.areEqual(f0, a.INSTANCE)) {
            Ib.f f3 = homeMainActivity0.C;
            if(f3 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                f1 = f3;
            }
            f1.drawerLayout.closeDrawer(0x800005);
            return L.INSTANCE;
        }
        if(f0 instanceof net.daum.android.cafe.activity.homemain.d) {
            Ib.f f4 = homeMainActivity0.C;
            if(f4 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                f1 = f4;
            }
            int v = ((net.daum.android.cafe.activity.homemain.d)f0).getLockMode();
            f1.drawerLayout.setDrawerLockMode(v, 0x800005);
        }
        return L.INSTANCE;
    }
}

