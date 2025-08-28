package net.daum.android.cafe.activity.cafe.home.base;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.model.CafeDataModel;

@d(c = "net.daum.android.cafe.activity.cafe.home.base.CafeHomeFragment$initObserve$1", f = "CafeHomeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/model/CafeDataModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeHomeFragment.initObserve.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public CafeHomeFragment.initObserve.1(CafeHomeFragment cafeHomeFragment0, kotlin.coroutines.d d0) {
        CafeHomeFragment.this = cafeHomeFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeHomeFragment.initObserve.1(CafeHomeFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((CafeDataModel)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(CafeDataModel cafeDataModel0, kotlin.coroutines.d d0) {
        return ((CafeHomeFragment.initObserve.1)this.create(cafeDataModel0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        CafeDataModel cafeDataModel0 = (CafeDataModel)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        CafeHomeFragment.access$checkPromotionAndLaunchWebView(CafeHomeFragment.this, cafeDataModel0);
        return L.INSTANCE;
    }
}

