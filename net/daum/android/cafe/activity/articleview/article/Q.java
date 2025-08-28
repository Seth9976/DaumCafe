package net.daum.android.cafe.activity.articleview.article;

import W8.b;
import net.daum.android.cafe.model.article.ArticleData;
import net.daum.android.cafe.model.commentwrite.CommentInputData;

public final class q extends b {
    public final ArticleViewFragment a;
    public final ArticleData b;

    public q(ArticleViewFragment articleViewFragment0, ArticleData articleData0) {
        this.a = articleViewFragment0;
        this.b = articleData0;
        super();
    }

    @Override  // W8.b
    public void showCommentWriteView() {
        ArticleViewFragment articleViewFragment0 = this.a;
        if(ArticleViewFragment.access$checkAllowOrientation(articleViewFragment0)) {
            return;
        }
        articleViewFragment0.m().create(new CommentInputData(this.b.getCommentEntityMeta()));
        ArticleViewFragment.access$toggleWriteForm(articleViewFragment0, true);
    }
}

