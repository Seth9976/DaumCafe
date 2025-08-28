package net.daum.android.cafe.v5.presentation.screen.drawer;

import U7.p;
import U7.q;
import androidx.room.support.f;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.OcafeSideMenuSection;
import net.daum.android.cafe.v5.domain.model.UserSideMenuModel;
import net.daum.android.cafe.v5.domain.usecase.user.GetOcafeSideMenuFoldStateUseCase;
import net.daum.android.cafe.v5.domain.usecase.user.GetUserSideMenuUseCase;
import net.daum.android.cafe.v5.domain.usecase.user.v;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.UserSideMenu.Companion;
import net.daum.android.cafe.v5.presentation.model.UserSideMenu;
import net.daum.android.cafe.v5.presentation.screen.composable.common.I;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u001C\u0010\u0010\u001A\u00020\u00112\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u000F2\b\b\u0002\u0010\u0013\u001A\u00020\u0014J\u0006\u0010\u0015\u001A\u00020\u0016J\u000E\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0018\u001A\u00020\u0019J\u0006\u0010\u001A\u001A\u00020\u0016J\u0016\u0010\u001B\u001A\u00020\u00112\u0006\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u0014J\u000E\u0010\u001F\u001A\u00020\u00162\u0006\u0010\u0013\u001A\u00020\u0014R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerUiState;", "Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerUiEvent;", "getUserSideMenuUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetUserSideMenuUseCase;", "getOcafeSideMenuFoldStateUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeSideMenuFoldStateUseCase;", "setSideMenuFoldStateUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/SetSideMenuFoldStateUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/user/GetUserSideMenuUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeSideMenuFoldStateUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/SetSideMenuFoldStateUseCase;)V", "getGetUserSideMenuUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/GetUserSideMenuUseCase;", "curProfileId", "", "fetchSideMenu", "Lkotlinx/coroutines/Job;", "profileId", "isDrawerOpen", "", "clearData", "", "selectTable", "tableId", "", "onTableFavoriteStateChanged", "setSideMenuFoldState", "section", "Lnet/daum/android/cafe/v5/domain/model/OcafeSideMenuSection;", "isFold", "onDrawerStateChanged", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeDrawerViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final GetUserSideMenuUseCase r;
    public final GetOcafeSideMenuFoldStateUseCase s;
    public final v t;
    public String u;

    public OcafeDrawerViewModel(GetUserSideMenuUseCase getUserSideMenuUseCase0, GetOcafeSideMenuFoldStateUseCase getOcafeSideMenuFoldStateUseCase0, v v0) {
        A.checkNotNullParameter(getUserSideMenuUseCase0, "getUserSideMenuUseCase");
        A.checkNotNullParameter(getOcafeSideMenuFoldStateUseCase0, "getOcafeSideMenuFoldStateUseCase");
        A.checkNotNullParameter(v0, "setSideMenuFoldStateUseCase");
        super(new E(null, null, false, 7, null));
        this.r = getUserSideMenuUseCase0;
        this.s = getOcafeSideMenuFoldStateUseCase0;
        this.t = v0;
        this.u = "";
        this.launchInScopeWithState(this.mapIfSuccess(CafeStateStoreFlow.stateValueFlow$default(this, null, new x(this, 2), 1, null), new q() {
            Object L$0;
            Object L$1;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((E)object0), ((Map)object1), ((d)object2));
            }

            public final Object invoke(E e0, Map map0, d d0) {
                net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.2 ocafeDrawerViewModel$20 = new net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.2(d0);
                ocafeDrawerViewModel$20.L$0 = e0;
                ocafeDrawerViewModel$20.L$1 = map0;
                return ocafeDrawerViewModel$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                E e0 = (E)this.L$0;
                Map map0 = (Map)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return E.copy$default(e0, map0, null, false, 6, null);
            }
        }));

        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel$1$1", f = "OcafeDrawerViewModel.kt", i = {}, l = {0x20}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001A\u00020\u0001*\u001A\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00030\u00022\u0006\u0010\u0007\u001A\u00020\bH\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "", "Lnet/daum/android/cafe/v5/domain/model/OcafeSideMenuSection;", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.1.1 extends SuspendLambda implements q {
            int label;

            public net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.1.1(OcafeDrawerViewModel ocafeDrawerViewModel0, d d0) {
                OcafeDrawerViewModel.this = ocafeDrawerViewModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Throwable)object1), ((d)object2));
            }

            public final Object invoke(i i0, Throwable throwable0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.1.1(OcafeDrawerViewModel.this, d0).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return OcafeDrawerViewModel.this.emit(OcafeDrawerViewModel.this.getOnBackPressEvent(), L.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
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

    }

    public final void clearData() {
        this.setState(new I(13));
    }

    public final N0 fetchSideMenu(String s, boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(this, z, null) {
            final boolean $isDrawerOpen;
            final String $profileId;
            int label;

            {
                this.$profileId = s;
                OcafeDrawerViewModel.this = ocafeDrawerViewModel0;
                this.$isDrawerOpen = z;
                super(2, d0);
            }

            public static h a(OcafeDrawerViewModel ocafeDrawerViewModel0, boolean z) {
                return net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.fetchSideMenu.1.invokeSuspend$lambda$1(ocafeDrawerViewModel0, z);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.fetchSideMenu.1(this.$profileId, OcafeDrawerViewModel.this, this.$isDrawerOpen, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.fetchSideMenu.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        String s = this.$profileId;
                        if(s != null) {
                            OcafeDrawerViewModel.this.u = s;
                        }
                        F f0 = new F(OcafeDrawerViewModel.this, this.$isDrawerOpen);
                        h h0 = CafeStateStoreFlow.stateValueFlow$default(OcafeDrawerViewModel.this, null, f0, 1, null);
                        net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.fetchSideMenu.1.2 ocafeDrawerViewModel$fetchSideMenu$1$20 = new q() {
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((E)object0), ((CafeAsyncState)object1), ((d)object2));
                            }

                            public final Object invoke(E e0, CafeAsyncState cafeAsyncState0, d d0) {
                                net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.fetchSideMenu.1.2 ocafeDrawerViewModel$fetchSideMenu$1$20 = new net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.fetchSideMenu.1.2(d0);
                                ocafeDrawerViewModel$fetchSideMenu$1$20.L$0 = e0;
                                ocafeDrawerViewModel$fetchSideMenu$1$20.L$1 = cafeAsyncState0;
                                return ocafeDrawerViewModel$fetchSideMenu$1$20.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                E e0 = (E)this.L$0;
                                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$1;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                return E.copy$default(e0, null, e0.getUserSideMenuState().copy(cafeAsyncState0), false, 5, null);
                            }
                        };
                        h h1 = OcafeDrawerViewModel.this.mapOnEach(h0, ocafeDrawerViewModel$fetchSideMenu$1$20);
                        this.label = 1;
                        return OcafeDrawerViewModel.this.collectAndSetState(h1, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.fetchSideMenu.1.1.2 extends AdaptedFunctionReference implements p {
                    public net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.fetchSideMenu.1.1.2(Object object0) {
                        super(2, object0, Companion.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/UserSideMenuModel;)Lnet/daum/android/cafe/v5/presentation/model/UserSideMenu;", 4);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((UserSideMenuModel)object0), ((d)object1));
                    }

                    public final Object invoke(UserSideMenuModel userSideMenuModel0, d d0) {
                        return net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.fetchSideMenu.1.invokeSuspend$lambda$1$from(((Companion)this.receiver), userSideMenuModel0, d0);
                    }
                }

            }

            private static final h invokeSuspend$lambda$1(OcafeDrawerViewModel ocafeDrawerViewModel0, boolean z) {
                return CafeAsyncStateFlow.applyCommonErrorHandling$default(ocafeDrawerViewModel0, ocafeDrawerViewModel0.mapData(new G(ocafeDrawerViewModel0.getGetUserSideMenuUseCase().invoke(ocafeDrawerViewModel0.u), z), new net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.fetchSideMenu.1.1.2(UserSideMenu.Companion)), null, 1, null);
            }

            private static final Object invokeSuspend$lambda$1$from(Companion userSideMenu$Companion0, UserSideMenuModel userSideMenuModel0, d d0) {
                return userSideMenu$Companion0.from(userSideMenuModel0);
            }
        }, 1, null);
    }

    public static N0 fetchSideMenu$default(OcafeDrawerViewModel ocafeDrawerViewModel0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            z = false;
        }
        return ocafeDrawerViewModel0.fetchSideMenu(s, z);
    }

    public final GetUserSideMenuUseCase getGetUserSideMenuUseCase() {
        return this.r;
    }

    public final void onDrawerStateChanged(boolean z) {
        this.setEvent(new B(z));
        this.setState(new f(z, 3));
    }

    public final void onTableFavoriteStateChanged() {
        OcafeDrawerViewModel.fetchSideMenu$default(this, null, false, 3, null);
    }

    public final void selectTable(long v) {
        this.setEvent(new C(v));
    }

    public final N0 setSideMenuFoldState(OcafeSideMenuSection ocafeSideMenuSection0, boolean z) {
        A.checkNotNullParameter(ocafeSideMenuSection0, "section");
        return CafeStateViewModel.launch$default(this, null, new p(this, ocafeSideMenuSection0, null) {
            final boolean $isFold;
            final OcafeSideMenuSection $section;
            int I$0;
            int label;

            {
                this.$isFold = z;
                OcafeDrawerViewModel.this = ocafeDrawerViewModel0;
                this.$section = ocafeSideMenuSection0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.setSideMenuFoldState.1(this.$isFold, OcafeDrawerViewModel.this, this.$section, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel.setSideMenuFoldState.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.I$0 = !this.$isFold;
                        this.label = 1;
                        return OcafeDrawerViewModel.this.t.invoke(this.$section, !this.$isFold, this) == object1 ? object1 : L.INSTANCE;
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
        }, 1, null);
    }
}

