package net.daum.android.cafe.v5.presentation.base;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.ErrorHandleParam;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;

public interface CafeStateStoreFlow extends CafeAsyncStateFlow {
    static Api access$apiErrorOrNull$jd(CafeStateStoreFlow cafeStateStoreFlow0, Error cafeAsyncState$Error0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.apiErrorOrNull(cafeAsyncState$Error0);
    }

    static h access$applyCommonErrorHandling$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, ErrorHandleParam errorHandleParam0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.applyCommonErrorHandling(h0, errorHandleParam0);
    }

    static Object access$awaitState(CafeStateStoreFlow cafeStateStoreFlow0, d d0) {
        return cafeStateStoreFlow0.getStateStore().awaitState(d0);
    }

    static Object access$collectAndSetState$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, l l0, d d0) {
        return cafeStateStoreFlow0.super.collectAndSetState(h0, l0, d0);
    }

    static Object access$collectAndSetState$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, d d0) {
        return cafeStateStoreFlow0.super.collectAndSetState(h0, d0);
    }

    static Object access$collectAndSetState$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, PagingLoadType pagingLoadType0, l l0, d d0) {
        return cafeStateStoreFlow0.super.collectAndSetState(h0, pagingLoadType0, l0, d0);
    }

    static Object access$collectWithState$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, ErrorHandleParam errorHandleParam0, p p0, d d0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.collectWithState(h0, errorHandleParam0, p0, d0);
    }

    static Object access$collectWithState$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, ErrorHandleParam errorHandleParam0, d d0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.collectWithState(h0, errorHandleParam0, d0);
    }

    static Object access$emit$jd(CafeStateStoreFlow cafeStateStoreFlow0, r r0, Object object0, d d0) {
        return cafeStateStoreFlow0.super.emit(r0, object0, d0);
    }

    static Object access$emit$jd(CafeStateStoreFlow cafeStateStoreFlow0, t t0, Object object0, d d0) {
        return cafeStateStoreFlow0.super.emit(t0, object0, d0);
    }

    static Object access$handleCommonError$jd(CafeStateStoreFlow cafeStateStoreFlow0, Api ocafeError$Api0, ErrorHandleParam errorHandleParam0, d d0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.handleCommonError(ocafeError$Api0, errorHandleParam0, d0);
    }

    static h access$ignoreCommonError$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.ignoreCommonError(h0);
    }

    static Object access$invoke$jd(CafeStateStoreFlow cafeStateStoreFlow0, t t0) {
        return cafeStateStoreFlow0.super.invoke(t0);
    }

    static Object access$lastValue$jd(CafeStateStoreFlow cafeStateStoreFlow0, r r0) {
        return cafeStateStoreFlow0.super.lastValue(r0);
    }

    static Object access$lastValueOrNull$jd(CafeStateStoreFlow cafeStateStoreFlow0, r r0) {
        return cafeStateStoreFlow0.super.lastValueOrNull(r0);
    }

    static h access$mapData$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, p p0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.mapData(h0, p0);
    }

    static h access$mapIfError$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, q q0) {
        return cafeStateStoreFlow0.super.mapIfError(h0, q0);
    }

    static h access$mapIfLoading$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, p p0) {
        return cafeStateStoreFlow0.super.mapIfLoading(h0, p0);
    }

    static h access$mapIfSuccess$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, q q0) {
        return cafeStateStoreFlow0.super.mapIfSuccess(h0, q0);
    }

    static h access$mapOnEach$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, q q0) {
        return cafeStateStoreFlow0.super.mapOnEach(h0, q0);
    }

    static h access$mapOnFinally$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, l l0) {
        return cafeStateStoreFlow0.super.mapOnFinally(h0, l0);
    }

    static h access$mapToErrorIfSuccess$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, l l0, l l1) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.mapToErrorIfSuccess(h0, l0, l1);
    }

    static h access$onError$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, p p0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.onError(h0, p0);
    }

    static h access$onStart$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, l l0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.onStart(h0, l0);
    }

    static h access$onSuccess$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, p p0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.onSuccess(h0, p0);
    }

    static void access$setState$jd(CafeStateStoreFlow cafeStateStoreFlow0, l l0) {
        cafeStateStoreFlow0.super.setState(l0);
    }

    static h access$showLoading$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.showLoading(h0);
    }

    static h access$stateValueFlow$jd(CafeStateStoreFlow cafeStateStoreFlow0, s s0, a a0) {
        return cafeStateStoreFlow0.super.stateValueFlow(s0, a0);
    }

    static Object access$success$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, d d0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.success(h0, d0);
    }

    static h access$transformIfSuccess$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, q q0) {
        return CafeAsyncStateFlow.cafeStateStoreFlow0.super.transformIfSuccess(h0, q0);
    }

    static boolean access$tryEmit$jd(CafeStateStoreFlow cafeStateStoreFlow0, r r0, Object object0) {
        return cafeStateStoreFlow0.super.tryEmit(r0, object0);
    }

    static boolean access$tryEmit$jd(CafeStateStoreFlow cafeStateStoreFlow0, t t0, Object object0) {
        return cafeStateStoreFlow0.super.tryEmit(t0, object0);
    }

    static Object access$update$jd(CafeStateStoreFlow cafeStateStoreFlow0, e0 e00, p p0, d d0) {
        return cafeStateStoreFlow0.super.update(e00, p0, d0);
    }

    static h access$withState$jd(CafeStateStoreFlow cafeStateStoreFlow0, h h0, l l0) {
        return cafeStateStoreFlow0.super.withState(h0, l0);
    }

    static void access$withState$jd(CafeStateStoreFlow cafeStateStoreFlow0, l l0) {
        cafeStateStoreFlow0.super.withState(l0);
    }

    default Object collectAndSetState(h h0, l l0, d d0) {
        return CafeStateStoreFlow.collectAndSetState$suspendImpl(this, h0, l0, d0);
    }

    default Object collectAndSetState(h h0, d d0) {
        return CafeStateStoreFlow.collectAndSetState$suspendImpl(this, h0, d0);
    }

    default Object collectAndSetState(h h0, PagingLoadType pagingLoadType0, l l0, d d0) {
        return CafeStateStoreFlow.collectAndSetState$suspendImpl(this, h0, pagingLoadType0, l0, d0);
    }

    static Object collectAndSetState$suspendImpl(CafeStateStoreFlow cafeStateStoreFlow0, h h0, l l0, d d0) {
        Object object0 = h0.collect(new x(cafeStateStoreFlow0, l0), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    static Object collectAndSetState$suspendImpl(CafeStateStoreFlow cafeStateStoreFlow0, h h0, d d0) {
        Object object0 = h0.collect(new v(cafeStateStoreFlow0), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    static Object collectAndSetState$suspendImpl(CafeStateStoreFlow cafeStateStoreFlow0, h h0, PagingLoadType pagingLoadType0, l l0, d d0) {
        Object object0 = h0.collect(new w(cafeStateStoreFlow0, l0, pagingLoadType0), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    default Object emit(r r0, Object object0, d d0) {
        return super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    default Object emit(t t0, Object object0, d d0) {
        return super.emit(t0, object0, d0);
    }

    CafeStateStore getStateStore();

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    default Object invoke(t t0) {
        return super.invoke(t0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    default Object lastValue(r r0) {
        return super.lastValue(r0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    default Object lastValueOrNull(r r0) {
        return super.lastValueOrNull(r0);
    }

    default h mapIfError(h h0, q q0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(q0, "transform");
        return new y(h0, q0);
    }

    default h mapIfLoading(h h0, p p0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(p0, "transform");
        return new z(h0, p0);
    }

    default h mapIfSuccess(h h0, q q0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(q0, "transform");
        return new net.daum.android.cafe.v5.presentation.base.A(h0, q0);
    }

    default h mapOnEach(h h0, q q0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(q0, "transform");
        return new B(h0, q0);
    }

    default h mapOnFinally(h h0, l l0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        return j.onCompletion(h0, new q(l0, null) {
            final l $transform;
            int label;

            {
                CafeStateStoreFlow.this = cafeStateStoreFlow0;
                this.$transform = l0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Throwable)object1), ((d)object2));
            }

            public final Object invoke(i i0, Throwable throwable0, d d0) {
                return new net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.mapOnFinally.1(CafeStateStoreFlow.this, this.$transform, d0).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                CafeStateStoreFlow.this.getStateStore().setState(this.$transform);
                return L.INSTANCE;
            }
        });
    }

    default void setState(l l0) {
        A.checkNotNullParameter(l0, "reducer");
        this.getStateStore().setState(l0);
    }

    default h stateValueFlow(s s0, a a0) {
        A.checkNotNullParameter(a0, "asyncState");
        return new C(((h)a0.invoke()), s0, this);
    }

    static h stateValueFlow$default(CafeStateStoreFlow cafeStateStoreFlow0, s s0, a a0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stateValueFlow");
        }
        if((v & 1) != 0) {
            s0 = null;
        }
        return cafeStateStoreFlow0.stateValueFlow(s0, a0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    default boolean tryEmit(r r0, Object object0) {
        return super.tryEmit(r0, object0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    default boolean tryEmit(t t0, Object object0) {
        return super.tryEmit(t0, object0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    default Object update(e0 e00, p p0, d d0) {
        return super.update(e00, p0, d0);
    }

    default h withState(h h0, l l0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(l0, "action");
        return j.onEach(h0, new p(l0, null) {
            final l $action;
            Object L$0;
            int label;

            {
                CafeStateStoreFlow.this = cafeStateStoreFlow0;
                this.$action = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.withState.1(CafeStateStoreFlow.this, this.$action, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((W)object0), ((d)object1));
            }

            public final Object invoke(W w0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.withState.1)this.create(w0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                W w0 = (W)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(w0.getAsyncState() instanceof Success) {
                    CafeStateStoreFlow.this.getStateStore().withState(this.$action);
                }
                return L.INSTANCE;
            }
        });
    }

    default void withState(l l0) {
        A.checkNotNullParameter(l0, "action");
        this.getStateStore().withState(l0);
    }
}

