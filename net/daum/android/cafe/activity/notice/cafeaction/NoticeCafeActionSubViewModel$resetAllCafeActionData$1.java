package net.daum.android.cafe.activity.notice.cafeaction;

import O7.d;
import U7.p;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.activity.notice.c0;
import net.daum.android.cafe.model.RequestResult;

@d(c = "net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubViewModel$resetAllCafeActionData$1", f = "NoticeCafeActionSubViewModel.kt", i = {}, l = {101, 107}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/model/RequestResult;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NoticeCafeActionSubViewModel.resetAllCafeActionData.1 extends SuspendLambda implements p {
    final List $newComment;
    int label;

    public NoticeCafeActionSubViewModel.resetAllCafeActionData.1(NoticeCafeActionSubViewModel noticeCafeActionSubViewModel0, List list0, kotlin.coroutines.d d0) {
        NoticeCafeActionSubViewModel.this = noticeCafeActionSubViewModel0;
        this.$newComment = list0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new NoticeCafeActionSubViewModel.resetAllCafeActionData.1(NoticeCafeActionSubViewModel.this, this.$newComment, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((RequestResult)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(RequestResult requestResult0, kotlin.coroutines.d d0) {
        return ((NoticeCafeActionSubViewModel.resetAllCafeActionData.1)this.create(requestResult0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                c0 c00 = new c0(h0.emptyList(), this.$newComment);
                this.label = 1;
                if(NoticeCafeActionSubViewModel.this.emit(NoticeCafeActionSubViewModel.this.getNoticeCafeActionEvent(), c00, this) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        this.label = 2;
        return NoticeCafeActionSubViewModel.access$getEventFeature$p(NoticeCafeActionSubViewModel.this).produceEvent(net.daum.android.cafe.activity.notice.d.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
    }
}

