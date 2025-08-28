package net.daum.android.cafe.activity.comment;

import U7.l;
import kotlin.L;

public final class t implements l {
    public final CommentsFragment b;
    public final Runnable c;

    public t(CommentsFragment commentsFragment0, Runnable runnable0) {
        super();
        this.b = commentsFragment0;
        this.c = runnable0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Long long0 = (Long)object0;
        this.b.getClass();
        this.c.run();
        this.b.o().show();
        this.b.n().setBottomTabBarVisible(false);
        return L.INSTANCE;
    }
}

