package net.daum.android.cafe.activity.comment;

import O7.d;
import U7.p;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Comment;

@d(c = "net.daum.android.cafe.activity.comment.CommentsViewModel$showImageComments$1", f = "CommentsViewModel.kt", i = {}, l = {0x40D}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CommentsViewModel.showImageComments.1 extends SuspendLambda implements p {
    final Article $article;
    final Comment $comment;
    final List $comments;
    int label;

    public CommentsViewModel.showImageComments.1(CommentsViewModel commentsViewModel0, List list0, Comment comment0, Article article0, kotlin.coroutines.d d0) {
        CommentsViewModel.this = commentsViewModel0;
        this.$comments = list0;
        this.$comment = comment0;
        this.$article = article0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CommentsViewModel.showImageComments.1(CommentsViewModel.this, this.$comments, this.$comment, this.$article, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CommentsViewModel.showImageComments.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                Y y0 = new Y(this.$comments, this.$comment, this.$article);
                this.label = 1;
                return CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), y0, this) == object1 ? object1 : L.INSTANCE;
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

