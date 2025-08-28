package net.daum.android.cafe.activity.comment;

import O7.d;
import U7.a;
import U7.p;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "net.daum.android.cafe.activity.comment.CommentsViewModel$setCommentItems$1", f = "CommentsViewModel.kt", i = {}, l = {636}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CommentsViewModel.setCommentItems.1 extends SuspendLambda implements p {
    final List $comments;
    final a $onSubmitList;
    int label;

    public CommentsViewModel.setCommentItems.1(CommentsViewModel commentsViewModel0, List list0, a a0, kotlin.coroutines.d d0) {
        CommentsViewModel.this = commentsViewModel0;
        this.$comments = list0;
        this.$onSubmitList = a0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CommentsViewModel.setCommentItems.1(CommentsViewModel.this, this.$comments, this.$onSubmitList, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CommentsViewModel.setCommentItems.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                Pair pair0 = new Pair(this.$comments, this.$onSubmitList);
                this.label = 1;
                if(CommentsViewModel.this.emit(CommentsViewModel.access$getCommentsWithOnSubmit$p(CommentsViewModel.this), pair0, this) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        CommentsViewModel.access$checkAndUpdateLastReadComment(CommentsViewModel.this, this.$comments);
        return L.INSTANCE;
    }
}

