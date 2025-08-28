package net.daum.android.cafe.activity.comment;

import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.Pair;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;

public final class q0 implements l {
    public final int b;
    public final CommentsViewModel c;
    public final int d;

    public q0(CommentsViewModel commentsViewModel0, int v, int v1) {
        this.b = v1;
        this.c = commentsViewModel0;
        this.d = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        int v = this.d;
        CommentsViewModel commentsViewModel0 = this.c;
        ((Integer)object0).getClass();
        switch(this.b) {
            case 0: {
                commentsViewModel0.getClass();
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.showCommentInViewport.1(commentsViewModel0, v, null), 1, null);
                return L.INSTANCE;
            }
            case 1: {
                int v2 = commentsViewModel0.b(v, false);
                if(v2 == -1) {
                    v2 = ((List)((Pair)((i)commentsViewModel0.Q).getValue()).getFirst()).size() - 1;
                }
                commentsViewModel0.i(v2, true);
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

