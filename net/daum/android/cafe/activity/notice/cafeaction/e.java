package net.daum.android.cafe.activity.notice.cafeaction;

import net.daum.android.cafe.activity.notice.j0;

public final class e implements j0 {
    public final NoticeCafeActionFragment a;

    public e(NoticeCafeActionFragment noticeCafeActionFragment0) {
        super();
        this.a = noticeCafeActionFragment0;
    }

    @Override  // net.daum.android.cafe.activity.notice.j0
    public boolean swipeToLeft(float f, float f1) {
        this.a.m(false);
        return false;
    }

    @Override  // net.daum.android.cafe.activity.notice.j0
    public boolean swipeToRight(float f, float f1) {
        NoticeCafeActionFragment noticeCafeActionFragment0 = this.a;
        if(noticeCafeActionFragment0.getBinding().viewPager.getCurrentItem() == noticeCafeActionFragment0.s) {
            noticeCafeActionFragment0.m(true);
            NoticeCafeActionFragment.access$getActivityViewModel(noticeCafeActionFragment0).sendMotionEvent(f, f1);
            return true;
        }
        return false;
    }
}

