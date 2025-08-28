package net.daum.android.cafe.activity.comment;

import O7.d;
import U7.p;
import android.content.Context;
import android.content.Intent;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.comment.menu.CommentMenuOpenType;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleInfo;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.SpamReportInfo;

@d(c = "net.daum.android.cafe.activity.comment.CommentsFragment$observeViewModel$8", f = "CommentsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/comment/CommentsViewEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CommentsFragment.observeViewModel.8 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public CommentsFragment.observeViewModel.8(CommentsFragment commentsFragment0, kotlin.coroutines.d d0) {
        CommentsFragment.this = commentsFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CommentsFragment.observeViewModel.8(CommentsFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((k0)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(k0 k00, kotlin.coroutines.d d0) {
        return ((CommentsFragment.observeViewModel.8)this.create(k00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        k0 k00 = (k0)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(A.areEqual(k00, net.daum.android.cafe.activity.comment.L.INSTANCE)) {
            CommentsFragment.access$hideCommentWriter(CommentsFragment.this);
            return L.INSTANCE;
        }
        if(k00 instanceof j0) {
            Article article0 = ((j0)k00).getArticle();
            Board board0 = ((j0)k00).getBoard();
            Member member0 = ((j0)k00).getMember();
            boolean z = ((j0)k00).isPopularArticle();
            CommentsFragment.access$getCommentsAdapter$p(CommentsFragment.this).setArticleInfo(article0, board0, member0, z);
            return L.INSTANCE;
        }
        if(k00 instanceof M) {
            CommentsFragment.access$scrollImmediateToItemBottom(CommentsFragment.this);
            return L.INSTANCE;
        }
        if(k00 instanceof N) {
            Board board1 = ((N)k00).getBoard();
            CommentsFragment.access$setTiaraSection(CommentsFragment.this, board1);
            return L.INSTANCE;
        }
        if(k00 instanceof O) {
            int v = ((O)k00).getCount();
            CommentsFragment.access$setTitleWithCommentCount(CommentsFragment.this, v);
            return L.INSTANCE;
        }
        if(k00 instanceof P) {
            Board board2 = ((P)k00).getBoard();
            CommentsFragment.access$setViewTypeMemo(CommentsFragment.this, board2);
            return L.INSTANCE;
        }
        if(k00 instanceof Q) {
            ArticleInfo articleInfo0 = ((Q)k00).getArticleInfo();
            boolean z1 = ((Q)k00).isModified();
            CommentsFragment.access$showArticle(CommentsFragment.this, articleInfo0, z1);
            return L.INSTANCE;
        }
        if(k00 instanceof S) {
            int v1 = ((S)k00).getCommentId();
            boolean z2 = ((S)k00).getImmediate();
            CommentsFragment.access$showCommentInViewport(CommentsFragment.this, v1, z2);
            return L.INSTANCE;
        }
        if(k00 instanceof T) {
            int v2 = ((T)k00).getIndex();
            boolean z3 = ((T)k00).getHighlight();
            CommentsFragment.access$showCommentToTop(CommentsFragment.this, v2, z3);
            return L.INSTANCE;
        }
        if(k00 instanceof a0) {
            Comment comment0 = ((a0)k00).getComment();
            ArticleInfo articleInfo1 = ((a0)k00).getArticleInfo();
            CommentsFragment.access$showProfile(CommentsFragment.this, comment0, articleInfo1);
            return L.INSTANCE;
        }
        if(k00 instanceof b0) {
            Comments comments0 = ((b0)k00).getComments();
            Comment comment1 = ((b0)k00).getComment();
            CommentsFragment.access$showReplyForm(CommentsFragment.this, comments0, comment1);
            return L.INSTANCE;
        }
        if(k00 instanceof c0) {
            Comment comment2 = ((c0)k00).getComment();
            ArticleInfo articleInfo2 = ((c0)k00).getArticleInfo();
            CommentsFragment.access$showSpamDialog(CommentsFragment.this, comment2, articleInfo2);
            return L.INSTANCE;
        }
        if(k00 instanceof d0) {
            Comment comment3 = ((d0)k00).getComment();
            SpamReportInfo spamReportInfo0 = ((d0)k00).getSpamReportInfo();
            CommentsFragment.access$showSpamReport(CommentsFragment.this, comment3, spamReportInfo0);
            return L.INSTANCE;
        }
        if(k00 instanceof e0) {
            Comment comment4 = ((e0)k00).getComment();
            SpamReportInfo spamReportInfo1 = ((e0)k00).getSpamReportInfo();
            CommentsFragment.access$showTipOff(CommentsFragment.this, comment4, spamReportInfo1);
            return L.INSTANCE;
        }
        if(k00 instanceof f0) {
            Comment comment5 = ((f0)k00).getComment();
            CommentsFragment.access$showUnblockDialog(CommentsFragment.this, comment5);
            return L.INSTANCE;
        }
        if(k00 instanceof g0) {
            Comment comment6 = ((g0)k00).getComment();
            CommentsFragment.access$showVideo(CommentsFragment.this, comment6);
            return L.INSTANCE;
        }
        if(k00 instanceof h0) {
            Comments comments1 = ((h0)k00).getComments();
            CommentsFragment.access$showWriteForm(CommentsFragment.this, comments1);
            return L.INSTANCE;
        }
        if(k00 instanceof i0) {
            String s = ((i0)k00).getGepCode();
            CommentsFragment.access$startJoinActivity(CommentsFragment.this, s);
            return L.INSTANCE;
        }
        if(k00 instanceof V) {
            Comments comments2 = ((V)k00).getComments();
            Comment comment7 = ((V)k00).getComment();
            CommentsFragment.access$showEditForm(CommentsFragment.this, comments2, comment7);
            return L.INSTANCE;
        }
        if(k00 instanceof W) {
            ExceptionCode exceptionCode0 = ((W)k00).getExceptionCode();
            CommentsFragment.access$showError(CommentsFragment.this, exceptionCode0);
            return L.INSTANCE;
        }
        if(k00 instanceof X) {
            int v3 = ((X)k00).getErrorRes();
            CommentsFragment.access$showErrorDialog(CommentsFragment.this, v3);
            return L.INSTANCE;
        }
        if(k00 instanceof U) {
            Comment comment8 = ((U)k00).getComment();
            ArticleInfo articleInfo3 = ((U)k00).getArticleInfo();
            CommentsFragment.access$showDeleteDialog(CommentsFragment.this, comment8, articleInfo3);
            return L.INSTANCE;
        }
        if(k00 instanceof Y) {
            List list0 = ((Y)k00).getComments();
            Comment comment9 = ((Y)k00).getComment();
            Article article1 = ((Y)k00).getArticle();
            CommentsFragment.access$showImageComments(CommentsFragment.this, list0, comment9, article1);
            return L.INSTANCE;
        }
        if(k00 instanceof Z) {
            Comment comment10 = ((Z)k00).getComment();
            Article article2 = ((Z)k00).getArticle();
            Board board3 = ((Z)k00).getBoard();
            Member member1 = ((Z)k00).getMember();
            CommentMenuOpenType commentMenuOpenType0 = ((Z)k00).getOpenType();
            CommentsFragment.access$showMenu(CommentsFragment.this, comment10, article2, board3, member1, commentMenuOpenType0);
            return L.INSTANCE;
        }
        if(!(k00 instanceof K)) {
            throw new NoWhenBranchMatchedException();
        }
        Context context0 = CommentsFragment.this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        String s1 = ((K)k00).getArticleInfo().getGrpcode();
        String s2 = ((K)k00).getArticleInfo().getFldid();
        String s3 = ((K)k00).getArticleInfo().getDataid();
        Intent intent0 = LockScreenActivity.Companion.getRestMemberUnlockAndMoveCafeCommentsIntent(context0, s1, s2, s3, 0x64000000);
        CommentsFragment.this.startActivity(intent0);
        CommentsFragment.access$finish(CommentsFragment.this);
        return L.INSTANCE;
    }
}

