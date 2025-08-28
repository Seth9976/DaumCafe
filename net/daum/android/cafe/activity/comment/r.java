package net.daum.android.cafe.activity.comment;

import Ib.Z;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.f1;
import kotlin.jvm.internal.A;

public final class r implements Runnable {
    public final CommentsFragment b;
    public final int c;

    public r(CommentsFragment commentsFragment0, int v) {
        super();
        this.b = commentsFragment0;
        this.c = v;
    }

    @Override
    public final void run() {
        CommentsFragment commentsFragment0 = this.b;
        Z z0 = commentsFragment0.s;
        Z z1 = null;
        if(z0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        f1 f10 = z0.recyclerView.getLayoutManager();
        A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int v = this.c;
        View view0 = ((LinearLayoutManager)f10).findViewByPosition(v);
        if(view0 != null) {
            Z z2 = commentsFragment0.s;
            if(z2 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                z2 = null;
            }
            if(z2.recyclerView.getHeight() < view0.getHeight()) {
                Z z3 = commentsFragment0.s;
                if(z3 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    z1 = z3;
                }
                ((LinearLayoutManager)f10).scrollToPositionWithOffset(v, z1.recyclerView.getHeight() - view0.getHeight());
            }
        }
    }
}

