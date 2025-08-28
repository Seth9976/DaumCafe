package net.daum.android.cafe.activity.comment;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;

public final class p0 implements a {
    public final int b;
    public final CommentsViewModel c;
    public final int d;

    public p0(CommentsViewModel commentsViewModel0, int v, int v1) {
        this.b = v1;
        this.c = commentsViewModel0;
        this.d = v;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        int v = this.d;
        CommentsViewModel commentsViewModel0 = this.c;
        switch(this.b) {
            case 0: {
                commentsViewModel0.getClass();
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.showCommentInViewport.1(commentsViewModel0, v, null), 1, null);
                return L.INSTANCE;
            }
            case 1: {
                commentsViewModel0.getClass();
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.showCommentInViewport.1(commentsViewModel0, v, null), 1, null);
                return L.INSTANCE;
            }
            default: {
                int v1 = commentsViewModel0.b(v, false);
                if(v1 != -1) {
                    commentsViewModel0.i(v1, true);
                }
                return L.INSTANCE;
            }
        }
    }
}

