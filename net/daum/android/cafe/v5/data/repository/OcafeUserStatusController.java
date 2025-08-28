package net.daum.android.cafe.v5.data.repository;

import Cc.b;
import O7.i;
import U7.p;
import Yb.c;
import Yb.f;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.h0;
import androidx.lifecycle.y;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlin.n;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl;
import net.daum.android.cafe.feature.login.domain.repository.a;
import net.daum.android.cafe.v5.domain.model.OcafeProfileModel;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.UserStatus.Error;
import net.daum.android.cafe.v5.presentation.model.UserStatus.InProgress;
import net.daum.android.cafe.v5.presentation.model.UserStatus.Init;
import net.daum.android.cafe.v5.presentation.model.UserStatus.LoggedIn;
import net.daum.android.cafe.v5.presentation.model.UserStatus.LoggedInWithProfile;
import net.daum.android.cafe.v5.presentation.model.UserStatus.LoggedOut;
import net.daum.android.cafe.v5.presentation.model.UserStatus;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.NotLogin;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.PublicProfileNotFound;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode;

public final class OcafeUserStatusController implements A, S, T, CafeFlow {
    public static final int $stable = 8;
    public final a a;
    public final b b;
    public final t c;
    public final V d;
    public N0 e;
    public final l f;
    public final r g;
    public final r h;
    public final r i;
    public final r j;
    public final r k;
    public final r l;

