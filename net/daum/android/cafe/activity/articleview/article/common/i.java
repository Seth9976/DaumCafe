package net.daum.android.cafe.activity.articleview.article.common;

import T8.c;
import U8.m;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.profile.ProfileActivity;
import net.daum.android.cafe.activity.profile.d;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.u;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.SpamReportInfo;
import net.daum.android.cafe.model.WriteCommentEntity;
import net.daum.android.cafe.model.article.ArticleMeta;

public final class i implements m {
    public final CafeArticleViewFragment a;

    public i(CafeArticleViewFragment cafeArticleViewFragment0) {
        super();
        this.a = cafeArticleViewFragment0;
    }

    @Override  // U8.m
    public void clickCommentEditForm(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        this.a.editCommentWriteForm(comment0);
    }

    @Override  // U8.m
    public void clickCommentReplyForm(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        this.a.replyCommentWriteForm(comment0);
    }

    @Override  // U8.m
    public Article getArticle() {
        return this.a.o().getArticle();
    }

    @Override  // U8.m
    public SpamReportInfo getSpamInfo() {
        Article article0 = this.getArticle();
        return SpamReportInfo.Companion.fromArticle(article0);
    }

    @Override  // U8.m
    public void goUserProfile(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        CafeArticleViewFragment cafeArticleViewFragment0 = this.a;
        Article article0 = cafeArticleViewFragment0.o().getArticle();
        if(article0 == null) {
            return;
        }
        if(comment0.userid != null && comment0.userid.length() != 0) {
            Context context0 = cafeArticleViewFragment0.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            d d0 = ProfileActivity.Companion.intent(context0).grpcode(article0.getGrpcode());
            String s = comment0.userid;
            A.checkNotNull(s);
            d0.userid(s).startForResult(RequestCode.PROFILE_ACTIVITY.getCode());
        }
    }

    @Override  // U8.m
    public void onClickBlockMember(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        this.a.o().blockMemberFromComment(comment0);
        u.click(this.a.n(), Page.comment_view, Layer.block_btn);
    }

    @Override  // U8.m
    public void onClickDelete(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        ArticleMeta articleMeta0 = this.a.o().getArticlePageInfo().getCurrentArticleMeta();
        c c0 = this.a.o();
        WriteCommentEntity writeCommentEntity0 = WriteCommentEntity.createEmpty(articleMeta0.getGrpcode(), articleMeta0.getFldid(), articleMeta0.getDataid(), comment0.seq);
        A.checkNotNullExpressionValue(writeCommentEntity0, "createEmpty(...)");
        c0.deleteComment(writeCommentEntity0);
    }

    @Override  // U8.m
    public void onClickSpam(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        u.click(this.a.n(), Page.comment_view, Layer.comment_spam_btn);
        ArticleMeta articleMeta0 = this.a.o().getArticlePageInfo().getCurrentArticleMeta();
        c c0 = this.a.o();
        WriteCommentEntity writeCommentEntity0 = WriteCommentEntity.createEmpty(articleMeta0.getGrpcode(), articleMeta0.getFldid(), articleMeta0.getDataid(), comment0.seq);
        A.checkNotNullExpressionValue(writeCommentEntity0, "createEmpty(...)");
        c0.spamComment(writeCommentEntity0);
    }
}

