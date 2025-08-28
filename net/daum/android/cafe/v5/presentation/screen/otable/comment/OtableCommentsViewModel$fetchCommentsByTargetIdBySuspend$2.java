package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.CommentNotFound;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel$fetchCommentsByTargetIdBySuspend$2", f = "OtableCommentsViewModel.kt", i = {0}, l = {370}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.2(OtableCommentsViewModel otableCommentsViewModel0, kotlin.coroutines.d d0) {
        OtableCommentsViewModel.this = otableCommentsViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.2(OtableCommentsViewModel.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
        return ((OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Api ocafeError$Api0 = (Api)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(A.areEqual(ocafeError$Api0.getErrorCode(), CommentNotFound.INSTANCE)) {
                    OtableCommentsViewModel.this.tryEmit(OtableCommentsViewModel.this.getShowToastWithCodeEvent(), ocafeError$Api0);
                    OtableCommentsViewModel.fetchComments$default(OtableCommentsViewModel.this, false, false, false, 6, null);
                    return O7.a.boxBoolean(true);
                }
                this.L$0 = null;
                this.label = 1;
                object0 = OtableCommentsViewModel.access$getCommentsErrorHandler$p(OtableCommentsViewModel.this).invoke(ocafeError$Api0, this);
                return object0 == object1 ? object1 : O7.a.boxBoolean(((Boolean)object0).booleanValue());
            }
            case 1: {
                r.throwOnFailure(object0);
                return O7.a.boxBoolean(((Boolean)object0).booleanValue());
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

