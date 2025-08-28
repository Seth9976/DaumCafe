package net.daum.android.cafe.v5.presentation.screen.home;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

@d(c = "net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel$observeIsSettingBadge$1", f = "HomeViewModel.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class HomeViewModel.observeIsSettingBadge.1 extends SuspendLambda implements p {
    int label;

    public HomeViewModel.observeIsSettingBadge.1(HomeViewModel homeViewModel0, kotlin.coroutines.d d0) {
        HomeViewModel.this = homeViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new HomeViewModel.observeIsSettingBadge.1(HomeViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((HomeViewModel.observeIsSettingBadge.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = HomeViewModel.access$getDataStore$p(HomeViewModel.this).isSettingBadgeOn();
                net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.observeIsSettingBadge.1.1 homeViewModel$observeIsSettingBadge$1$10 = new p(null) {
                    boolean Z$0;
                    int label;

                    {
                        HomeViewModel.this = homeViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.observeIsSettingBadge.1.1(HomeViewModel.this, d0);
                        d1.Z$0 = ((Boolean)object0).booleanValue();
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(boolean z, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.observeIsSettingBadge.1.1)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        boolean z = this.Z$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        z z1 = new z(z, 0);
                        HomeViewModel.this.setState(z1);
                        return L.INSTANCE;
                    }

                    private static final s invokeSuspend$lambda$0(boolean z, s s0) {
                        return s.copy$default(s0, null, z, false, null, null, null, null, 0x7D, null);
                    }
                };
                this.label = 1;
                return j.collectLatest(h0, homeViewModel$observeIsSettingBadge$1$10, this) == object1 ? object1 : L.INSTANCE;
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

