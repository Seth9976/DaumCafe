package net.daum.android.cafe.activity.notice.chat;

import U7.a;
import kotlin.jvm.internal.A;

public final class k implements a {
    public final NoticeChatSubTabFragment b;

    public k(NoticeChatSubTabFragment noticeChatSubTabFragment0) {
        super();
        this.b = noticeChatSubTabFragment0;
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.b.requireParentFragment();
        A.checkNotNullExpressionValue(object0, "requireParentFragment(...)");
        return object0;
    }
}

