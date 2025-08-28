package net.daum.android.cafe.activity.homemain;

import U7.l;
import Yb.g;
import androidx.core.os.f;
import kotlin.L;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.t;
import net.daum.android.cafe.activity.notice.MyNoticeTab;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class k implements l {
    public final int b;
    public final HomeMainActivity c;
    public final MainTab d;
    public final MyNoticeTab e;

    public k(HomeMainActivity homeMainActivity0, MainTab mainTab0, MyNoticeTab myNoticeTab0, int v) {
        this.b = v;
        this.c = homeMainActivity0;
        this.d = mainTab0;
        this.e = myNoticeTab0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        MainTab mainTab0 = this.d;
        HomeMainActivity homeMainActivity0 = this.c;
        MyNoticeTab myNoticeTab0 = this.e;
        if(this.b != 0) {
            A.checkNotNullParameter(((g)object0), "it");
            homeMainActivity0.l(mainTab0, f.bundleOf(new Pair[]{t.to("NOTICE_TAB", myNoticeTab0)}));
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((g)object0), "it");
        homeMainActivity0.l(mainTab0, f.bundleOf(new Pair[]{t.to("NOTICE_TAB", myNoticeTab0)}));
        return L.INSTANCE;
    }
}

