package net.daum.mf.login.ui;

import U7.p;
import androidx.lifecycle.D0;
import androidx.lifecycle.E0;
import androidx.lifecycle.r0;
import com.kakao.sdk.auth.model.OAuthToken;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;
import net.daum.mf.login.DaumLoginSdk;
import net.daum.mf.login.api.DaumLoginKakaoApi;
import net.daum.mf.login.data.login.DaumLoginRepository;
import net.daum.mf.login.model.DaumLoginResult;
import net.daum.mf.login.model.DaumLoginState;
import net.daum.mf.login.model.DaumLoginStateKt;

public final class DaumLoginBridgeViewModel extends D0 {
    public final r0 e;
    public final P f;
    public final e0 g;

    public DaumLoginBridgeViewModel(r0 r00) {
        A.checkNotNullParameter(r00, "savedStateHandle");
        super();
        this.e = r00;
        P p0 = f0.MutableStateFlow(new u(null, false, null, 7, null));
        this.f = p0;
        this.g = j.asStateFlow(p0);
        DaumLoginBridgeUiMode daumLoginBridgeUiMode0 = DaumLoginBridgeUiMode.Companion.parse(r00);
        DaumLoginBridgeUiMode daumLoginBridgeUiMode1 = daumLoginBridgeUiMode0 == null ? null : daumLoginBridgeUiMode0.asRestored();
        if(daumLoginBridgeUiMode1 != null) {
            do {
                Object object0 = ((StateFlowImpl)this.f).getValue();
                u u0 = u.copy$default(((u)object0), daumLoginBridgeUiMode1, false, null, 6, null);
            }
            while(!((StateFlowImpl)this.f).compareAndSet(object0, u0));
            return;
        }
        this.execute(DaumLoginBridgeRequest.Companion.parse(r00));
    }

    public final void consumeMode() {
        do {
            Object object0 = ((StateFlowImpl)this.f).getValue();
            u u0 = u.copy$default(((u)object0), null, false, null, 6, null);
        }
        while(!((StateFlowImpl)this.f).compareAndSet(object0, u0));
    }

    public final void consumeResult() {
        do {
            Object object0 = ((StateFlowImpl)this.f).getValue();
            u u0 = u.copy$default(((u)object0), null, false, null, 3, null);
        }
        while(!((StateFlowImpl)this.f).compareAndSet(object0, u0));
    }

