package net.daum.android.cafe.activity.comment;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;

public final class r0 implements a {
    public final int b;
    public final CommentsViewModel c;

    public r0(CommentsViewModel commentsViewModel0, int v) {
        this.b = v;
        this.c = commentsViewModel0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        CommentsViewModel commentsViewModel0 = this.c;
        switch(this.b) {
            case 0: {
                commentsViewModel0.getClass();
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.scrollImmediateToBottom.1(commentsViewModel0, null), 1, null);
                return L.INSTANCE;
            }
            case 1: {
                commentsViewModel0.getClass();
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.scrollImmediateToBottom.1(commentsViewModel0, null), 1, null);
                return L.INSTANCE;
            }
            case 2: {
                commentsViewModel0.i(0, false);
                return L.INSTANCE;
            }
            default: {
                commentsViewModel0.i(0, false);
                return L.INSTANCE;
            }
        }
    }
}

