package net.daum.android.cafe.activity.comment;

import java.util.function.Consumer;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.commentwrite.CommentInputData;

public final class i implements Consumer {
    public final CommentsFragment b;

    public i(CommentsFragment commentsFragment0) {
        super();
        this.b = commentsFragment0;
    }

    @Override
    public final void accept(Object object0) {
        A.checkNotNullParameter(((CommentInputData)object0), "targetCommentInputData");
        CommentsFragment commentsFragment0 = this.b;
        int v = ((CommentInputData)object0).getSeq();
        int v1 = commentsFragment0.u.commentIdToPosition(v);
        if(v1 > -1) {
            commentsFragment0.q(v1, false, true);
        }
    }
}

