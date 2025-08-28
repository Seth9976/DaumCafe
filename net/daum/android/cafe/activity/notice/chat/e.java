package net.daum.android.cafe.activity.notice.chat;

import O1.n;
import net.daum.android.cafe.activity.notice.MyNoticeChatSubTab;
import net.daum.android.cafe.activity.notice.k;

public final class e extends n {
    public final NoticeChatFragment a;

    public e(NoticeChatFragment noticeChatFragment0) {
        this.a = noticeChatFragment0;
        super();
    }

    @Override  // O1.n
    public void onPageScrollStateChanged(int v) {
        super.onPageScrollStateChanged(v);
        if(v == 0) {
            this.a.u.initValue();
        }
    }

    @Override  // O1.n
    public void onPageSelected(int v) {
        super.onPageSelected(v);
        MyNoticeChatSubTab myNoticeChatSubTab0 = k.get$default(MyNoticeChatSubTab.Companion, v, null, 2, null);
        this.a.p().setSubTab(myNoticeChatSubTab0);
    }
}

