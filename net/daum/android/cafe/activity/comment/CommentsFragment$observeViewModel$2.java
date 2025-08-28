package net.daum.android.cafe.activity.comment;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.comment.CommentsFragment$observeViewModel$2", f = "CommentsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CommentsFragment.observeViewModel.2 extends SuspendLambda implements p {
    int label;

    public CommentsFragment.observeViewModel.2(CommentsFragment commentsFragment0, kotlin.coroutines.d d0) {
        CommentsFragment.this = commentsFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CommentsFragment.observeViewModel.2(CommentsFragment.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((LastReadCommentId)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(LastReadCommentId lastReadCommentId0, kotlin.coroutines.d d0) {
        return ((CommentsFragment.observeViewModel.2)this.create(lastReadCommentId0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        CommentsFragment.access$checkShowOrHideGoToLastCommentBtn(CommentsFragment.this);
        return L.INSTANCE;
    }
}

