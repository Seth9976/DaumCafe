package net.daum.android.cafe.activity.notice.cafeaction;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.notice.f0;

@d(c = "net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubTabFragment$renderSuccessData$1", f = "NoticeCafeActionSubTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NoticeCafeActionSubTabFragment.renderSuccessData.1 extends SuspendLambda implements p {
    final f0 $event;
    int label;

    public NoticeCafeActionSubTabFragment.renderSuccessData.1(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0, f0 f00, kotlin.coroutines.d d0) {
        NoticeCafeActionSubTabFragment.this = noticeCafeActionSubTabFragment0;
        this.$event = f00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new NoticeCafeActionSubTabFragment.renderSuccessData.1(NoticeCafeActionSubTabFragment.this, this.$event, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((NoticeCafeActionSubTabFragment.renderSuccessData.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        NoticeCafeActionSubTabFragment.access$getParentViewModel(NoticeCafeActionSubTabFragment.this).postCafeActionCount(this.$event.getNoticeActionList().size());
        NoticeCafeActionSubTabFragment.access$getParentViewModel(NoticeCafeActionSubTabFragment.this).postNewCommentCount(this.$event.getNoticeNewComment().size());
        return L.INSTANCE;
    }
}

