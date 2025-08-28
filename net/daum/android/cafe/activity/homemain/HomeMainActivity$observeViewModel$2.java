package net.daum.android.cafe.activity.homemain;

import O7.d;
import U7.p;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.U;

@d(c = "net.daum.android.cafe.activity.homemain.HomeMainActivity$observeViewModel$2", f = "HomeMainActivity.kt", i = {}, l = {0x7A}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class HomeMainActivity.observeViewModel.2 extends SuspendLambda implements p {
    int label;

    public HomeMainActivity.observeViewModel.2(HomeMainActivity homeMainActivity0, kotlin.coroutines.d d0) {
        HomeMainActivity.this = homeMainActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new HomeMainActivity.observeViewModel.2(HomeMainActivity.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((HomeMainActivity.observeViewModel.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                U u0 = HomeMainActivity.access$getActivityViewModel(HomeMainActivity.this).getEventFlow();
                net.daum.android.cafe.activity.homemain.r r0 = new net.daum.android.cafe.activity.homemain.r(HomeMainActivity.this);
                this.label = 1;
                if(u0.collect(r0, this) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new KotlinNothingValueException();
    }
}

