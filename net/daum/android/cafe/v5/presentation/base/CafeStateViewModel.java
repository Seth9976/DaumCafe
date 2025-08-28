package net.daum.android.cafe.v5.presentation.base;

import O7.i;
import U7.p;
import U7.q;
import androidx.lifecycle.D0;
import androidx.lifecycle.E0;
import androidx.lifecycle.r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.N;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.activity.select.fragment.adapter.type.a;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.ErrorHandleParam;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.CannotActionByAdminDeletedProfile;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;

public class CafeStateViewModel extends D0 implements CafeFlow, CafeStateStoreFlow, Q {
    public static final int $stable = 8;
    public final ArrayList e;
    public final V f;
    public final l g;
    public final AtomicBoolean h;
    public final r i;
    public final t j;
    public final r k;
    public final r l;
    public final r m;
    public final r n;
    public final r o;
    public final r p;
    public final r q;

    public CafeStateViewModel() {
        this(null, 1, null);
    }

    public CafeStateViewModel(s s0) {
        super();
        ArrayList arrayList0 = new ArrayList();
        this.e = arrayList0;
        K k0 = new K(N.Key, this);
        this.f = W.CoroutineScope(E0.getViewModelScope(this).getCoroutineContext().plus(k0));
        this.g = n.lazy(new a(3, s0, this));
        net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.1 cafeStateViewModel$10 = new p(null) {
            Object L$0;
            int label;

            {
                CafeStateViewModel.this = cafeStateViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.1(CafeStateViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.1)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Api ocafeError$Api0 = (Api)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return ocafeError$Api0.getErrorCode() instanceof CannotActionByAdminDeletedProfile ? O7.a.boxBoolean(CafeStateViewModel.access$showAlertForAdminDeletedProfile(CafeStateViewModel.this, ((CannotActionByAdminDeletedProfile)ocafeError$Api0.getErrorCode()))) : O7.a.boxBoolean(false);
            }
        };
        A.checkNotNullParameter(cafeStateViewModel$10, "errorHandler");
        arrayList0.add(cafeStateViewModel$10);
        this.h = new AtomicBoolean();
        this.i = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.j = CafeFlow.Companion.stateFlow(Boolean.FALSE);
        this.k = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.l = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.m = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.n = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.o = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.p = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.q = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public CafeStateViewModel(s s0, int v, kotlin.jvm.internal.s s1) {
        if((v & 1) != 0) {
            s0 = null;
        }
        this(s0);
    }

    public static Object a(CafeStateViewModel cafeStateViewModel0, Api ocafeError$Api0, ErrorHandleParam errorHandleParam0, d d0) {
        int v1;
        Api ocafeError$Api2;
        ErrorHandleParam errorHandleParam2;
        CafeStateViewModel.handleCommonError.1 cafeStateViewModel$handleCommonError$11;
        Iterator iterator0;
        CafeStateViewModel.handleCommonError.1 cafeStateViewModel$handleCommonError$10;
        if(d0 instanceof CafeStateViewModel.handleCommonError.1) {
            cafeStateViewModel$handleCommonError$10 = (CafeStateViewModel.handleCommonError.1)d0;
            int v = cafeStateViewModel$handleCommonError$10.label;
            if((v & 0x80000000) == 0) {
                cafeStateViewModel$handleCommonError$10 = new CafeStateViewModel.handleCommonError.1(cafeStateViewModel0, d0);
            }
            else {
                cafeStateViewModel$handleCommonError$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeStateViewModel$handleCommonError$10 = new CafeStateViewModel.handleCommonError.1(cafeStateViewModel0, d0);
        }
        Object object0 = cafeStateViewModel$handleCommonError$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        boolean z = false;
    alab1:
        switch(cafeStateViewModel$handleCommonError$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                ArrayList arrayList0 = cafeStateViewModel0.e;
                if(arrayList0 == null || !arrayList0.isEmpty()) {
                    iterator0 = arrayList0.iterator();
                    cafeStateViewModel$handleCommonError$11 = cafeStateViewModel$handleCommonError$10;
                    errorHandleParam2 = errorHandleParam0;
                    ocafeError$Api2 = ocafeError$Api0;
                    v1 = 0;
                    goto label_50;
                }
                break;
            }
            case 1: {
                int v2 = cafeStateViewModel$handleCommonError$10.I$0;
                p p0 = (p)cafeStateViewModel$handleCommonError$10.L$6;
                Iterator iterator1 = (Iterator)cafeStateViewModel$handleCommonError$10.L$4;
                Iterable iterable0 = (Iterable)cafeStateViewModel$handleCommonError$10.L$3;
                ErrorHandleParam errorHandleParam3 = (ErrorHandleParam)cafeStateViewModel$handleCommonError$10.L$2;
                Api ocafeError$Api3 = (Api)cafeStateViewModel$handleCommonError$10.L$1;
                CafeStateViewModel cafeStateViewModel2 = (CafeStateViewModel)cafeStateViewModel$handleCommonError$10.L$0;
                kotlin.r.throwOnFailure(object0);
                Iterator iterator2 = iterator1;
                v1 = v2;
                cafeStateViewModel0 = cafeStateViewModel2;
                CafeStateViewModel.handleCommonError.1 cafeStateViewModel$handleCommonError$12 = cafeStateViewModel$handleCommonError$10;
                ocafeError$Api2 = ocafeError$Api3;
                while(true) {
                    if(((Boolean)object0).booleanValue()) {
                        ocafeError$Api0 = ocafeError$Api2;
                        errorHandleParam0 = errorHandleParam3;
                        z = true;
                        cafeStateViewModel$handleCommonError$10 = cafeStateViewModel$handleCommonError$12;
                        break alab1;
                    }
                    errorHandleParam2 = errorHandleParam3;
                    iterator0 = iterator2;
                    cafeStateViewModel$handleCommonError$11 = cafeStateViewModel$handleCommonError$12;
                label_50:
                    if(iterator0.hasNext()) {
                        Object object2 = iterator0.next();
                        cafeStateViewModel$handleCommonError$11.L$0 = cafeStateViewModel0;
                        cafeStateViewModel$handleCommonError$11.L$1 = ocafeError$Api2;
                        cafeStateViewModel$handleCommonError$11.L$2 = errorHandleParam2;
                        cafeStateViewModel$handleCommonError$11.L$3 = null;
                        cafeStateViewModel$handleCommonError$11.L$4 = iterator0;
                        cafeStateViewModel$handleCommonError$11.L$5 = null;
                        cafeStateViewModel$handleCommonError$11.L$6 = i.nullOutSpilledVariable(((p)object2));
                        cafeStateViewModel$handleCommonError$11.I$0 = v1;
                        cafeStateViewModel$handleCommonError$11.I$1 = 0;
                        cafeStateViewModel$handleCommonError$11.label = 1;
                        Object object3 = ((p)object2).invoke(ocafeError$Api2, cafeStateViewModel$handleCommonError$11);
                        if(object3 == object1) {
                            return object1;
                        }
                        iterator2 = iterator0;
                        errorHandleParam3 = errorHandleParam2;
                        object0 = object3;
                        cafeStateViewModel$handleCommonError$12 = cafeStateViewModel$handleCommonError$11;
                        continue;
                    }
                    ocafeError$Api0 = ocafeError$Api2;
                    errorHandleParam0 = errorHandleParam2;
                    cafeStateViewModel$handleCommonError$10 = cafeStateViewModel$handleCommonError$11;
                    break alab1;
                }
            }
            case 2: {
                ErrorHandleParam errorHandleParam1 = (ErrorHandleParam)cafeStateViewModel$handleCommonError$10.L$2;
                Api ocafeError$Api1 = (Api)cafeStateViewModel$handleCommonError$10.L$1;
                CafeStateViewModel cafeStateViewModel1 = (CafeStateViewModel)cafeStateViewModel$handleCommonError$10.L$0;
                kotlin.r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(z) {
            return O7.a.boxBoolean(true);
        }
        cafeStateViewModel$handleCommonError$10.L$0 = null;
        cafeStateViewModel$handleCommonError$10.L$1 = null;
        cafeStateViewModel$handleCommonError$10.L$2 = null;
        cafeStateViewModel$handleCommonError$10.L$3 = null;
        cafeStateViewModel$handleCommonError$10.L$4 = null;
        cafeStateViewModel$handleCommonError$10.L$5 = null;
        cafeStateViewModel$handleCommonError$10.L$6 = null;
        cafeStateViewModel$handleCommonError$10.label = 2;
        object0 = cafeStateViewModel0.super.handleCommonError(ocafeError$Api0, errorHandleParam0, cafeStateViewModel$handleCommonError$10);
        return object0 == object1 ? object1 : object0;
    }

    public static final boolean access$showAlertForAdminDeletedProfile(CafeStateViewModel cafeStateViewModel0, CannotActionByAdminDeletedProfile ocafeErrorCode$CannotActionByAdminDeletedProfile0) {
        cafeStateViewModel0.getClass();
        if(ocafeErrorCode$CannotActionByAdminDeletedProfile0.getProfile() == null) {
            return false;
        }
        OcafeProfile ocafeProfile0 = OcafeProfile.Companion.from(ocafeErrorCode$CannotActionByAdminDeletedProfile0.getProfile());
        cafeStateViewModel0.tryEmit(cafeStateViewModel0.getShowAlertMessageEvent(), new E(new Api(ocafeErrorCode$CannotActionByAdminDeletedProfile0, null, null, 6, null), new F(new a(4, cafeStateViewModel0, ocafeProfile0)), I.INSTANCE, false, 0, 0, 56, null));
        return true;
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Api apiErrorOrNull(Error cafeAsyncState$Error0) {
        return super.apiErrorOrNull(cafeAsyncState$Error0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h applyCommonErrorHandling(h h0, ErrorHandleParam errorHandleParam0) {
        return super.applyCommonErrorHandling(h0, errorHandleParam0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public Object collectAndSetState(h h0, U7.l l0, d d0) {
        return CafeStateStoreFlow.super.collectAndSetState(h0, l0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public Object collectAndSetState(h h0, d d0) {
        return CafeStateStoreFlow.super.collectAndSetState(h0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public Object collectAndSetState(h h0, PagingLoadType pagingLoadType0, U7.l l0, d d0) {
        return CafeStateStoreFlow.super.collectAndSetState(h0, pagingLoadType0, l0, d0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object collectWithState(h h0, ErrorHandleParam errorHandleParam0, p p0, d d0) {
        return super.collectWithState(h0, errorHandleParam0, p0, d0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object collectWithState(h h0, ErrorHandleParam errorHandleParam0, d d0) {
        return super.collectWithState(h0, errorHandleParam0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow, net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public Object emit(r r0, Object object0, d d0) {
        return CafeFlow.super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow, net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public Object emit(t t0, Object object0, d d0) {
        return CafeFlow.super.emit(t0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.Q
    public r getFinishActivityEvent() {
        return this.o;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.Q
    public r getGoToEditProfileEvent() {
        return this.q;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.Q
    public r getOnBackPressEvent() {
        return this.p;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.Q
    public r getOpenBrowserEvent() {
        return this.n;
    }

    public final V getScope() {
        return this.f;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.Q, net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public r getShowAlertMessageEvent() {
        return this.i;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.Q, net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public t getShowLoadingDialog() {
        return this.j;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.Q
    public r getShowToastMessageEvent() {
        return this.m;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.Q
    public r getShowToastMessageIdEvent() {
        return this.l;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.Q, net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public r getShowToastWithCodeEvent() {
        return this.k;
    }

    public final r getStateFlow$app_prodRelease() {
        return this.getStateStore().getStateFlow$app_prodRelease();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public CafeStateStore getStateStore() {
        return (CafeStateStore)this.g.getValue();
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object handleCommonError(Api ocafeError$Api0, ErrorHandleParam errorHandleParam0, d d0) {
        return CafeStateViewModel.a(this, ocafeError$Api0, errorHandleParam0, d0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h ignoreCommonError(h h0) {
        return super.ignoreCommonError(h0);
    }

    public final void init(U7.a a0) {
        A.checkNotNullParameter(a0, "onInit");
        if(this.h.compareAndSet(false, true)) {
            a0.invoke();
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow, net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public Object invoke(t t0) {
        return CafeFlow.super.invoke(t0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow, net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public Object lastValue(r r0) {
        return CafeFlow.super.lastValue(r0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow, net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public Object lastValueOrNull(r r0) {
        return CafeFlow.super.lastValueOrNull(r0);
    }

    public final N0 launch(m m0, p p0) {
        A.checkNotNullParameter(m0, "context");
        A.checkNotNullParameter(p0, "block");
        return kotlinx.coroutines.l.launch$default(this.f, m0, null, p0, 2, null);
    }

    public static N0 launch$default(CafeStateViewModel cafeStateViewModel0, m m0, p p0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launch");
        }
        if((v & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        return cafeStateViewModel0.launch(m0, p0);
    }

    public final N0 launchInScopeWithState(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchInScopeWithState.2 cafeStateViewModel$launchInScopeWithState$20 = new p(h0, null) {
            final h $this_launchInScopeWithState;
            int label;

            {
                CafeStateViewModel.this = cafeStateViewModel0;
                this.$this_launchInScopeWithState = h0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchInScopeWithState.2(CafeStateViewModel.this, this.$this_launchInScopeWithState, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchInScopeWithState.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return CafeStateViewModel.this.collectAndSetState(this.$this_launchInScopeWithState, this) == object1 ? object1 : L.INSTANCE;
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
        return kotlinx.coroutines.l.launch$default(this.f, null, null, cafeStateViewModel$launchInScopeWithState$20, 3, null);
    }

    public final N0 launchInScopeWithState(h h0, U7.l l0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(l0, "listItems");
        net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchInScopeWithState.4 cafeStateViewModel$launchInScopeWithState$40 = new p(h0, l0, null) {
            final U7.l $listItems;
            final h $this_launchInScopeWithState;
            int label;

            {
                CafeStateViewModel.this = cafeStateViewModel0;
                this.$this_launchInScopeWithState = h0;
                this.$listItems = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchInScopeWithState.4(CafeStateViewModel.this, this.$this_launchInScopeWithState, this.$listItems, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchInScopeWithState.4)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return CafeStateViewModel.this.collectAndSetState(this.$this_launchInScopeWithState, this.$listItems, this) == object1 ? object1 : L.INSTANCE;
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
        return kotlinx.coroutines.l.launch$default(this.f, null, null, cafeStateViewModel$launchInScopeWithState$40, 3, null);
    }

    public final N0 launchInScopeWithState(h h0, ErrorHandleParam errorHandleParam0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(errorHandleParam0, "errorHandleParam");
        net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchInScopeWithState.1 cafeStateViewModel$launchInScopeWithState$10 = new p(h0, errorHandleParam0, null) {
            final ErrorHandleParam $errorHandleParam;
            final h $this_launchInScopeWithState;
            int label;

            {
                CafeStateViewModel.this = cafeStateViewModel0;
                this.$this_launchInScopeWithState = h0;
                this.$errorHandleParam = errorHandleParam0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchInScopeWithState.1(CafeStateViewModel.this, this.$this_launchInScopeWithState, this.$errorHandleParam, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchInScopeWithState.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return CafeStateViewModel.this.collectWithState(this.$this_launchInScopeWithState, this.$errorHandleParam, this) == object1 ? object1 : L.INSTANCE;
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
        return kotlinx.coroutines.l.launch$default(this.f, null, null, cafeStateViewModel$launchInScopeWithState$10, 3, null);
    }

    public final N0 launchInScopeWithState(h h0, PagingLoadType pagingLoadType0, U7.l l0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(pagingLoadType0, "pagingLoadType");
        A.checkNotNullParameter(l0, "pagingItems");
        net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchInScopeWithState.3 cafeStateViewModel$launchInScopeWithState$30 = new p(h0, pagingLoadType0, l0, null) {
            final U7.l $pagingItems;
            final PagingLoadType $pagingLoadType;
            final h $this_launchInScopeWithState;
            int label;

            {
                CafeStateViewModel.this = cafeStateViewModel0;
                this.$this_launchInScopeWithState = h0;
                this.$pagingLoadType = pagingLoadType0;
                this.$pagingItems = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchInScopeWithState.3(CafeStateViewModel.this, this.$this_launchInScopeWithState, this.$pagingLoadType, this.$pagingItems, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchInScopeWithState.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return CafeStateViewModel.this.collectAndSetState(this.$this_launchInScopeWithState, this.$pagingLoadType, this.$pagingItems, this) == object1 ? object1 : L.INSTANCE;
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
        return kotlinx.coroutines.l.launch$default(this.f, null, null, cafeStateViewModel$launchInScopeWithState$30, 3, null);
    }

    public static N0 launchInScopeWithState$default(CafeStateViewModel cafeStateViewModel0, h h0, ErrorHandleParam errorHandleParam0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchInScopeWithState");
        }
        if((v & 1) != 0) {
            errorHandleParam0 = new ErrorHandleParam(null, null, false, 7, null);
        }
        return cafeStateViewModel0.launchInScopeWithState(h0, errorHandleParam0);
    }

    public final void launchWithState(m m0, q q0) {
        A.checkNotNullParameter(m0, "context");
        A.checkNotNullParameter(q0, "block");
        this.withState(new D(this, 0, m0, q0));

        @O7.d(c = "net.daum.android.cafe.v5.presentation.base.CafeStateViewModel$launchWithState$1$1", f = "CafeStateViewModel.kt", i = {0}, l = {0x7F}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchWithState.1.1 extends SuspendLambda implements p {
            final q $block;
            final s $state;
            private Object L$0;
            int label;

            public net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchWithState.1.1(q q0, s s0, d d0) {
                this.$block = q0;
                this.$state = s0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchWithState.1.1(this.$block, this.$state, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.launchWithState.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                V v0 = (V)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.L$0 = null;
                        this.label = 1;
                        return this.$block.invoke(v0, this.$state, this) == object1 ? object1 : L.INSTANCE;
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
        }

    }

    public static void launchWithState$default(CafeStateViewModel cafeStateViewModel0, m m0, q q0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchWithState");
        }
        if((v & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        cafeStateViewModel0.launchWithState(m0, q0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h mapData(h h0, p p0) {
        return super.mapData(h0, p0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public h mapIfError(h h0, q q0) {
        return CafeStateStoreFlow.super.mapIfError(h0, q0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public h mapIfLoading(h h0, p p0) {
        return CafeStateStoreFlow.super.mapIfLoading(h0, p0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public h mapIfSuccess(h h0, q q0) {
        return CafeStateStoreFlow.super.mapIfSuccess(h0, q0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public h mapOnEach(h h0, q q0) {
        return CafeStateStoreFlow.super.mapOnEach(h0, q0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public h mapOnFinally(h h0, U7.l l0) {
        return CafeStateStoreFlow.super.mapOnFinally(h0, l0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h mapToErrorIfSuccess(h h0, U7.l l0, U7.l l1) {
        return super.mapToErrorIfSuccess(h0, l0, l1);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h onError(h h0, p p0) {
        return super.onError(h0, p0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h onStart(h h0, U7.l l0) {
        return super.onStart(h0, l0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h onSuccess(h h0, p p0) {
        return super.onSuccess(h0, p0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.Q
    public void postBackPressEvent() {
        this.tryEmit(this.getOnBackPressEvent(), L.INSTANCE);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.Q
    public void postFinishActivityEvent() {
        this.tryEmit(this.getFinishActivityEvent(), L.INSTANCE);
    }

    public final Object requireGet(r0 r00, String s) {
        A.checkNotNullParameter(r00, "<this>");
        A.checkNotNullParameter(s, "key");
        Object object0 = r00.get(s);
        A.checkNotNull(object0);
        return object0;
    }

    public final void setEvent(g g0) {
        A.checkNotNullParameter(g0, "event");
        this.getStateStore().setEvent(g0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public void setState(U7.l l0) {
        CafeStateStoreFlow.super.setState(l0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h showLoading(h h0) {
        return super.showLoading(h0);
    }

    public final Object showLoadingWith(long v, U7.l l0, d d0) {
        Object object0 = W.coroutineScope(new p(this, l0, null) {
            final U7.l $action;
            final long $delayMillis;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$delayMillis = v;
                CafeStateViewModel.this = cafeStateViewModel0;
                this.$action = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.showLoadingWith.2(this.$delayMillis, CafeStateViewModel.this, this.$action, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.showLoadingWith.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Throwable throwable2;
                b0 b00;
                V v0 = (V)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        long v1 = this.$delayMillis;
                        if(v1 > 0L) {
                            b00 = kotlinx.coroutines.l.async$default(v0, null, null, new p(CafeStateViewModel.this, null) {
                                final long $delayMillis;
                                int label;

                                {
                                    this.$delayMillis = v;
                                    CafeStateViewModel.this = cafeStateViewModel0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.showLoadingWith.2.1(this.$delayMillis, CafeStateViewModel.this, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((net.daum.android.cafe.v5.presentation.base.CafeStateViewModel.showLoadingWith.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            kotlin.r.throwOnFailure(object0);
                                            this.label = 1;
                                            return DelayKt.delay(this.$delayMillis, this) == object1 ? object1 : O7.a.boxBoolean(CafeStateViewModel.this.tryEmit(CafeStateViewModel.this.getShowLoadingDialog(), O7.a.boxBoolean(true)));
                                        }
                                        case 1: {
                                            kotlin.r.throwOnFailure(object0);
                                            return O7.a.boxBoolean(CafeStateViewModel.this.tryEmit(CafeStateViewModel.this.getShowLoadingDialog(), O7.a.boxBoolean(true)));
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                }
                            }, 3, null);
                        }
                        else {
                            CafeStateViewModel.this.tryEmit(CafeStateViewModel.this.getShowLoadingDialog(), O7.a.boxBoolean(true));
                            b00 = null;
                        }
                        try {
                            this.L$0 = null;
                            this.L$1 = b00;
                            this.label = 1;
                            if(this.$action.invoke(this) == object1) {
                                return object1;
                            }
                            goto label_31;
                        }
                        catch(Throwable throwable0) {
                            goto label_20;
                        }
                        return object1;
                    }
                    case 1: {
                        b00 = (b0)this.L$1;
                        try {
                            kotlin.r.throwOnFailure(object0);
                        }
                        catch(Throwable throwable0) {
                        label_20:
                            if(b00 != null) {
                                L0.cancel$default(b00, null, 1, null);
                            }
                            if(b00 != null) {
                                try {
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = throwable0;
                                    this.label = 3;
                                    if(b00.await(this) == object1) {
                                        return object1;
                                    }
                                }
                                catch(Throwable throwable1) {
                                    CafeStateViewModel.this.tryEmit(CafeStateViewModel.this.getShowLoadingDialog(), O7.a.boxBoolean(false));
                                    throw throwable1;
                                }
                                throwable2 = throwable0;
                                throwable0 = throwable2;
                                CafeStateViewModel.this.tryEmit(CafeStateViewModel.this.getShowLoadingDialog(), O7.a.boxBoolean(false));
                                throw throwable0;
                            }
                            CafeStateViewModel.this.tryEmit(CafeStateViewModel.this.getShowLoadingDialog(), O7.a.boxBoolean(false));
                            throw throwable0;
                        }
                    label_31:
                        if(b00 != null) {
                            L0.cancel$default(b00, null, 1, null);
                        }
                        if(b00 != null) {
                            try {
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 2;
                                if(b00.await(this) == object1) {
                                    return object1;
                                }
                            }
                            catch(Throwable throwable3) {
                                CafeStateViewModel.this.tryEmit(CafeStateViewModel.this.getShowLoadingDialog(), O7.a.boxBoolean(false));
                                throw throwable3;
                            }
                        }
                        CafeStateViewModel.this.tryEmit(CafeStateViewModel.this.getShowLoadingDialog(), O7.a.boxBoolean(false));
                        return L.INSTANCE;
                    }
                    case 2: {
                        b0 b01 = (b0)this.L$1;
                        try {
                            kotlin.r.throwOnFailure(object0);
                        }
                        catch(Throwable throwable3) {
                            CafeStateViewModel.this.tryEmit(CafeStateViewModel.this.getShowLoadingDialog(), O7.a.boxBoolean(false));
                            throw throwable3;
                        }
                        CafeStateViewModel.this.tryEmit(CafeStateViewModel.this.getShowLoadingDialog(), O7.a.boxBoolean(false));
                        return L.INSTANCE;
                    }
                    case 3: {
                        throwable2 = (Throwable)this.L$2;
                        b0 b02 = (b0)this.L$1;
                        try {
                            kotlin.r.throwOnFailure(object0);
                        }
                        catch(Throwable throwable1) {
                            CafeStateViewModel.this.tryEmit(CafeStateViewModel.this.getShowLoadingDialog(), O7.a.boxBoolean(false));
                            throw throwable1;
                        }
                        throwable0 = throwable2;
                        CafeStateViewModel.this.tryEmit(CafeStateViewModel.this.getShowLoadingDialog(), O7.a.boxBoolean(false));
                        throw throwable0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object showLoadingWith$default(CafeStateViewModel cafeStateViewModel0, long v, U7.l l0, d d0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoadingWith");
        }
        if((v1 & 1) != 0) {
            v = 0L;
        }
        return cafeStateViewModel0.showLoadingWith(v, l0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public h stateValueFlow(s s0, U7.a a0) {
        return CafeStateStoreFlow.super.stateValueFlow(s0, a0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object success(h h0, d d0) {
        return super.success(h0, d0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h transformIfSuccess(h h0, q q0) {
        return super.transformIfSuccess(h0, q0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow, net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public boolean tryEmit(r r0, Object object0) {
        return CafeFlow.super.tryEmit(r0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow, net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public boolean tryEmit(t t0, Object object0) {
        return CafeFlow.super.tryEmit(t0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow, net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public Object update(e0 e00, p p0, d d0) {
        return CafeFlow.super.update(e00, p0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public h withState(h h0, U7.l l0) {
        return CafeStateStoreFlow.super.withState(h0, l0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow
    public void withState(U7.l l0) {
        CafeStateStoreFlow.super.withState(l0);
    }
}

