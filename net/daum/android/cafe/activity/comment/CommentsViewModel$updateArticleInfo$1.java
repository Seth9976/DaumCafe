package net.daum.android.cafe.activity.comment;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Member;

@d(c = "net.daum.android.cafe.activity.comment.CommentsViewModel$updateArticleInfo$1", f = "CommentsViewModel.kt", i = {}, l = {625}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CommentsViewModel.updateArticleInfo.1 extends SuspendLambda implements p {
    final Article $article;
    final Board $board;
    final Member $member;
    int label;

    public CommentsViewModel.updateArticleInfo.1(CommentsViewModel commentsViewModel0, Article article0, Board board0, Member member0, kotlin.coroutines.d d0) {
        CommentsViewModel.this = commentsViewModel0;
        this.$article = article0;
        this.$board = board0;
        this.$member = member0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CommentsViewModel.updateArticleInfo.1(CommentsViewModel.this, this.$article, this.$board, this.$member, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CommentsViewModel.updateArticleInfo.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                boolean z = A.areEqual("POPULAR", this.$article.getMode());
                j0 j00 = new j0(this.$article, this.$board, this.$member, z);
                this.label = 1;
                return CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), j00, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

