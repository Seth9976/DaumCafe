package net.daum.android.cafe.v5.domain.feature;

import U7.l;
import U7.p;
import U7.q;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.ErrorHandleParam;
import net.daum.android.cafe.v5.presentation.base.Q;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

public abstract class a implements CafeAsyncStateFlow {
    public static final int $stable = 8;
    public Q a;

    public a() {
        super();
    }

    public final Q a() {
        Q q0 = this.a;
        if(q0 != null) {
            return q0;
        }
        A.throwUninitializedPropertyAccessException("commonViewModelEvent");
        return null;
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Api apiErrorOrNull(Error cafeAsyncState$Error0) {
        return CafeAsyncStateFlow.super.apiErrorOrNull(cafeAsyncState$Error0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h applyCommonErrorHandling(h h0, ErrorHandleParam errorHandleParam0) {
        return CafeAsyncStateFlow.super.applyCommonErrorHandling(h0, errorHandleParam0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object collectWithState(h h0, ErrorHandleParam errorHandleParam0, p p0, d d0) {
        return CafeAsyncStateFlow.super.collectWithState(h0, errorHandleParam0, p0, d0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object collectWithState(h h0, ErrorHandleParam errorHandleParam0, d d0) {
        return CafeAsyncStateFlow.super.collectWithState(h0, errorHandleParam0, d0);
    }

    public final Object connectFlow(Q q0) {
        A.checkNotNullParameter(q0, "commonViewModelEvent");
        Object object0 = this.getConnectedFlow();
        A.checkNotNullParameter(q0, "<set-?>");
        this.a = q0;
        return object0;
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object emit(r r0, Object object0, d d0) {
        return CafeAsyncStateFlow.super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object emit(t t0, Object object0, d d0) {
        return CafeAsyncStateFlow.super.emit(t0, object0, d0);
    }

    public abstract Object getConnectedFlow();

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public r getShowAlertMessageEvent() {
        return this.a().getShowAlertMessageEvent();
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public t getShowLoadingDialog() {
        return this.a().getShowLoadingDialog();
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public r getShowToastWithCodeEvent() {
        return this.a().getShowToastWithCodeEvent();
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object handleCommonError(Api ocafeError$Api0, ErrorHandleParam errorHandleParam0, d d0) {
        return CafeAsyncStateFlow.super.handleCommonError(ocafeError$Api0, errorHandleParam0, d0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h ignoreCommonError(h h0) {
        return CafeAsyncStateFlow.super.ignoreCommonError(h0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object invoke(t t0) {
        return CafeAsyncStateFlow.super.invoke(t0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object lastValue(r r0) {
        return CafeAsyncStateFlow.super.lastValue(r0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object lastValueOrNull(r r0) {
        return CafeAsyncStateFlow.super.lastValueOrNull(r0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h mapData(h h0, p p0) {
        return CafeAsyncStateFlow.super.mapData(h0, p0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h mapToErrorIfSuccess(h h0, l l0, l l1) {
        return CafeAsyncStateFlow.super.mapToErrorIfSuccess(h0, l0, l1);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h onError(h h0, p p0) {
        return CafeAsyncStateFlow.super.onError(h0, p0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h onStart(h h0, l l0) {
        return CafeAsyncStateFlow.super.onStart(h0, l0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h onSuccess(h h0, p p0) {
        return CafeAsyncStateFlow.super.onSuccess(h0, p0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h showLoading(h h0) {
        return CafeAsyncStateFlow.super.showLoading(h0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object success(h h0, d d0) {
        return CafeAsyncStateFlow.super.success(h0, d0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public h transformIfSuccess(h h0, q q0) {
        return CafeAsyncStateFlow.super.transformIfSuccess(h0, q0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public boolean tryEmit(r r0, Object object0) {
        return CafeAsyncStateFlow.super.tryEmit(r0, object0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public boolean tryEmit(t t0, Object object0) {
        return CafeAsyncStateFlow.super.tryEmit(t0, object0);
    }

    @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow
    public Object update(e0 e00, p p0, d d0) {
        return CafeAsyncStateFlow.super.update(e00, p0, d0);
    }
}

