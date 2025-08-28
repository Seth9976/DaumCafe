package net.daum.android.cafe.activity.homemain;

import Ga.a;
import Ga.b;
import Ib.f;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.homemain.HomeMainActivity$observeViewModel$3", f = "HomeMainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/popular/event/PopularEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class HomeMainActivity.observeViewModel.3 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public HomeMainActivity.observeViewModel.3(HomeMainActivity homeMainActivity0, kotlin.coroutines.d d0) {
        HomeMainActivity.this = homeMainActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new HomeMainActivity.observeViewModel.3(HomeMainActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(Ga.d d0, kotlin.coroutines.d d1) {
        return ((HomeMainActivity.observeViewModel.3)this.create(d0, d1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Ga.d)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Ga.d d0 = (Ga.d)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        f f0 = null;
        if(d0 instanceof a) {
            f f1 = HomeMainActivity.access$getBinding$p(HomeMainActivity.this);
            if(f1 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                f0 = f1;
            }
            f0.drawerLayout.closeDrawer(0x800003);
            return L.INSTANCE;
        }
        if(d0 instanceof b) {
            f f2 = HomeMainActivity.access$getBinding$p(HomeMainActivity.this);
            if(f2 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                f0 = f2;
            }
            f0.drawerLayout.openDrawer(0x800003);
        }
        return L.INSTANCE;
    }
}

