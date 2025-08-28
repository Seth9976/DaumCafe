package net.daum.android.cafe.activity.cafe.home.base;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.x0;

@d(c = "net.daum.android.cafe.activity.cafe.home.base.CafeHomeFragment$initObserve$4", f = "CafeHomeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "type", "Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeEventType;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeHomeFragment.initObserve.4 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public CafeHomeFragment.initObserve.4(CafeHomeFragment cafeHomeFragment0, kotlin.coroutines.d d0) {
        CafeHomeFragment.this = cafeHomeFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeHomeFragment.initObserve.4(CafeHomeFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((CafeHomeEventType)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(CafeHomeEventType cafeHomeEventType0, kotlin.coroutines.d d0) {
        return ((CafeHomeFragment.initObserve.4)this.create(cafeHomeEventType0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        CafeHomeEventType cafeHomeEventType0 = (CafeHomeEventType)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        net.daum.android.cafe.activity.cafe.home.d d0 = null;
        r.throwOnFailure(object0);
        int v = g.$EnumSwitchMapping$0[cafeHomeEventType0.ordinal()];
        if(v != 1) {
            switch(v) {
                case 2: {
                    net.daum.android.cafe.activity.cafe.home.d d1 = CafeHomeFragment.access$getCafeHomeDelegate$p(CafeHomeFragment.this);
                    if(d1 == null) {
                        A.throwUninitializedPropertyAccessException("cafeHomeDelegate");
                    }
                    else {
                        d0 = d1;
                    }
                    d0.refresh();
                    return L.INSTANCE;
                }
                case 3: {
                    net.daum.android.cafe.activity.cafe.home.d d2 = CafeHomeFragment.access$getCafeHomeDelegate$p(CafeHomeFragment.this);
                    if(d2 == null) {
                        A.throwUninitializedPropertyAccessException("cafeHomeDelegate");
                    }
                    else {
                        d0 = d2;
                    }
                    d0.refreshBannerAd();
                    return L.INSTANCE;
                }
                case 4: {
                    x0.showToast(CafeHomeFragment.this.requireContext(), Z0.Toast_unblock_failure);
                    return L.INSTANCE;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        CafeHomeFragment.access$onReachLimitedHeartCount(CafeHomeFragment.this);
        return L.INSTANCE;
    }
}

