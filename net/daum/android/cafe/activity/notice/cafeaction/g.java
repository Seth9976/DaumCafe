package net.daum.android.cafe.activity.notice.cafeaction;

import U7.a;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;

public final class g implements a {
    public final int b;
    public final NoticeCafeActionSubTabFragment c;

    public g(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0, int v) {
        this.b = v;
        this.c = noticeCafeActionSubTabFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0 = this.c;
        if(this.b != 0) {
            Object object0 = noticeCafeActionSubTabFragment0.requireParentFragment();
            A.checkNotNullExpressionValue(object0, "requireParentFragment(...)");
            return object0;
        }
        if(noticeCafeActionSubTabFragment0.requireActivity() instanceof HomeMainActivity) {
            noticeCafeActionSubTabFragment0.m().observeNoticeEvent();
        }
        return L.INSTANCE;
    }
}

