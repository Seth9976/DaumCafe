package net.daum.android.cafe.activity.notice.cafeaction;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.activity.notice.b0;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

@d(c = "net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel$resetAllNewCommentData$2", f = "NoticeCafeActionSubViewModel.kt", i = {0}, l = {0x80}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NoticeCafeActionSubViewModel.resetAllNewCommentData.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public NoticeCafeActionSubViewModel.resetAllNewCommentData.2(NoticeCafeActionSubViewModel noticeCafeActionSubViewModel0, kotlin.coroutines.d d0) {
        NoticeCafeActionSubViewModel.this = noticeCafeActionSubViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new NoticeCafeActionSubViewModel.resetAllNewCommentData.2(NoticeCafeActionSubViewModel.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
        return ((NoticeCafeActionSubViewModel.resetAllNewCommentData.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Api ocafeError$Api0 = (Api)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                b0 b00 = new b0(new Error(ocafeError$Api0, null, false, 6, null), null, null, 6, null);
                this.L$0 = null;
                this.label = 1;
                return NoticeCafeActionSubViewModel.this.emit(NoticeCafeActionSubViewModel.this.getNoticeCafeActionEvent(), b00, this) == object1 ? object1 : O7.a.boxBoolean(true);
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

