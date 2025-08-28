package net.daum.android.cafe.activity.notice.chat;

import dagger.internal.e;
import h7.b;

public final class r implements b {
    public final e b;

    public r(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new r(e0);
    }

    public static void injectChatEventBus(NoticeChatSubTabFragment noticeChatSubTabFragment0, I9.e e0) {
        noticeChatSubTabFragment0.chatEventBus = e0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((NoticeChatSubTabFragment)object0));
    }

    public void injectMembers(NoticeChatSubTabFragment noticeChatSubTabFragment0) {
        r.injectChatEventBus(noticeChatSubTabFragment0, ((I9.e)this.b.get()));
    }
}

