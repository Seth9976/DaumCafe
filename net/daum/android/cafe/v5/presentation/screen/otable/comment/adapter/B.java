package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.Q;

public final class b implements a {
    public final int b;
    public final e c;
    public final OtablePostComment d;

    public b(e e0, OtablePostComment otablePostComment0, int v) {
        this.b = v;
        this.c = e0;
        this.d = otablePostComment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                ((Q)this.c.e).onClickProfile(this.d);
                return L.INSTANCE;
            }
            case 1: {
                ((Q)this.c.e).onClickRecommend(this.d);
                return L.INSTANCE;
            }
            default: {
                ((Q)this.c.e).onClickReply(this.d);
                return L.INSTANCE;
            }
        }
    }
}

