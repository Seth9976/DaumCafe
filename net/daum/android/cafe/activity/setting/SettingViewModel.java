package net.daum.android.cafe.activity.setting;

import Gc.j;
import U7.p;
import Yb.f;
import cc.d;
import cc.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.model.AndroidVersionInfo;
import net.daum.android.cafe.model.InitInfo;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Initial;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B!\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fJ\u0006\u0010\u001D\u001A\u00020\u001EJ\u0006\u0010\u001F\u001A\u00020\u001EJ\u0006\u0010 \u001A\u00020\u001EJ\u0006\u0010!\u001A\u00020\u001EJ\u0006\u0010\"\u001A\u00020\u001ER\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u001D\u0010\u0012\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u001A0\u0019¢\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001C¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/activity/setting/SettingViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "getLoginStateUseCase", "Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateUseCase;", "logoutUseCase", "Lnet/daum/android/cafe/login/domain/usecase/LogoutUseCase;", "getInitInfoUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafe/GetInitInfoUseCase;", "<init>", "(Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateUseCase;Lnet/daum/android/cafe/login/domain/usecase/LogoutUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafe/GetInitInfoUseCase;)V", "loginStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lnet/daum/android/cafe/feature/login/domain/model/CafeLoginState;", "getLoginStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "versionStateFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "Lnet/daum/android/cafe/model/AndroidVersionInfo;", "getVersionStateFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "uiEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/activity/setting/SettingUiEvent;", "getUiEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "showLoginAlertOrStartLogin", "Lkotlinx/coroutines/Job;", "startLogin", "startLogout", "getInitInfo", "openPlayStore", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SettingViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final e r;
    public final j s;
    public final e0 t;
    public final t u;
    public final r v;

    public SettingViewModel(d d0, e e0, j j0) {
        A.checkNotNullParameter(d0, "getLoginStateUseCase");
        A.checkNotNullParameter(e0, "logoutUseCase");
        A.checkNotNullParameter(j0, "getInitInfoUseCase");
        super(null, 1, null);
        this.r = e0;
        this.s = j0;
        this.t = d0.invoke();
        this.u = CafeFlow.Companion.stateFlow(Initial.INSTANCE);
        this.v = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public final N0 getInitInfo() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                SettingViewModel.this = settingViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.setting.SettingViewModel.getInitInfo.1(SettingViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.setting.SettingViewModel.getInitInfo.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        h h0 = SettingViewModel.this.s.invoke();
                        h h1 = SettingViewModel.this.ignoreCommonError(h0);
                        net.daum.android.cafe.activity.setting.SettingViewModel.getInitInfo.1.1 settingViewModel$getInitInfo$1$10 = new p() {
                            Object L$0;
                            int label;

                            {
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.setting.SettingViewModel.getInitInfo.1.1(d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((InitInfo)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(InitInfo initInfo0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.activity.setting.SettingViewModel.getInitInfo.1.1)this.create(initInfo0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                InitInfo initInfo0 = (InitInfo)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                return initInfo0.getAndroidVersionInfo();
                            }
                        };
                        h h2 = SettingViewModel.this.mapData(h1, settingViewModel$getInitInfo$1$10);
                        net.daum.android.cafe.activity.setting.SettingViewModel.getInitInfo.1.2 settingViewModel$getInitInfo$1$20 = new p(null) {
                            Object L$0;
                            int label;

                            {
                                SettingViewModel.this = settingViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.setting.SettingViewModel.getInitInfo.1.2(SettingViewModel.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((CafeAsyncState)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(CafeAsyncState cafeAsyncState0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.activity.setting.SettingViewModel.getInitInfo.1.2)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        this.L$0 = null;
                                        this.label = 1;
                                        return SettingViewModel.this.emit(SettingViewModel.this.getVersionStateFlow(), cafeAsyncState0, this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(SettingViewModel.this, h2, null, settingViewModel$getInitInfo$1$20, this, 1, null) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final e0 getLoginStateFlow() {
        return this.t;
    }

    public final r getUiEvent() {
        return this.v;
    }

    public final t getVersionStateFlow() {
        return this.u;
    }

    public final N0 openPlayStore() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                SettingViewModel.this = settingViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.setting.SettingViewModel.openPlayStore.1(SettingViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.setting.SettingViewModel.openPlayStore.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        L0 l00 = new L0(((AndroidVersionInfo)((CafeAsyncState)((i)SettingViewModel.this.getVersionStateFlow()).getValue()).getData()));
                        this.label = 1;
                        return SettingViewModel.this.emit(SettingViewModel.this.getUiEvent(), l00, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 showLoginAlertOrStartLogin() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                SettingViewModel.this = settingViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.setting.SettingViewModel.showLoginAlertOrStartLogin.1(SettingViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.setting.SettingViewModel.showLoginAlertOrStartLogin.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(((f)SettingViewModel.this.getLoginStateFlow().getValue()).isLogin()) {
                            this.label = 1;
                            if(SettingViewModel.this.emit(SettingViewModel.this.getUiEvent(), M0.INSTANCE, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            this.label = 2;
                            if(SettingViewModel.this.emit(SettingViewModel.this.getUiEvent(), net.daum.android.cafe.activity.setting.N0.INSTANCE, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 startLogin() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                SettingViewModel.this = settingViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.setting.SettingViewModel.startLogin.1(SettingViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.setting.SettingViewModel.startLogin.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(SettingViewModel.this.r.invoke(this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.label = 2;
                return SettingViewModel.this.emit(SettingViewModel.this.getUiEvent(), net.daum.android.cafe.activity.setting.N0.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 startLogout() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                SettingViewModel.this = settingViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.setting.SettingViewModel.startLogout.1(SettingViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.setting.SettingViewModel.startLogout.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(SettingViewModel.this.r.invoke(this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.label = 2;
                return SettingViewModel.this.emit(SettingViewModel.this.getUiEvent(), K0.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }
}

