package net.daum.android.cafe.activity.comment;

import O7.d;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.model.Comments;

@d(c = "net.daum.android.cafe.activity.comment.CommentsViewModel$loadTarget$9", f = "CommentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/model/Comments;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CommentsViewModel.loadTarget.9 extends SuspendLambda implements p {
    final l $onSubmitList;
    Object L$0;
    int label;

    public CommentsViewModel.loadTarget.9(CommentsViewModel commentsViewModel0, l l0, kotlin.coroutines.d d0) {
        CommentsViewModel.this = commentsViewModel0;
        this.$onSubmitList = l0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CommentsViewModel.loadTarget.9(CommentsViewModel.this, this.$onSubmitList, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Comments)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Comments comments0, kotlin.coroutines.d d0) {
        return ((CommentsViewModel.loadTarget.9)this.create(comments0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Comments comments0 = (Comments)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        CommentsViewModel.access$onTargetLoaded(CommentsViewModel.this, comments0, this.$onSubmitList);
        return L.INSTANCE;
    }
}

