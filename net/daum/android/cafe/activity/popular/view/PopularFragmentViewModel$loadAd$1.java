package net.daum.android.cafe.activity.popular.view;

import O7.d;
import U7.p;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel$loadAd$1", f = "PopularFragmentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "", "Lnet/daum/android/cafe/model/popular/PopularPage;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PopularFragmentViewModel.loadAd.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public PopularFragmentViewModel.loadAd.1(PopularFragmentViewModel popularFragmentViewModel0, kotlin.coroutines.d d0) {
        PopularFragmentViewModel.this = popularFragmentViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new PopularFragmentViewModel.loadAd.1(PopularFragmentViewModel.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((List)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(List list0, kotlin.coroutines.d d0) {
        return ((PopularFragmentViewModel.loadAd.1)this.create(list0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        List list0 = (List)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        PopularFragmentViewModel.access$onLoadPages(PopularFragmentViewModel.this, list0);
        return L.INSTANCE;
    }
}

