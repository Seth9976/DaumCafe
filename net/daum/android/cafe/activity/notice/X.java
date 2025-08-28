package net.daum.android.cafe.activity.notice;

import androidx.activity.G;

public final class x extends G {
    public final MyNoticeFragment a;

    public x(MyNoticeFragment myNoticeFragment0) {
        this.a = myNoticeFragment0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        MyNoticeFragment myNoticeFragment0 = this.a;
        if(MyNoticeFragment.access$isEditMode(myNoticeFragment0)) {
            myNoticeFragment0.m();
            return;
        }
        myNoticeFragment0.k();
    }
}

