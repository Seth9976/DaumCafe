package net.daum.android.cafe.activity.articleview.article;

import Dd.a;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.commentwrite.CommentInputData;

public final class e implements a, c {
    public final ArticleViewFragment b;

    public e(ArticleViewFragment articleViewFragment0) {
        this.b = articleViewFragment0;
        super();
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        Intent intent0 = ((ActivityResult)object0).getData();
        if(intent0 != null) {
            Comment comment0 = (Comment)y.requireSerializableExtraCompat(intent0, "COMMENT", Comment.class);
            this.b.o().highlightComment(comment0.seq);
        }
    }

    @Override  // Dd.a
    public void success(int v, CommentInputData commentInputData0, boolean z) {
        this.b.n().loadComments(v);
        this.b.m().hide();
    }
}

