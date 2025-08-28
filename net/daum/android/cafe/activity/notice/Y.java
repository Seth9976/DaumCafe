package net.daum.android.cafe.activity.notice;

import O1.n;

public final class y extends n {
    public final MyNoticeFragment a;

    public y(MyNoticeFragment myNoticeFragment0) {
        this.a = myNoticeFragment0;
        super();
    }

    @Override  // O1.n
    public void onPageScrollStateChanged(int v) {
        super.onPageScrollStateChanged(v);
        if(v == 0) {
            h0 h00 = this.a.p();
            if(h00 != null) {
                h00.onSelect();
            }
        }
    }

    @Override  // O1.n
    public void onPageSelected(int v) {
        MyNoticeFragment myNoticeFragment0 = this.a;
        if(myNoticeFragment0.p() != null) {
            myNoticeFragment0.m();
        }
    }
}

