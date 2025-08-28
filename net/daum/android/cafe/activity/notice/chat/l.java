package net.daum.android.cafe.activity.notice.chat;

import G1.o;

public final class l implements o {
    public final NoticeChatSubTabFragment b;

    public l(NoticeChatSubTabFragment noticeChatSubTabFragment0) {
        super();
        this.b = noticeChatSubTabFragment0;
    }

    @Override  // G1.o
    public final void onRefresh() {
        this.b.onRefresh();
    }
}

