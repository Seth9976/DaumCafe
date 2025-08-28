package net.daum.android.cafe.activity.comment;

import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.article.CommentEntityMeta;
import net.daum.android.cafe.model.article.CommentEntityMetaType;
import net.daum.android.cafe.model.commentwrite.CommentInputData;

public final class k implements Runnable {
    public final int b;
    public final CommentsFragment c;
    public final Comments d;
    public final Comment e;

    public k(CommentsFragment commentsFragment0, Comments comments0, Comment comment0, int v) {
        this.b = v;
        this.c = commentsFragment0;
        this.d = comments0;
        this.e = comment0;
        super();
    }

    @Override
    public final void run() {
        Comment comment0 = this.e;
        Comments comments0 = this.d;
        CommentsFragment commentsFragment0 = this.c;
        if(this.b != 0) {
            commentsFragment0.o().reply(new CommentInputData(CommentEntityMeta.fromComments(comments0, CommentEntityMetaType.REPLY), comment0));
            return;
        }
        commentsFragment0.o().edit(new CommentInputData(CommentEntityMeta.fromComments(comments0, CommentEntityMetaType.EDIT), comment0));
    }
}

