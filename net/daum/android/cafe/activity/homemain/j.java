package net.daum.android.cafe.activity.homemain;

import U7.l;
import Yb.g;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class j implements l {
    public final int b;
    public final HomeMainActivity c;
    public final MainTab d;

    public j(HomeMainActivity homeMainActivity0, MainTab mainTab0, int v) {
        this.b = v;
        this.c = homeMainActivity0;
        this.d = mainTab0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        MainTab mainTab0 = this.d;
        HomeMainActivity homeMainActivity0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((g)object0), "it");
            homeMainActivity0.l(mainTab0, null);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((g)object0), "it");
        homeMainActivity0.l(mainTab0, null);
        return L.INSTANCE;
    }
}

