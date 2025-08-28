package net.daum.android.cafe.activity.comment;

import O7.d;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.flow.i;

@d(c = "net.daum.android.cafe.activity.comment.CommentsViewModel$loadNextMemo$2", f = "CommentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001A\u00020\u0001*\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "Lnet/daum/android/cafe/model/Comments;", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CommentsViewModel.loadNextMemo.2 extends SuspendLambda implements q {
    int label;

    public CommentsViewModel.loadNextMemo.2(CommentsViewModel commentsViewModel0, kotlin.coroutines.d d0) {
        CommentsViewModel.this = commentsViewModel0;
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((i)object0), ((Throwable)object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(i i0, Throwable throwable0, kotlin.coroutines.d d0) {
        return new CommentsViewModel.loadNextMemo.2(CommentsViewModel.this, d0).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        CommentsViewModel.access$onLoadEnd(CommentsViewModel.this, LoadType.Next);
        return L.INSTANCE;
    }
}

