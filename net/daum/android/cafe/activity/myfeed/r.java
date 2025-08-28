package net.daum.android.cafe.activity.myfeed;

import O1.n;

public final class r extends n {
    public final MyFeedFragment a;

    public r(MyFeedFragment myFeedFragment0) {
        this.a = myFeedFragment0;
        super();
    }

    @Override  // O1.n
    public void onPageSelected(int v) {
        MyFeedFragment.access$getViewModel(this.a).setCurrentPageIndex(v);
    }
}