    public OcafeUserStatusController(a a0, b b0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "repository");
        kotlin.jvm.internal.A.checkNotNullParameter(b0, "api");
        super();
        this.a = a0;
        this.b = b0;
        this.c = CafeFlow.Companion.stateFlow(Init.INSTANCE);
        this.d = W.CoroutineScope(((JobSupport)o1.SupervisorJob$default(null, 1, null)).plus(j0.getIO()));
        h h0 = ((DaumLoginRepositoryImpl)a0).getLoginStateChangedFlow();
        y y0 = h0.Companion.get().getLifecycle();
        net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.1 ocafeUserStatusController$10 = new p(null) {
            int label;

            {
                OcafeUserStatusController.this = ocafeUserStatusController0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.1(OcafeUserStatusController.this, d0);
            }

            public final Object invoke(c c0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((c)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OcafeUserStatusController.this.fetchOcafeUserState(this) == object1 ? object1 : L.INSTANCE;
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
        FlowKt.launchWithLifecycle(h0, y0, Lifecycle.State.CREATED, ocafeUserStatusController$10);
        this.f = n.lazy(new O(this, 0));
        this.g = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.h = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.i = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.j = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.k = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.l = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public final void a(x x0) {
        if(x0.isShowAlertForLoggedIn()) {
            int v = Z0.OcafeCreateProfileActivity_create_profile;
            this.tryEmit(this.getShowProfileAlertMessageEvent(), new I(Z0.ocafe_error_message_for_create_public_profile_guide, new P(this, x0, 1), new O(this, 2), v, 0, 16, null));
            return;
        }
        this.tryEmit(this.getGoToCreateProfileEvent(), x0);
    }

    public static final Object access$awaitUserStatus(OcafeUserStatusController ocafeUserStatusController0, d d0) {
        return j.first(ocafeUserStatusController0.getUserStatusFlow(), new OcafeUserStatusController.awaitUserStatus.2(null), d0);
    }

    public final void b(x x0) {
        this.tryEmit(this.getShowProfileAlertMessageEvent(), new I(Z0.ocafe_error_message_for_login_first, new P(this, x0, 0), new O(this, 1), 0, 0, 24, null));
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public void checkPublicProfile(x x0, U7.l l0) {
        kotlin.jvm.internal.A.checkNotNullParameter(x0, "param");
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "doOnCompletedWithProfile");
        this.postUserStatusEvent(x.copy$default(x0, false, null, l0, null, 11, null));
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(r r0, Object object0, d d0) {
        return CafeFlow.super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(t t0, Object object0, d d0) {
        return CafeFlow.super.emit(t0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public Object fetchOcafeUserState(d d0) {
        net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.fetchOcafeUserState.1 ocafeUserStatusController$fetchOcafeUserState$10;
        if(d0 instanceof net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.fetchOcafeUserState.1) {
            ocafeUserStatusController$fetchOcafeUserState$10 = (net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.fetchOcafeUserState.1)d0;
            int v = ocafeUserStatusController$fetchOcafeUserState$10.label;
            if((v & 0x80000000) == 0) {
                ocafeUserStatusController$fetchOcafeUserState$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        OcafeUserStatusController.this = ocafeUserStatusController0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OcafeUserStatusController.this.fetchOcafeUserState(this);
                    }
                };
            }
            else {
                ocafeUserStatusController$fetchOcafeUserState$10.label = v ^ 0x80000000;
            }
        }
        else {
            ocafeUserStatusController$fetchOcafeUserState$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    OcafeUserStatusController.this = ocafeUserStatusController0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OcafeUserStatusController.this.fetchOcafeUserState(this);
                }
            };
        }
        Object object0 = ocafeUserStatusController$fetchOcafeUserState$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(ocafeUserStatusController$fetchOcafeUserState$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                N0 n00 = this.e;
                if(n00 != null) {
                    ocafeUserStatusController$fetchOcafeUserState$10.label = 1;
                    if(n00.join(ocafeUserStatusController$fetchOcafeUserState$10) == object1) {
                        return object1;
                    }
                }
                break;
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.fetchOcafeUserState.2 ocafeUserStatusController$fetchOcafeUserState$20 = new p(null) {
            int I$0;
            private Object L$0;
            Object L$1;
            int label;

            {
                OcafeUserStatusController.this = ocafeUserStatusController0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.fetchOcafeUserState.2(OcafeUserStatusController.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.fetchOcafeUserState.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object2;
                V v0 = (V)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        InProgress userStatus$InProgress0 = new InProgress(((UserStatus)OcafeUserStatusController.this.invoke(OcafeUserStatusController.this.getUserStatusFlow())).getPublicProfile());
                        this.L$0 = v0;
                        this.label = 1;
                        if(OcafeUserStatusController.this.emit(OcafeUserStatusController.this.getUserStatusFlow(), userStatus$InProgress0, this) == object1) {
                            return object1;
                        }
                        goto label_11;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                    label_11:
                        this.L$0 = v0;
                        this.label = 2;
                        object0 = ((DaumLoginRepositoryImpl)OcafeUserStatusController.this.getRepository()).awaitLoginState(this);
                        if(object0 == object1) {
                            return object1;
                        }
                        goto label_17;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                    label_17:
                        if(((f)object0).isLogin()) {
                            try {
                                h h0 = OcafeUserStatusController.this.getApi().getOcafePublicProfile();
                                h h1 = OcafeUserStatusController.this.toModel(h0);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.I$0 = 0;
                                this.label = 4;
                                object0 = j.firstOrNull(h1, this);
                                if(object0 == object1) {
                                    return object1;
                                }
                                goto label_33;
                            }
                            catch(Throwable throwable0) {
                                goto label_36;
                            }
                        }
                        else {
                            this.L$0 = null;
                            this.label = 3;
                            if(OcafeUserStatusController.this.emit(OcafeUserStatusController.this.getUserStatusFlow(), LoggedOut.INSTANCE, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 3: {
                        break;
                    }
                    case 4: {
                        V v1 = (V)this.L$1;
                        try {
                            kotlin.r.throwOnFailure(object0);
                        label_33:
                            object2 = Result.constructor-impl(((OcafeProfileModel)object0));
                        }
                        catch(Throwable throwable0) {
                        label_36:
                            object2 = Result.constructor-impl(kotlin.r.createFailure(throwable0));
                        }
                        if(Result.isFailure-impl(object2)) {
                            object2 = null;
                        }
                        if(((OcafeProfileModel)object2) == null) {
                            this.L$0 = null;
                            this.L$1 = i.nullOutSpilledVariable(((OcafeProfileModel)object2));
                            this.label = 6;
                            if(OcafeUserStatusController.this.emit(OcafeUserStatusController.this.getUserStatusFlow(), LoggedIn.INSTANCE, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            LoggedInWithProfile userStatus$LoggedInWithProfile0 = new LoggedInWithProfile(OcafeProfile.Companion.from(((OcafeProfileModel)object2)));
                            this.L$0 = null;
                            this.L$1 = i.nullOutSpilledVariable(((OcafeProfileModel)object2));
                            this.label = 5;
                            if(OcafeUserStatusController.this.emit(OcafeUserStatusController.this.getUserStatusFlow(), userStatus$LoggedInWithProfile0, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 5: 
                    case 6: {
                        OcafeProfileModel ocafeProfileModel0 = (OcafeProfileModel)this.L$1;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                kotlin.r.throwOnFailure(object0);
                return L.INSTANCE;
            }
        };
        this.e = kotlinx.coroutines.l.launch$default(this.d, null, null, ocafeUserStatusController$fetchOcafeUserState$20, 3, null);
        return L.INSTANCE;
    }

    public final b getApi() {
        return this.b;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.S
    public U getGoToCreateProfileCancelEvent() {
        return this.getGoToCreateProfileCancelEvent();
    }

    public r getGoToCreateProfileCancelEvent() {
        return this.k;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.S
    public U getGoToCreateProfileEvent() {
        return this.getGoToCreateProfileEvent();
    }

    public r getGoToCreateProfileEvent() {
        return this.l;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.S
    public U getGoToLoginCancelEvent() {
        return this.getGoToLoginCancelEvent();
    }

    public r getGoToLoginCancelEvent() {
        return this.j;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.S
    public U getGoToLoginEvent() {
        return this.getGoToLoginEvent();
    }

    public r getGoToLoginEvent() {
        return this.i;
    }

    public final a getRepository() {
        return this.a;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public e0 getRepresentProfileFlow() {
        return (e0)this.f.getValue();
    }

    @Override  // net.daum.android.cafe.v5.data.repository.S
    public U getShowProfileAlertMessageEvent() {
        return this.getShowProfileAlertMessageEvent();
    }

    public r getShowProfileAlertMessageEvent() {
        return this.g;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.S
    public U getShowProfileToastMessageIdEvent() {
        return this.getShowProfileToastMessageIdEvent();
    }

    public r getShowProfileToastMessageIdEvent() {
        return this.h;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public t getUserStatusFlow() {
        return this.c;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public boolean handleAuthError(Api ocafeError$Api0) {
        kotlin.jvm.internal.A.checkNotNullParameter(ocafeError$Api0, "ocafeError");
        OcafeErrorCode ocafeErrorCode0 = ocafeError$Api0.getErrorCode();
        if(kotlin.jvm.internal.A.areEqual(ocafeErrorCode0, NotLogin.INSTANCE)) {
            this.b(new x(false, null, null, null, 15, null));
            return true;
        }
        if(kotlin.jvm.internal.A.areEqual(ocafeErrorCode0, PublicProfileNotFound.INSTANCE)) {
            this.a(new x(false, null, null, null, 15, null));
            return true;
        }
        return false;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public Object hasNotProfile(d d0) {
        net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.hasNotProfile.1 ocafeUserStatusController$hasNotProfile$10;
        if(d0 instanceof net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.hasNotProfile.1) {
            ocafeUserStatusController$hasNotProfile$10 = (net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.hasNotProfile.1)d0;
            int v = ocafeUserStatusController$hasNotProfile$10.label;
            if((v & 0x80000000) == 0) {
                ocafeUserStatusController$hasNotProfile$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        OcafeUserStatusController.this = ocafeUserStatusController0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OcafeUserStatusController.this.hasNotProfile(this);
                    }
                };
            }
            else {
                ocafeUserStatusController$hasNotProfile$10.label = v ^ 0x80000000;
            }
        }
        else {
            ocafeUserStatusController$hasNotProfile$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    OcafeUserStatusController.this = ocafeUserStatusController0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OcafeUserStatusController.this.hasNotProfile(this);
                }
            };
        }
        Object object0 = ocafeUserStatusController$hasNotProfile$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(ocafeUserStatusController$hasNotProfile$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                ocafeUserStatusController$hasNotProfile$10.label = 1;
                return j.first(this.getUserStatusFlow(), new OcafeUserStatusController.awaitUserStatus.2(null), ocafeUserStatusController$hasNotProfile$10) == object1 ? object1 : O7.a.boxBoolean(((UserStatus)this.invoke(this.getUserStatusFlow())).hasNoPublicProfile());
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
                return O7.a.boxBoolean(((UserStatus)this.invoke(this.getUserStatusFlow())).hasNoPublicProfile());
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object invoke(t t0) {
        return CafeFlow.super.invoke(t0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValue(r r0) {
        return CafeFlow.super.lastValue(r0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValueOrNull(r r0) {
        return CafeFlow.super.lastValueOrNull(r0);
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public void postUserStatusEvent(x x0) {
        kotlin.jvm.internal.A.checkNotNullParameter(x0, "param");
        net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.postUserStatusEvent.1 ocafeUserStatusController$postUserStatusEvent$10 = new p(x0, null) {
            final x $param;
            Object L$0;
            int label;

            {
                OcafeUserStatusController.this = ocafeUserStatusController0;
                this.$param = x0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.postUserStatusEvent.1(OcafeUserStatusController.this, this.$param, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.postUserStatusEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = OcafeUserStatusController.access$awaitUserStatus(OcafeUserStatusController.this, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        UserStatus userStatus0 = (UserStatus)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                L l0 = null;
                if(((UserStatus)object0) instanceof Error) {
                    U7.a a0 = this.$param.getDoOnError();
                    if(a0 != null) {
                        a0.invoke();
                        l0 = L.INSTANCE;
                    }
                    OcafeUserStatusController ocafeUserStatusController0 = OcafeUserStatusController.this;
                    if(l0 == null) {
                        ocafeUserStatusController0.tryEmit(ocafeUserStatusController0.getShowProfileToastMessageIdEvent(), O7.a.boxInt(Z0.error_toast_bad_network));
                        return L.INSTANCE;
                    }
                }
                else {
                    if(((UserStatus)object0) instanceof LoggedOut) {
                        OcafeUserStatusController.this.b(this.$param);
                        return L.INSTANCE;
                    }
                    if(((UserStatus)object0) instanceof LoggedIn) {
                        OcafeUserStatusController.this.a(this.$param);
                        return L.INSTANCE;
                    }
                    if(((UserStatus)object0) instanceof LoggedInWithProfile) {
                        net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.postUserStatusEvent.1.2 ocafeUserStatusController$postUserStatusEvent$1$20 = new p(((UserStatus)object0), null) {
                            final x $param;
                            final UserStatus $userStatus;
                            int label;

                            {
                                this.$param = x0;
                                this.$userStatus = userStatus0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.postUserStatusEvent.1.2(this.$param, this.$userStatus, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.postUserStatusEvent.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                this.$param.getDoOnCompletedWithProfile().invoke(((LoggedInWithProfile)this.$userStatus).getPublicProfile());
                                return L.INSTANCE;
                            }
                        };
                        this.L$0 = i.nullOutSpilledVariable(((UserStatus)object0));
                        this.label = 2;
                        if(kotlinx.coroutines.j.withContext(j0.getMain(), ocafeUserStatusController$postUserStatusEvent$1$20, this) == object1) {
                            return object1;
                        }
                    }
                }
                return L.INSTANCE;
            }
        };
        kotlinx.coroutines.l.launch$default(this.d, null, null, ocafeUserStatusController$postUserStatusEvent$10, 3, null);
    }

    @Override  // net.daum.android.cafe.v5.data.repository.T
    public void requestPublicProfile(U7.l l0) {
        net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.requestPublicProfile.1 ocafeUserStatusController$requestPublicProfile$10 = new p(l0, null) {
            final U7.l $doIfNeedProfile;
            Object L$0;
            int label;

            {
                OcafeUserStatusController.this = ocafeUserStatusController0;
                this.$doIfNeedProfile = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.requestPublicProfile.1(OcafeUserStatusController.this, this.$doIfNeedProfile, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.OcafeUserStatusController.requestPublicProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(OcafeUserStatusController.this.fetchOcafeUserState(this) == object1) {
                            return object1;
                        }
                        goto label_8;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                    label_8:
                        this.label = 2;
                        object0 = OcafeUserStatusController.this.hasNotProfile(this);
                        if(object0 == object1) {
                            return object1;
                        }
                        goto label_13;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                    label_13:
                        if(((Boolean)object0).booleanValue()) {
                            U7.l l0 = this.$doIfNeedProfile;
                            if(l0 != null) {
                                this.L$0 = l0;
                                this.label = 3;
                                Object object2 = OcafeUserStatusController.access$awaitUserStatus(OcafeUserStatusController.this, this);
                                if(object2 == object1) {
                                    return object1;
                                }
                                l0.invoke(object2);
                                return L.INSTANCE;
                            }
                        }
                        break;
                    }
                    case 3: {
                        U7.l l1 = (U7.l)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        l1.invoke(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        };
        kotlinx.coroutines.l.launch$default(this.d, null, null, ocafeUserStatusController$requestPublicProfile$10, 3, null);
    }

    @Override  // net.daum.android.cafe.v5.data.repository.A
    public h toListModel(h h0) {
        return A.super.toListModel(h0);
    }

    @Override  // net.daum.android.cafe.v5.data.repository.A
    public h toModel(h h0) {
        return A.super.toModel(h0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(r r0, Object object0) {
        return CafeFlow.super.tryEmit(r0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(t t0, Object object0) {
        return CafeFlow.super.tryEmit(t0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object update(e0 e00, p p0, d d0) {
        return CafeFlow.super.update(e00, p0, d0);
    }
}

