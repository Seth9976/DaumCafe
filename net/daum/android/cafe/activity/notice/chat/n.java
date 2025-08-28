package net.daum.android.cafe.activity.notice.chat;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.notice.K;
import net.daum.android.cafe.model.chat.ChatInfo;

public final class n implements K {
    public final NoticeChatSubTabFragment b;

    public n(NoticeChatSubTabFragment noticeChatSubTabFragment0) {
        super();
        this.b = noticeChatSubTabFragment0;
    }

    @Override  // net.daum.android.cafe.activity.notice.K
    public void onClick(Object object0) {
        this.onClick(((ChatInfo)object0));
    }

    public void onClick(ChatInfo chatInfo0) {
        A.checkNotNullParameter(chatInfo0, "item");
        this.b.onClickItem(chatInfo0);
    }

    @Override  // net.daum.android.cafe.activity.notice.K
    public void onEditClick(Object object0) {
        this.onEditClick(((ChatInfo)object0));
    }

    public void onEditClick(ChatInfo chatInfo0) {
        A.checkNotNullParameter(chatInfo0, "item");
        this.b.onEditClickItem(chatInfo0);
    }
}

