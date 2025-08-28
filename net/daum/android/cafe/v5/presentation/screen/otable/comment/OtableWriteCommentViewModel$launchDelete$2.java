package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableWriteCommentViewModel$launchDelete$2", f = "OtableWriteCommentViewModel.kt", i = {}, l = {0x7C}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteCommentViewModel.launchDelete.2 extends SuspendLambda implements p {
    int label;

    public OtableWriteCommentViewModel.launchDelete.2(OtableWriteCommentViewModel otableWriteCommentViewModel0, kotlin.coroutines.d d0) {
        OtableWriteCommentViewModel.this = otableWriteCommentViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableWriteCommentViewModel.launchDelete.2(OtableWriteCommentViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
        return ((OtableWriteCommentViewModel.launchDelete.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                return OtableWriteCommentViewModel.this.emit(OtableWriteCommentViewModel.this.getOnErrorUpdatedComment(), L.INSTANCE, this) == object1 ? object1 : O7.a.boxBoolean(true);
            }
            case 1: {
                r.throwOnFailure(object0);
                return O7.a.boxBoolean(true);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

