package net.daum.android.cafe.activity.init;

import O7.i;
import U7.p;
import androidx.lifecycle.E0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.init.repository.InitRepository;
import net.daum.android.cafe.dao.base.a;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.Event;
import net.daum.android.cafe.util.setting.l;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00172\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u0001\u0017B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0011\u001A\u00020\u0012H\u0002J\u000E\u0010\u0013\u001A\u00020\u0012H\u0082@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001A\u00020\u00122\u0006\u0010\u0016\u001A\u00020\u000FH\u0002R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\t\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u000B0\n¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0017\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u000F0\n¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\r¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/activity/init/InitViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "initRepository", "Lnet/daum/android/cafe/activity/init/repository/InitRepository;", "<init>", "(Lnet/daum/android/cafe/activity/init/repository/InitRepository;)V", "startHomeEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/model/Event;", "getStartHomeEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "showToastEvent", "", "getShowToastEvent", "showToastApiUrlWhenDebug", "", "runInit", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showToast", "message", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class InitViewModel extends CafeStateViewModel {
    public static final int $stable;
    public static final d Companion;
    public final InitRepository r;
    public final r s;
    public final r t;

    static {
        InitViewModel.Companion = new d(null);
        InitViewModel.$stable = 8;
    }

    public InitViewModel(InitRepository initRepository0) {
        A.checkNotNullParameter(initRepository0, "initRepository");
        super(null, 1, null);
        this.r = initRepository0;
        this.s = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        r r0 = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.t = r0;
        if(l.isDev()) {
            this.tryEmit(r0, a.INSTANCE.getCafeUrl());
        }
        kotlinx.coroutines.l.launch$default(E0.getViewModelScope(this), null, null, new p(null) {
            int label;

            {
                InitViewModel.this = initViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.init.InitViewModel.1(InitViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.init.InitViewModel.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(LoginFacade.INSTANCE.awaitLoginResult(this) == object1) {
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
                return InitViewModel.access$runInit(InitViewModel.this, this) == object1 ? object1 : L.INSTANCE;
            }
        }, 3, null);
    }

    public static final Object access$runInit(InitViewModel initViewModel0, kotlin.coroutines.d d0) {
        InitViewModel.runInit.1 initViewModel$runInit$10;
        initViewModel0.getClass();
        if(d0 instanceof InitViewModel.runInit.1) {
            initViewModel$runInit$10 = (InitViewModel.runInit.1)d0;
            int v = initViewModel$runInit$10.label;
            if((v & 0x80000000) == 0) {
                initViewModel$runInit$10 = new InitViewModel.runInit.1(initViewModel0, d0);
            }
            else {
                initViewModel$runInit$10.label = v ^ 0x80000000;
            }
        }
        else {
            initViewModel$runInit$10 = new InitViewModel.runInit.1(initViewModel0, d0);
        }
        Object object0 = initViewModel$runInit$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(initViewModel$runInit$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                initViewModel$runInit$10.label = 1;
                object0 = initViewModel0.r.runInit(initViewModel$runInit$10);
                if(object0 != object1) {
                    goto label_23;
                }
                break;
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
            label_23:
                initViewModel$runInit$10.L$0 = i.nullOutSpilledVariable(((Event)object0));
                initViewModel$runInit$10.I$0 = 0;
                initViewModel$runInit$10.label = 2;
                if(initViewModel0.emit(initViewModel0.s, ((Event)object0), initViewModel$runInit$10) != object1) {
                    return L.INSTANCE;
                }
                break;
            }
            case 2: {
                Event event0 = (Event)initViewModel$runInit$10.L$0;
                kotlin.r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    }

    public final r getShowToastEvent() {
        return this.t;
    }

    public final r getStartHomeEvent() {
        return this.s;
    }
}

