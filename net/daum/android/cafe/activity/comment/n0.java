package net.daum.android.cafe.activity.comment;

import A7.g;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.block.AddBlockResult;

public final class n0 implements g {
    public final int b;
    public final CommentsViewModel c;
    public final Comment d;

    public n0(CommentsViewModel commentsViewModel0, Comment comment0, int v) {
        this.b = v;
        this.c = commentsViewModel0;
        this.d = comment0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        CommentsViewModel commentsViewModel0 = this.c;
        Comment comment0 = this.d;
        if(this.b != 0) {
            AddBlockResult addBlockResult0 = (AddBlockResult)object0;
            int v = comment0.seq;
            commentsViewModel0.V = true;
            if(!commentsViewModel0.c()) {
                commentsViewModel0.e(v, false, new m0(commentsViewModel0, 1));
                return;
            }
            commentsViewModel0.d(new p0(commentsViewModel0, v, 0));
            return;
        }
        RequestResult requestResult0 = (RequestResult)object0;
        int v1 = comment0.seq;
        commentsViewModel0.V = true;
        if(!commentsViewModel0.c()) {
            commentsViewModel0.e(v1, false, new m0(commentsViewModel0, 1));
            return;
        }
        commentsViewModel0.d(new p0(commentsViewModel0, v1, 0));
    }
}

