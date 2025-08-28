package net.daum.android.cafe.activity.popular.view;

import O7.a;
import O7.d;
import U7.p;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel$waitStateIdle$2", f = "PopularFragmentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/popular/view/PopularUiState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PopularFragmentViewModel.waitStateIdle.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public PopularFragmentViewModel.waitStateIdle.2(kotlin.coroutines.d d0) {
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new PopularFragmentViewModel.waitStateIdle.2(d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(L l0, kotlin.coroutines.d d0) {
        return ((PopularFragmentViewModel.waitStateIdle.2)this.create(l0, d0)).invokeSuspend(kotlin.L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        L l0 = (L)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        return a.boxBoolean(A.areEqual(l0, I.INSTANCE));
    }
}

