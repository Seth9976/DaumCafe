package net.daum.android.cafe.activity.comment;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.model.ArticleInfo;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.WriteCommentEntity;

public final class u implements DialogInterface.OnClickListener {
    public final int b;
    public final CommentsFragment c;
    public final ArticleInfo d;
    public final Comment e;

    public u(CommentsFragment commentsFragment0, ArticleInfo articleInfo0, Comment comment0, int v) {
        this.b = v;
        this.c = commentsFragment0;
        this.d = articleInfo0;
        this.e = comment0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        Comment comment0 = this.e;
        ArticleInfo articleInfo0 = this.d;
        if(this.b != 0) {
            A.checkNotNullParameter(dialogInterface0, "dialog");
            dialogInterface0.dismiss();
            CommentsViewModel commentsViewModel0 = this.c.n();
            WriteCommentEntity writeCommentEntity0 = WriteCommentEntity.createEmpty(articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid(), comment0.seq);
            A.checkNotNullExpressionValue(writeCommentEntity0, "createEmpty(...)");
            commentsViewModel0.submitDelete(writeCommentEntity0);
            return;
        }
        A.checkNotNullParameter(dialogInterface0, "dialog");
        dialogInterface0.dismiss();
        CafeBaseFragment.clickCode$default(this.c, Layer.comment_spam_btn, null, null, null, 14, null);
        this.c.n().submitSpam(articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid(), comment0.seq);
    }
}

