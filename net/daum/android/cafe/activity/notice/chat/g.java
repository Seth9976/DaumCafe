package net.daum.android.cafe.activity.notice.chat;

import net.daum.android.cafe.activity.notice.MyNoticeChatSubTab;

public final class g implements Runnable {
    public final NoticeChatFragment b;
    public final MyNoticeChatSubTab c;

    public g(NoticeChatFragment noticeChatFragment0, MyNoticeChatSubTab myNoticeChatSubTab0) {
        super();
        this.b = noticeChatFragment0;
        this.c = myNoticeChatSubTab0;
    }

    @Override
    public final void run() {
        NoticeChatFragment.switchTab.1.invokeSuspend$lambda$0(this.b, this.c);
    }
}

