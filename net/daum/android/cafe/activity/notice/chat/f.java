package net.daum.android.cafe.activity.notice.chat;

import net.daum.android.cafe.activity.notice.j0;

public final class f implements j0 {
    public final NoticeChatFragment a;

    public f(NoticeChatFragment noticeChatFragment0) {
        super();
        this.a = noticeChatFragment0;
    }

    @Override  // net.daum.android.cafe.activity.notice.j0
    public boolean swipeToLeft(float f, float f1) {
        NoticeChatFragment noticeChatFragment0 = this.a;
        if(noticeChatFragment0.n().viewPager.getCurrentItem() == noticeChatFragment0.s) {
            noticeChatFragment0.m(true);
            NoticeChatFragment.access$getActivityViewModel(noticeChatFragment0).sendMotionEvent(f, f1);
            return true;
        }
        return false;
    }

    @Override  // net.daum.android.cafe.activity.notice.j0
    public boolean swipeToRight(float f, float f1) {
        this.a.m(false);
        return false;
    }
}

