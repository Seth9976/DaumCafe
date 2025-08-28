package net.daum.android.cafe.v5.presentation.screen.home;

import O7.d;
import U7.p;
import Yb.f;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

@d(c = "net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel$observeLoginState$1", f = "HomeViewModel.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class HomeViewModel.observeLoginState.1 extends SuspendLambda implements p {
    int label;

    public HomeViewModel.observeLoginState.1(HomeViewModel homeViewModel0, kotlin.coroutines.d d0) {
        HomeViewModel.this = homeViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new HomeViewModel.observeLoginState.1(HomeViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((HomeViewModel.observeLoginState.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = HomeViewModel.access$getGetLoginStateChangedUseCase$p(HomeViewModel.this).invoke();
                net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.observeLoginState.1.1 homeViewModel$observeLoginState$1$10 = new p(null) {
                    Object L$0;
                    int label;

                    {
                        HomeViewModel.this = homeViewModel0;
                        super(2, d0);
                    }

                    public static s a(f f0, HomeViewModel homeViewModel0, s s0) {
                        return net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.observeLoginState.1.1.invokeSuspend$lambda$0(f0, homeViewModel0, s0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.observeLoginState.1.1(HomeViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(f f0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.observeLoginState.1.1)this.create(f0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((f)object0), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        f f0 = (f)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        A a0 = new A(0, f0, HomeViewModel.this);
                        HomeViewModel.this.setState(a0);
                        return L.INSTANCE;
                    }

                    private static final s invokeSuspend$lambda$0(f f0, HomeViewModel homeViewModel0, s s0) {
                        if(!kotlin.jvm.internal.A.areEqual(s0.getLoginState(), f0)) {
                            homeViewModel0.fetch();
                        }
                        return s.copy$default(s0, f0, false, false, null, null, null, null, 0x7E, null);
                    }
                };
                this.label = 1;
                return j.collectLatest(h0, homeViewModel$observeLoginState$1$10, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

