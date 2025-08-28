package net.daum.mf.login.ui.login;

import U7.p;
import androidx.lifecycle.D0;
import androidx.lifecycle.E0;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;
import net.daum.mf.login.data.login.DaumLoginRepository;
import net.daum.mf.login.data.login.a;

public final class DaumLoginInfoViewModel extends D0 {
    public final P e;
    public final e0 f;

    public DaumLoginInfoViewModel() {
        super();
        P p0 = f0.MutableStateFlow(e.INSTANCE);
        this.e = p0;
        this.f = j.asStateFlow(p0);
        DaumLoginRepository.INSTANCE.refreshLogin();
        DaumLoginInfoViewModel.initLoginState.1 daumLoginInfoViewModel$initLoginState$10 = new DaumLoginInfoViewModel.initLoginState.1(this, null);
        j.launchIn(j.onEach(a.INSTANCE.getLoginStateFlow(), daumLoginInfoViewModel$initLoginState$10), E0.getViewModelScope(this));
    }

    public static final P access$get_uiState$p(DaumLoginInfoViewModel daumLoginInfoViewModel0) {
        return daumLoginInfoViewModel0.e;
    }

    public final e0 getUiState() {
        return this.f;
    }

    public final void performLogout() {
        l.launch$default(E0.getViewModelScope(this), null, null, new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.ui.login.DaumLoginInfoViewModel.performLogout.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.ui.login.DaumLoginInfoViewModel.performLogout.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return DaumLoginRepository.INSTANCE.logout-IoAF18A(this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        ((Result)object0).unbox-impl();
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }
}

