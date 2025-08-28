package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.v5.presentation.screen.otable.post.P0;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment$observeViewModel$3", f = "OtableCommentsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/PostOptions;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsFragment.observeViewModel.3 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableCommentsFragment.observeViewModel.3(OtableCommentsFragment otableCommentsFragment0, kotlin.coroutines.d d0) {
        OtableCommentsFragment.this = otableCommentsFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableCommentsFragment.observeViewModel.3(OtableCommentsFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((P0)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(P0 p00, kotlin.coroutines.d d0) {
        return ((OtableCommentsFragment.observeViewModel.3)this.create(p00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        P0 p00 = (P0)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(p00.isCommentInputClosed() && ViewKt.isVisible(OtableCommentsFragment.access$getBinding(OtableCommentsFragment.this).otableCommentError.tvMessage)) {
            OtableCommentsFragment.access$showCommentInputErrorLayout(OtableCommentsFragment.this);
        }
        return L.INSTANCE;
    }
}

