package net.daum.android.cafe.activity.notice.chat;

import kotlin.jvm.internal.A;

public final class o implements c {
    public final NoticeChatSubTabFragment a;

    public o(NoticeChatSubTabFragment noticeChatSubTabFragment0) {
        super();
        this.a = noticeChatSubTabFragment0;
    }

    @Override  // net.daum.android.cafe.activity.notice.chat.c
    public void onLoadMore() {
        NoticeChatSubTabFragment noticeChatSubTabFragment0 = this.a;
        if(A.areEqual(noticeChatSubTabFragment0.z, Boolean.TRUE)) {
            noticeChatSubTabFragment0.loadData(false);
        }
    }
}

