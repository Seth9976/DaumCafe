package net.daum.android.cafe.activity.notice.cafeaction;

import O1.n;
import net.daum.android.cafe.activity.notice.MyNoticeCafeActionSubTab;
import net.daum.android.cafe.activity.notice.j;

public final class d extends n {
    public final NoticeCafeActionFragment a;

    public d(NoticeCafeActionFragment noticeCafeActionFragment0) {
        this.a = noticeCafeActionFragment0;
        super();
    }

    @Override  // O1.n
    public void onPageScrollStateChanged(int v) {
        super.onPageScrollStateChanged(v);
        if(v == 0) {
            this.a.w.initValue();
        }
    }

    @Override  // O1.n
    public void onPageSelected(int v) {
        super.onPageSelected(v);
        MyNoticeCafeActionSubTab myNoticeCafeActionSubTab0 = j.get$default(MyNoticeCafeActionSubTab.Companion, v, null, 2, null);
        this.a.o().setSubTab(myNoticeCafeActionSubTab0);
    }
}

