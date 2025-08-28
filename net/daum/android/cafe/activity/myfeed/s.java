package net.daum.android.cafe.activity.myfeed;

import net.daum.android.cafe.util.setting.MyFeedTab;
import u5.f;
import u5.j;

public final class s implements f {
    public final MyFeedFragment a;

    public s(MyFeedFragment myFeedFragment0) {
        super();
        this.a = myFeedFragment0;
    }

    @Override  // u5.f
    public void onTabReselected(j j0) {
    }

    @Override  // u5.f
    public void onTabSelected(j j0) {
        if(j0 != null && j0.getPosition() == MyFeedTab.SUBSCRIBE.ordinal()) {
            MyFeedFragment.access$getViewModel(this.a).onSubscribeTabSelected();
        }
    }

    @Override  // u5.f
    public void onTabUnselected(j j0) {
    }
}

