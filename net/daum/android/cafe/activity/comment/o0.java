package net.daum.android.cafe.activity.comment;

import A7.g;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import sc.c;

public final class o0 implements g {
    public final int b;
    public final CommentsViewModel c;

    public o0(CommentsViewModel commentsViewModel0, int v) {
        this.b = v;
        this.c = commentsViewModel0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        CommentsViewModel commentsViewModel0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((Throwable)object0), "throwable");
            commentsViewModel0.getClass();
            commentsViewModel0.j(c.getBlockRequestFailureResId(((Throwable)object0)));
            return;
        }
        commentsViewModel0.j(Z0.Toast_unblock_failure);
    }
}