    public final void execute(DaumLoginBridgeRequest daumLoginBridgeRequest0) {
        l.launch$default(E0.getViewModelScope(this), null, null, new p(daumLoginBridgeRequest0, null) {
            final DaumLoginBridgeRequest $request;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            {
                DaumLoginBridgeViewModel.this = daumLoginBridgeViewModel0;
                this.$request = daumLoginBridgeRequest0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.ui.DaumLoginBridgeViewModel.execute.1(DaumLoginBridgeViewModel.this, this.$request, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.ui.DaumLoginBridgeViewModel.execute.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                IntegrateAccount daumLoginBridgeUiMode$IntegrateAccount0;
                P p1;
                Object object2;
                u u0;
                DaumLoginBridgeRequest daumLoginBridgeRequest0;
                DaumLoginBridgeViewModel daumLoginBridgeViewModel0;
                P p0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        p0 = DaumLoginBridgeViewModel.this.f;
                        daumLoginBridgeViewModel0 = DaumLoginBridgeViewModel.this;
                        daumLoginBridgeRequest0 = this.$request;
                        goto label_25;
                    }
                    case 1: {
                        u0 = (u)this.L$4;
                        object2 = this.L$3;
                        daumLoginBridgeViewModel0 = (DaumLoginBridgeViewModel)this.L$2;
                        daumLoginBridgeRequest0 = (DaumLoginBridgeRequest)this.L$1;
                        p1 = (P)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            alab1:
                while(true) {
                    P p2 = daumLoginBridgeViewModel0.f;
                    do {
                        Object object3 = ((StateFlowImpl)p2).getValue();
                    }
                    while(!((StateFlowImpl)p2).compareAndSet(object3, u.copy$default(((u)object3), null, false, null, 5, null)));
                    while(true) {
                        daumLoginBridgeUiMode$IntegrateAccount0 = DaumLoginStateKt.isLogin(((DaumLoginState)net.daum.mf.login.data.login.a.INSTANCE.getLoginStateFlow().getValue())) ? new ShowLoginInfo(false, 1, null) : new TryLogin(false, 1, null);
                    label_21:
                        daumLoginBridgeUiMode$IntegrateAccount0.put(daumLoginBridgeViewModel0.e);
                        if(((StateFlowImpl)p1).compareAndSet(object2, u.copy$default(u0, daumLoginBridgeUiMode$IntegrateAccount0, false, null, 6, null))) {
                            return L.INSTANCE;
                        }
                        p0 = (StateFlowImpl)p1;
                    label_25:
                        p1 = (StateFlowImpl)p0;
                        object2 = ((StateFlowImpl)p1).getValue();
                        u0 = (u)object2;
                        if(!A.areEqual(daumLoginBridgeRequest0, Login.INSTANCE)) {
                            break alab1;
                        }
                        if(!DaumLoginRepository.INSTANCE.refreshLogin()) {
                            continue;
                        }
                        P p3 = daumLoginBridgeViewModel0.f;
                        do {
                            Object object4 = ((StateFlowImpl)p3).getValue();
                        }
                        while(!((StateFlowImpl)p3).compareAndSet(object4, u.copy$default(((u)object4), null, true, null, 5, null)));
                        this.L$0 = p1;
                        this.L$1 = daumLoginBridgeRequest0;
                        this.L$2 = daumLoginBridgeViewModel0;
                        this.L$3 = object2;
                        this.L$4 = u0;
                        this.label = 1;
                        if(DaumLoginSdk.INSTANCE.awaitLoginResult(this) != object1) {
                            break;
                        }
                        return object1;
                    }
                }
                if(A.areEqual(daumLoginBridgeRequest0, Integration.INSTANCE)) {
                    daumLoginBridgeUiMode$IntegrateAccount0 = new IntegrateAccount(false, 1, null);
                    goto label_21;
                }
                if(A.areEqual(daumLoginBridgeRequest0, MailCreation.INSTANCE)) {
                    daumLoginBridgeUiMode$IntegrateAccount0 = new CreateMail(false, 1, null);
                    goto label_21;
                }
                P p4 = daumLoginBridgeViewModel0.f;
                do {
                    Object object5 = ((StateFlowImpl)p4).getValue();
                }
                while(!((StateFlowImpl)p4).compareAndSet(object5, u.copy$default(((u)object5), null, false, net.daum.mf.login.ui.r.INSTANCE, 3, null)));
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public final e0 getUiState() {
        return this.g;
    }

    public final void onFailureLogin(Throwable throwable0) {
        q q0;
        A.checkNotNullParameter(throwable0, "throwable");
        do {
            StateFlowImpl stateFlowImpl0 = (StateFlowImpl)this.f;
            Object object0 = stateFlowImpl0.getValue();
            if(DaumLoginKakaoApi.INSTANCE.isKakaoLoginCanceled(throwable0)) {
                q0 = q.INSTANCE;
            }
            else {
                net.daum.mf.login.data.login.a.INSTANCE.setException(throwable0);
                q0 = net.daum.mf.login.ui.r.INSTANCE;
            }
        }
        while(!stateFlowImpl0.compareAndSet(object0, u.copy$default(((u)object0), null, false, q0, 3, null)));
    }

    public final void performLogin(OAuthToken oAuthToken0) {
        A.checkNotNullParameter(oAuthToken0, "token");
        l.launch$default(E0.getViewModelScope(this), null, null, new p(oAuthToken0, null) {
            final OAuthToken $token;
            int label;

            {
                DaumLoginBridgeViewModel.this = daumLoginBridgeViewModel0;
                this.$token = oAuthToken0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.ui.DaumLoginBridgeViewModel.performLogin.1(DaumLoginBridgeViewModel.this, this.$token, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.ui.DaumLoginBridgeViewModel.performLogin.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object3;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        P p0 = DaumLoginBridgeViewModel.this.f;
                        do {
                            Object object2 = ((StateFlowImpl)p0).getValue();
                        }
                        while(!((StateFlowImpl)p0).compareAndSet(object2, u.copy$default(((u)object2), null, true, null, 5, null)));
                        this.label = 1;
                        object3 = DaumLoginRepository.INSTANCE.login-gIAlu-s(this.$token, this);
                        if(object3 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        object3 = ((Result)object0).unbox-impl();
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                DaumLoginBridgeViewModel daumLoginBridgeViewModel0 = DaumLoginBridgeViewModel.this;
                if(Result.isSuccess-impl(object3)) {
                    DaumLoginResult daumLoginResult0 = (DaumLoginResult)object3;
                    P p1 = daumLoginBridgeViewModel0.f;
                    while(true) {
                        Object object4 = ((StateFlowImpl)p1).getValue();
                        if(((StateFlowImpl)p1).compareAndSet(object4, u.copy$default(((u)object4), null, false, s.INSTANCE, 1, null))) {
                            break;
                        }
                    }
                }
                DaumLoginBridgeViewModel daumLoginBridgeViewModel1 = DaumLoginBridgeViewModel.this;
                if(Result.exceptionOrNull-impl(object3) != null) {
                    P p2 = daumLoginBridgeViewModel1.f;
                    while(true) {
                        Object object5 = ((StateFlowImpl)p2).getValue();
                        if(((StateFlowImpl)p2).compareAndSet(object5, u.copy$default(((u)object5), null, false, net.daum.mf.login.ui.r.INSTANCE, 1, null))) {
                            break;
                        }
                    }
                }
                return L.INSTANCE;
            }
        }, 3, null);
    }
}

