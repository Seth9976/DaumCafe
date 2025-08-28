package net.daum.android.cafe.v5.domain.model;

import U7.l;
import U7.p;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.DisplayErrorMethod;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JQ\u0010\u000F\u001A\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u0012\"\u000E\b\u0001\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u00120\u0013*\b\u0012\u0004\u0012\u0002H\u00110\u00102\u001C\u0010\u0014\u001A\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0015H\u0016\u00A2\u0006\u0002\u0010\u0019JW\u0010\u001A\u001A\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u0012\"\u000E\b\u0001\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u00120\u0013*\b\u0012\u0004\u0012\u0002H\u00110\u00102\"\u0010\u0014\u001A\u001E\b\u0001\u0012\u0004\u0012\u0002H\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001BH\u0016\u00A2\u0006\u0002\u0010\u001CJ.\u0010\u001D\u001A\u0002H\u0012\"\u0004\b\u0000\u0010\u0012\"\u000E\b\u0001\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u00120\u0013*\b\u0012\u0004\u0012\u0002H\u00110\u0010H\u0096@\u00A2\u0006\u0002\u0010\u001EJ*\u0010\u001F\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u0010\"\u0004\b\u0000\u0010\u0011*\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u0010H\u0016J*\u0010 \u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u0010\"\u0004\b\u0000\u0010\u0011*\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u0010H\u0016JW\u0010!\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u0010\"\u0004\b\u0000\u0010\u0011*\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u00102&\u0010\"\u001A\"\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001Bj\u0002`$H\u0016\u00A2\u0006\u0002\u0010\u001CJp\u0010%\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u0010\"\u0004\b\u0000\u0010\u0011*\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u00102!\u0010&\u001A\u001D\u0012\u0013\u0012\u0011H\u0011\u00A2\u0006\f\b\'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00040\u00152\u001C\u0010*\u001A\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0015H\u0016\u00A2\u0006\u0002\u0010+Jy\u0010,\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u0010\"\u0004\b\u0000\u0010\u0011*\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u00102H\u0010-\u001AD\b\u0001\u0012\u0010\u0012\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130/\u0012\u0013\u0012\u0011H\u0011\u00A2\u0006\f\b\'\u0012\b\b(\u0012\u0004\b\b()\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00180.\u00A2\u0006\u0002\b0H\u0016\u00A2\u0006\u0002\u00101JY\u00102\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u00130\u0010\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\u0012*\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u00102\"\u0010-\u001A\u001E\b\u0001\u0012\u0004\u0012\u0002H\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001BH\u0016\u00A2\u0006\u0002\u0010\u001CJ4\u00103\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u0010\"\u0004\b\u0000\u0010\u0011*\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u00102\b\b\u0002\u00104\u001A\u000205H\u0016J\u001E\u00106\u001A\u00020\u00042\u0006\u00107\u001A\u00020#2\u0006\u00104\u001A\u000205H\u0096@\u00A2\u0006\u0002\u00108J\u001A\u00109\u001A\u0004\u0018\u00010#\"\u0004\b\u0000\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u00110:H\u0016J.\u0010;\u001A\u00020\u0017\"\u0004\b\u0000\u0010\u0011*\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u00102\b\b\u0002\u00104\u001A\u000205H\u0096@\u00A2\u0006\u0002\u0010<Jg\u0010;\u001A\u00020\u0017\"\u0004\b\u0000\u0010\u0011*\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u00130\u00102\b\b\u0002\u00104\u001A\u00020527\u0010=\u001A3\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002H\u00110\u0013\u00A2\u0006\f\b\'\u0012\b\b(\u0012\u0004\b\b()\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001BH\u0096@\u00A2\u0006\u0002\u0010>R\u0018\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\bX\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b\n\u0010\u000BR\u0018\u0010\f\u001A\b\u0012\u0004\u0012\u00020\r0\bX\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b\u000E\u0010\u000B\u00A8\u0006?\u00C0\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeAsyncStateFlow;", "Lnet/daum/android/cafe/v5/presentation/base/CafeFlow;", "showLoadingDialog", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "", "getShowLoadingDialog", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "showAlertMessageEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel$AlertMessageParam;", "getShowAlertMessageEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "showToastWithCodeEvent", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;", "getShowToastWithCodeEvent", "onStart", "Lkotlinx/coroutines/flow/Flow;", "T", "R", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", "onSuccess", "Lkotlin/Function2;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "success", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showLoading", "ignoreCommonError", "onError", "errorHandler", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;", "Lnet/daum/android/cafe/v5/presentation/base/ErrorHandleFunction;", "mapToErrorIfSuccess", "predicate", "Lkotlin/ParameterName;", "name", "value", "error", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", "transformIfSuccess", "transform", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "mapData", "applyCommonErrorHandling", "errorHandleParam", "Lnet/daum/android/cafe/v5/domain/model/ErrorHandleParam;", "handleCommonError", "ocafeError", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;Lnet/daum/android/cafe/v5/domain/model/ErrorHandleParam;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "apiErrorOrNull", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Error;", "collectWithState", "(Lkotlinx/coroutines/flow/Flow;Lnet/daum/android/cafe/v5/domain/model/ErrorHandleParam;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "action", "(Lkotlinx/coroutines/flow/Flow;Lnet/daum/android/cafe/v5/domain/model/ErrorHandleParam;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface CafeAsyncStateFlow extends CafeFlow {
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class DefaultImpls {
        @Deprecated
        public static Api apiErrorOrNull(CafeAsyncStateFlow cafeAsyncStateFlow0, Error cafeAsyncState$Error0) {
            A.checkNotNullParameter(cafeAsyncState$Error0, "$receiver");
            return cafeAsyncStateFlow0.super.apiErrorOrNull(cafeAsyncState$Error0);
        }

        @Deprecated
        public static h applyCommonErrorHandling(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, ErrorHandleParam errorHandleParam0) {
            A.checkNotNullParameter(h0, "$receiver");
            A.checkNotNullParameter(errorHandleParam0, "errorHandleParam");
            return cafeAsyncStateFlow0.super.applyCommonErrorHandling(h0, errorHandleParam0);
        }

        public static h applyCommonErrorHandling$default(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, ErrorHandleParam errorHandleParam0, int v, Object object0) {
            return CafeAsyncStateFlow.applyCommonErrorHandling$default(cafeAsyncStateFlow0, h0, errorHandleParam0, v, object0);
        }

        @Deprecated
        public static Object collectWithState(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, ErrorHandleParam errorHandleParam0, p p0, d d0) {
            Object object0 = cafeAsyncStateFlow0.super.collectWithState(h0, errorHandleParam0, p0, d0);
            return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }

        @Deprecated
        public static Object collectWithState(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, ErrorHandleParam errorHandleParam0, d d0) {
            Object object0 = cafeAsyncStateFlow0.super.collectWithState(h0, errorHandleParam0, d0);
            return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }

        public static Object collectWithState$default(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, ErrorHandleParam errorHandleParam0, p p0, d d0, int v, Object object0) {
            return CafeAsyncStateFlow.collectWithState$default(cafeAsyncStateFlow0, h0, errorHandleParam0, p0, d0, v, object0);
        }

        public static Object collectWithState$default(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, ErrorHandleParam errorHandleParam0, d d0, int v, Object object0) {
            return CafeAsyncStateFlow.collectWithState$default(cafeAsyncStateFlow0, h0, errorHandleParam0, d0, v, object0);
        }

        @Deprecated
        public static Object emit(CafeAsyncStateFlow cafeAsyncStateFlow0, r r0, Object object0, d d0) {
            Object object1 = cafeAsyncStateFlow0.super.emit(r0, object0, d0);
            return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
        }

        @Deprecated
        public static Object emit(CafeAsyncStateFlow cafeAsyncStateFlow0, t t0, Object object0, d d0) {
            Object object1 = cafeAsyncStateFlow0.super.emit(t0, object0, d0);
            return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
        }

        @Deprecated
        public static Object handleCommonError(CafeAsyncStateFlow cafeAsyncStateFlow0, Api ocafeError$Api0, ErrorHandleParam errorHandleParam0, d d0) {
            return cafeAsyncStateFlow0.super.handleCommonError(ocafeError$Api0, errorHandleParam0, d0);
        }

        @Deprecated
        public static h ignoreCommonError(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0) {
            A.checkNotNullParameter(h0, "$receiver");
            return cafeAsyncStateFlow0.super.ignoreCommonError(h0);
        }

        @Deprecated
        public static Object invoke(CafeAsyncStateFlow cafeAsyncStateFlow0, t t0) {
            A.checkNotNullParameter(t0, "$receiver");
            return cafeAsyncStateFlow0.super.invoke(t0);
        }

        @Deprecated
        public static Object lastValue(CafeAsyncStateFlow cafeAsyncStateFlow0, r r0) {
            A.checkNotNullParameter(r0, "$receiver");
            return cafeAsyncStateFlow0.super.lastValue(r0);
        }

        @Deprecated
        public static Object lastValueOrNull(CafeAsyncStateFlow cafeAsyncStateFlow0, r r0) {
            A.checkNotNullParameter(r0, "$receiver");
            return cafeAsyncStateFlow0.super.lastValueOrNull(r0);
        }

        @Deprecated
        public static h mapData(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, p p0) {
            A.checkNotNullParameter(h0, "$receiver");
            A.checkNotNullParameter(p0, "transform");
            return cafeAsyncStateFlow0.super.mapData(h0, p0);
        }

        @Deprecated
        public static h mapToErrorIfSuccess(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, l l0, l l1) {
            A.checkNotNullParameter(h0, "$receiver");
            A.checkNotNullParameter(l0, "predicate");
            A.checkNotNullParameter(l1, "error");
            return cafeAsyncStateFlow0.super.mapToErrorIfSuccess(h0, l0, l1);
        }

        @Deprecated
        public static h onError(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, p p0) {
            A.checkNotNullParameter(h0, "$receiver");
            A.checkNotNullParameter(p0, "errorHandler");
            return cafeAsyncStateFlow0.super.onError(h0, p0);
        }

        @Deprecated
        public static h onStart(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, l l0) {
            A.checkNotNullParameter(h0, "$receiver");
            A.checkNotNullParameter(l0, "block");
            return cafeAsyncStateFlow0.super.onStart(h0, l0);
        }

        @Deprecated
        public static h onSuccess(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, p p0) {
            A.checkNotNullParameter(h0, "$receiver");
            A.checkNotNullParameter(p0, "block");
            return cafeAsyncStateFlow0.super.onSuccess(h0, p0);
        }

        @Deprecated
        public static h showLoading(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0) {
            A.checkNotNullParameter(h0, "$receiver");
            return cafeAsyncStateFlow0.super.showLoading(h0);
        }

        @Deprecated
        public static Object success(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, d d0) {
            return cafeAsyncStateFlow0.super.success(h0, d0);
        }

        @Deprecated
        public static h transformIfSuccess(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, q q0) {
            A.checkNotNullParameter(h0, "$receiver");
            A.checkNotNullParameter(q0, "transform");
            return cafeAsyncStateFlow0.super.transformIfSuccess(h0, q0);
        }

        @Deprecated
        public static boolean tryEmit(CafeAsyncStateFlow cafeAsyncStateFlow0, r r0, Object object0) {
            A.checkNotNullParameter(r0, "$receiver");
            return cafeAsyncStateFlow0.super.tryEmit(r0, object0);
        }

        @Deprecated
        public static boolean tryEmit(CafeAsyncStateFlow cafeAsyncStateFlow0, t t0, Object object0) {
            A.checkNotNullParameter(t0, "$receiver");
            return cafeAsyncStateFlow0.super.tryEmit(t0, object0);
        }

        @Deprecated
        public static Object update(CafeAsyncStateFlow cafeAsyncStateFlow0, e0 e00, p p0, d d0) {
            Object object0 = cafeAsyncStateFlow0.super.update(e00, p0, d0);
            return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[DisplayErrorMethod.values().length];
            try {
                arr_v[DisplayErrorMethod.Alert.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[DisplayErrorMethod.Toast.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[DisplayErrorMethod.None.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    default Api apiErrorOrNull(Error cafeAsyncState$Error0) {
        A.checkNotNullParameter(cafeAsyncState$Error0, "<this>");
        if(!cafeAsyncState$Error0.getConsumed()) {
            OcafeError ocafeError0 = cafeAsyncState$Error0.getError();
            return ocafeError0 instanceof Api ? ((Api)ocafeError0) : null;
        }
        return null;
    }

    default h applyCommonErrorHandling(h h0, ErrorHandleParam errorHandleParam0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(errorHandleParam0, "errorHandleParam");
        return j.flow(new p(null, this, errorHandleParam0) {
            final ErrorHandleParam $errorHandleParam$inlined;
            final h $this_transform;
            private Object L$0;
            int label;

            {
                this.$this_transform = h0;
                CafeAsyncStateFlow.this = cafeAsyncStateFlow0;
                this.$errorHandleParam$inlined = errorHandleParam0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.applyCommonErrorHandling..inlined.transform.1(this.$this_transform, d0, CafeAsyncStateFlow.this, this.$errorHandleParam$inlined);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.applyCommonErrorHandling..inlined.transform.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.applyCommonErrorHandling..inlined.transform.1.1 cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$10 = new i(CafeAsyncStateFlow.this, this.$errorHandleParam$inlined) {
                            final i $$this$flow;
                            final ErrorHandleParam $errorHandleParam$inlined;

                            {
                                CafeAsyncStateFlow.this = cafeAsyncStateFlow0;
                                this.$errorHandleParam$inlined = errorHandleParam0;
                                this.$$this$flow = i0;
                                super();
                            }

                            @Override  // kotlinx.coroutines.flow.i
                            public final Object emit(Object object0, d d0) {
                                CafeAsyncState cafeAsyncState3;
                                i i3;
                                i i2;
                                int v2;
                                CafeAsyncState cafeAsyncState2;
                                CafeAsyncState cafeAsyncState1;
                                i i1;
                                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.applyCommonErrorHandling..inlined.transform.1.1.1 cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10;
                                if(d0 instanceof net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.applyCommonErrorHandling..inlined.transform.1.1.1) {
                                    cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.applyCommonErrorHandling..inlined.transform.1.1.1)d0;
                                    int v = cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.label;
                                    if((v & 0x80000000) == 0) {
                                        cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10 = new ContinuationImpl(d0) {
                                            int I$0;
                                            Object L$0;
                                            Object L$1;
                                            Object L$2;
                                            Object L$3;
                                            Object L$4;
                                            boolean Z$0;
                                            int label;
                                            Object result;

                                            {
                                                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.applyCommonErrorHandling..inlined.transform.1.1.this = cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$10;
                                                super(d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                this.result = object0;
                                                this.label |= 0x80000000;
                                                return net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.applyCommonErrorHandling..inlined.transform.1.1.this.emit(null, this);
                                            }
                                        };
                                    }
                                    else {
                                        cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.label = v ^ 0x80000000;
                                    }
                                }
                                else {
                                    cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10 = new ContinuationImpl(d0) {
                                        int I$0;
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
                                        Object L$3;
                                        Object L$4;
                                        boolean Z$0;
                                        int label;
                                        Object result;

                                        {
                                            net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.applyCommonErrorHandling..inlined.transform.1.1.this = cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$10;
                                            super(d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            this.result = object0;
                                            this.label |= 0x80000000;
                                            return net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.applyCommonErrorHandling..inlined.transform.1.1.this.emit(null, this);
                                        }
                                    };
                                }
                                Object object1 = cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.result;
                                Object object2 = a.getCOROUTINE_SUSPENDED();
                                int v1 = 0;
                                switch(cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object1);
                                        i1 = this.$$this$flow;
                                        cafeAsyncState1 = (CafeAsyncState)object0;
                                        if(cafeAsyncState1 instanceof Error) {
                                            Api ocafeError$Api0 = CafeAsyncStateFlow.this.apiErrorOrNull(((Error)cafeAsyncState1));
                                            if(ocafeError$Api0 != null) {
                                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$0 = null;
                                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$1 = null;
                                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$2 = cafeAsyncState1;
                                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$3 = i1;
                                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$4 = null;
                                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.I$0 = 0;
                                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.label = 1;
                                                Object object3 = CafeAsyncStateFlow.this.handleCommonError(ocafeError$Api0, this.$errorHandleParam$inlined, cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10);
                                                if(object3 == object2) {
                                                    return object2;
                                                }
                                                cafeAsyncState2 = cafeAsyncState1;
                                                v2 = 0;
                                                i2 = i1;
                                                object1 = object3;
                                                goto label_46;
                                            }
                                        }
                                        break;
                                    }
                                    case 1: {
                                        v2 = cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.I$0;
                                        Api ocafeError$Api1 = (Api)cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$4;
                                        i2 = (i)cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$3;
                                        cafeAsyncState2 = (CafeAsyncState)cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$2;
                                        d d2 = (d)cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$1;
                                        kotlin.r.throwOnFailure(object1);
                                    label_46:
                                        if(((Boolean)object1).booleanValue()) {
                                            t t0 = CafeAsyncStateFlow.this.getShowLoadingDialog();
                                            cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$0 = null;
                                            cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$1 = null;
                                            cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$2 = cafeAsyncState2;
                                            cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$3 = i2;
                                            cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$4 = null;
                                            cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.I$0 = v2;
                                            cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.Z$0 = true;
                                            cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.label = 2;
                                            if(CafeAsyncStateFlow.this.emit(t0, O7.a.boxBoolean(false), cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10) == object2) {
                                                return object2;
                                            }
                                            i3 = i2;
                                            cafeAsyncState3 = cafeAsyncState2;
                                            i1 = i3;
                                            v1 = v2;
                                            cafeAsyncState1 = cafeAsyncState3;
                                            break;
                                        }
                                        else {
                                            v1 = v2;
                                            i1 = i2;
                                            cafeAsyncState1 = cafeAsyncState2;
                                        }
                                        break;
                                    }
                                    case 2: {
                                        v2 = cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.I$0;
                                        Api ocafeError$Api2 = (Api)cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$4;
                                        i3 = (i)cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$3;
                                        cafeAsyncState3 = (CafeAsyncState)cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$2;
                                        d d3 = (d)cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$1;
                                        kotlin.r.throwOnFailure(object1);
                                        i1 = i3;
                                        v1 = v2;
                                        cafeAsyncState1 = cafeAsyncState3;
                                        break;
                                    }
                                    case 3: {
                                        i i0 = (i)cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$3;
                                        CafeAsyncState cafeAsyncState0 = (CafeAsyncState)cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$2;
                                        d d1 = (d)cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$1;
                                        kotlin.r.throwOnFailure(object1);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$0 = null;
                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$1 = null;
                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$2 = null;
                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$3 = null;
                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.L$4 = null;
                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.I$0 = v1;
                                cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10.label = 3;
                                return i1.emit(cafeAsyncState1, cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$1$10) == object2 ? object2 : L.INSTANCE;
                            }
                        };
                        this.L$0 = null;
                        this.label = 1;
                        return this.$this_transform.collect(cafeAsyncStateFlow$applyCommonErrorHandling$$inlined$transform$1$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        i i0 = (i)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    static h applyCommonErrorHandling$default(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, ErrorHandleParam errorHandleParam0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyCommonErrorHandling");
        }
        if((v & 1) != 0) {
            errorHandleParam0 = new ErrorHandleParam(null, null, false, 7, null);
        }
        return cafeAsyncStateFlow0.applyCommonErrorHandling(h0, errorHandleParam0);
    }

    default Object collectWithState(h h0, ErrorHandleParam errorHandleParam0, p p0, d d0) {
        return CafeAsyncStateFlow.collectWithState$suspendImpl(this, h0, errorHandleParam0, p0, d0);
    }

    default Object collectWithState(h h0, ErrorHandleParam errorHandleParam0, d d0) {
        return CafeAsyncStateFlow.collectWithState$suspendImpl(this, h0, errorHandleParam0, d0);
    }

    static Object collectWithState$default(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, ErrorHandleParam errorHandleParam0, p p0, d d0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collectWithState");
        }
        if((v & 1) != 0) {
            errorHandleParam0 = new ErrorHandleParam(null, null, false, 7, null);
        }
        return cafeAsyncStateFlow0.collectWithState(h0, errorHandleParam0, p0, d0);
    }

    static Object collectWithState$default(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, ErrorHandleParam errorHandleParam0, d d0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collectWithState");
        }
        if((v & 1) != 0) {
            errorHandleParam0 = new ErrorHandleParam(null, null, false, 7, null);
        }
        return cafeAsyncStateFlow0.collectWithState(h0, errorHandleParam0, d0);
    }

    static Object collectWithState$suspendImpl(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, ErrorHandleParam errorHandleParam0, p p0, d d0) {
        Object object0 = j.collectLatest(cafeAsyncStateFlow0.applyCommonErrorHandling(h0, errorHandleParam0), p0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    static Object collectWithState$suspendImpl(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, ErrorHandleParam errorHandleParam0, d d0) {
        Object object0 = j.collect(cafeAsyncStateFlow0.applyCommonErrorHandling(h0, errorHandleParam0), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    default Object emit(r r0, Object object0, d d0) {
        return CafeFlow.super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    default Object emit(t t0, Object object0, d d0) {
        return CafeFlow.super.emit(t0, object0, d0);
    }

    r getShowAlertMessageEvent();

    t getShowLoadingDialog();

    r getShowToastWithCodeEvent();

    default Object handleCommonError(Api ocafeError$Api0, ErrorHandleParam errorHandleParam0, d d0) {
        return CafeAsyncStateFlow.handleCommonError$suspendImpl(this, ocafeError$Api0, errorHandleParam0, d0);
    }

    static Object handleCommonError$suspendImpl(CafeAsyncStateFlow cafeAsyncStateFlow0, Api ocafeError$Api0, ErrorHandleParam errorHandleParam0, d d0) {
        switch(WhenMappings.$EnumSwitchMapping$0[errorHandleParam0.getDisplayErrorMethod().ordinal()]) {
            case 1: {
                cafeAsyncStateFlow0.tryEmit(cafeAsyncStateFlow0.getShowAlertMessageEvent(), new E(ocafeError$Api0, errorHandleParam0.getActionOnErrorAlertOk(), null, errorHandleParam0.getCancellableAlert(), 0, 0, 52, null));
                return O7.a.boxBoolean(true);
            }
            case 2: {
                cafeAsyncStateFlow0.tryEmit(cafeAsyncStateFlow0.getShowToastWithCodeEvent(), ocafeError$Api0);
                return O7.a.boxBoolean(true);
            }
            case 3: {
                return O7.a.boxBoolean(false);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    default h ignoreCommonError(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        return j.onEach(h0, new p() {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.ignoreCommonError.1(d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((CafeAsyncState)object0), ((d)object1));
            }

            public final Object invoke(CafeAsyncState cafeAsyncState0, d d0) {
                return ((net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.ignoreCommonError.1)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(cafeAsyncState0 instanceof Error) {
                    ((Error)cafeAsyncState0).setConsumed(true);
                }
                return L.INSTANCE;
            }
        });
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    default Object invoke(t t0) {
        return CafeFlow.super.invoke(t0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    default Object lastValue(r r0) {
        return CafeFlow.super.lastValue(r0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    default Object lastValueOrNull(r r0) {
        return CafeFlow.super.lastValueOrNull(r0);
    }

    default h mapData(h h0, p p0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(p0, "transform");
        return new h(p0) {
            final h $this_unsafeTransform$inlined;
            final p $transform$inlined;

            {
                this.$this_unsafeTransform$inlined = h0;
                this.$transform$inlined = p0;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(i i0, d d0) {
                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData..inlined.map.1.2 cafeAsyncStateFlow$mapData$$inlined$map$1$20 = new i(this.$transform$inlined) {
                    final i $this_unsafeFlow;
                    final p $transform$inlined$1;

                    {
                        this.$this_unsafeFlow = i0;
                        this.$transform$inlined$1 = p0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        int v1;
                        i i1;
                        net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData..inlined.map.1.2.1 cafeAsyncStateFlow$mapData$$inlined$map$1$2$10;
                        if(d0 instanceof net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData..inlined.map.1.2.1) {
                            cafeAsyncStateFlow$mapData$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData..inlined.map.1.2.1)d0;
                            int v = cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                cafeAsyncStateFlow$mapData$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                    int I$0;
                                    int I$1;
                                    Object L$0;
                                    Object L$1;
                                    Object L$2;
                                    Object L$3;
                                    Object L$4;
                                    Object L$5;
                                    Object L$6;
                                    int label;
                                    Object result;

                                    {
                                        net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData..inlined.map.1.2.this = cafeAsyncStateFlow$mapData$$inlined$map$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData..inlined.map.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            cafeAsyncStateFlow$mapData$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                int I$0;
                                int I$1;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                Object L$4;
                                Object L$5;
                                Object L$6;
                                int label;
                                Object result;

                                {
                                    net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData..inlined.map.1.2.this = cafeAsyncStateFlow$mapData$$inlined$map$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData..inlined.map.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.result;
                        Object object2 = a.getCOROUTINE_SUSPENDED();
                        switch(cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object1);
                                i1 = this.$this_unsafeFlow;
                                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData.1.1 cafeAsyncStateFlow$mapData$1$10 = new net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData.1.1(this.$transform$inlined$1, null);
                                cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$0 = null;
                                cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$1 = null;
                                cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$2 = null;
                                cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$3 = null;
                                cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$4 = i1;
                                cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$5 = null;
                                cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$6 = O7.i.nullOutSpilledVariable(((CafeAsyncState)object0));
                                v1 = 0;
                                cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.I$0 = 0;
                                cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.I$1 = 0;
                                cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.label = 1;
                                object1 = CafeAsyncStateKt.copy(((CafeAsyncState)object0), cafeAsyncStateFlow$mapData$1$10, cafeAsyncStateFlow$mapData$$inlined$map$1$2$10);
                                if(object1 == object2) {
                                    return object2;
                                }
                                break;
                            }
                            case 1: {
                                int v2 = cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.I$0;
                                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$6;
                                d d1 = (d)cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$5;
                                i1 = (i)cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$4;
                                i i2 = (i)cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$3;
                                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData..inlined.map.1.2.1 cafeAsyncStateFlow$mapData$$inlined$map$1$2$12 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData..inlined.map.1.2.1)cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$1;
                                kotlin.r.throwOnFailure(object1);
                                v1 = v2;
                                break;
                            }
                            case 2: {
                                i i0 = (i)cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$3;
                                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData..inlined.map.1.2.1 cafeAsyncStateFlow$mapData$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData..inlined.map.1.2.1)cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$1;
                                kotlin.r.throwOnFailure(object1);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$0 = null;
                        cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$1 = null;
                        cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$2 = null;
                        cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$3 = null;
                        cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$4 = null;
                        cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$5 = null;
                        cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.L$6 = null;
                        cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.I$0 = v1;
                        cafeAsyncStateFlow$mapData$$inlined$map$1$2$10.label = 2;
                        return i1.emit(object1, cafeAsyncStateFlow$mapData$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
                    }
                };
                Object object0 = this.$this_unsafeTransform$inlined.collect(cafeAsyncStateFlow$mapData$$inlined$map$1$20, d0);
                return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        };

        @O7.d(c = "net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow$mapData$1$1", f = "CafeAsyncStateFlow.kt", i = {0}, l = {92}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001A\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n"}, d2 = {"<anonymous>", "R", "T", "it"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData.1.1 extends SuspendLambda implements p {
            final p $transform;
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData.1.1(p p0, d d0) {
                this.$transform = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData.1.1(this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((d)object1));
            }

            public final Object invoke(Object object0, d d0) {
                return ((net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapData.1.1)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = this.L$0;
                Object object2 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.L$0 = null;
                        this.label = 1;
                        object0 = this.$transform.invoke(object1, this);
                        return object0 == object2 ? object2 : object0;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }

    }

    default h mapToErrorIfSuccess(h h0, l l0, l l1) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        A.checkNotNullParameter(l1, "error");
        return new h(l0, l1) {
            final l $error$inlined;
            final l $predicate$inlined;
            final h $this_unsafeTransform$inlined;

            {
                this.$this_unsafeTransform$inlined = h0;
                this.$predicate$inlined = l0;
                this.$error$inlined = l1;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(i i0, d d0) {
                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapToErrorIfSuccess..inlined.map.1.2 cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$20 = new i(this.$predicate$inlined, this.$error$inlined) {
                    final l $error$inlined;
                    final l $predicate$inlined;
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        this.$predicate$inlined = l0;
                        this.$error$inlined = l1;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        int v1;
                        CafeAsyncState cafeAsyncState0;
                        i i1;
                        net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapToErrorIfSuccess..inlined.map.1.2.1 cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10;
                        if(d0 instanceof net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapToErrorIfSuccess..inlined.map.1.2.1) {
                            cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapToErrorIfSuccess..inlined.map.1.2.1)d0;
                            int v = cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                    int I$0;
                                    int I$1;
                                    Object L$0;
                                    Object L$1;
                                    Object L$2;
                                    Object L$3;
                                    Object L$4;
                                    Object L$5;
                                    Object L$6;
                                    Object L$7;
                                    int label;
                                    Object result;

                                    {
                                        net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapToErrorIfSuccess..inlined.map.1.2.this = cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapToErrorIfSuccess..inlined.map.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                int I$0;
                                int I$1;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                Object L$4;
                                Object L$5;
                                Object L$6;
                                Object L$7;
                                int label;
                                Object result;

                                {
                                    net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapToErrorIfSuccess..inlined.map.1.2.this = cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapToErrorIfSuccess..inlined.map.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.result;
                        Object object2 = a.getCOROUTINE_SUSPENDED();
                        switch(cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object1);
                                i1 = this.$this_unsafeFlow;
                                cafeAsyncState0 = (CafeAsyncState)object0;
                                if(cafeAsyncState0 instanceof Success) {
                                    Object object3 = ((Success)cafeAsyncState0).getData();
                                    if(((Boolean)this.$predicate$inlined.invoke(object3)).booleanValue()) {
                                        Object object4 = ((Success)cafeAsyncState0).getData();
                                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$0 = null;
                                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$1 = null;
                                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$2 = null;
                                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$3 = null;
                                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$4 = i1;
                                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$5 = null;
                                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$6 = null;
                                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$7 = object4;
                                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.I$0 = 0;
                                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.I$1 = 0;
                                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.label = 1;
                                        object1 = this.$error$inlined.invoke(cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10);
                                        if(object1 == object2) {
                                            return object2;
                                        }
                                        v1 = 0;
                                        cafeAsyncState0 = new Error(((OcafeError)object1), object4, false, 4, null);
                                    }
                                    else {
                                        v1 = 0;
                                    }
                                }
                                else {
                                    v1 = 0;
                                }
                                break;
                            }
                            case 1: {
                                v1 = cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.I$0;
                                Object object5 = cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$7;
                                CafeAsyncState cafeAsyncState1 = (CafeAsyncState)cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$6;
                                d d1 = (d)cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$5;
                                i1 = (i)cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$4;
                                i i2 = (i)cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$3;
                                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapToErrorIfSuccess..inlined.map.1.2.1 cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$12 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapToErrorIfSuccess..inlined.map.1.2.1)cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$1;
                                kotlin.r.throwOnFailure(object1);
                                cafeAsyncState0 = new Error(((OcafeError)object1), object5, false, 4, null);
                                break;
                            }
                            case 2: {
                                i i0 = (i)cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$3;
                                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapToErrorIfSuccess..inlined.map.1.2.1 cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.mapToErrorIfSuccess..inlined.map.1.2.1)cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$1;
                                kotlin.r.throwOnFailure(object1);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$0 = null;
                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$1 = null;
                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$2 = null;
                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$3 = null;
                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$4 = null;
                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$5 = null;
                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$6 = null;
                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.L$7 = null;
                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.I$0 = v1;
                        cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10.label = 2;
                        return i1.emit(cafeAsyncState0, cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
                    }
                };
                Object object0 = this.$this_unsafeTransform$inlined.collect(cafeAsyncStateFlow$mapToErrorIfSuccess$$inlined$map$1$20, d0);
                return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        };
    }

    default h onError(h h0, p p0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(p0, "errorHandler");
        return j.onEach(h0, new p(null) {
            final p $errorHandler;
            Object L$0;
            Object L$1;
            int label;

            {
                this.$errorHandler = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.onError.1(this.$errorHandler, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((CafeAsyncState)object0), ((d)object1));
            }

            public final Object invoke(CafeAsyncState cafeAsyncState0, d d0) {
                return ((net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.onError.1)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(cafeAsyncState0 instanceof Error) {
                            OcafeError ocafeError0 = ((Error)cafeAsyncState0).getError();
                            if(ocafeError0 instanceof Api) {
                                this.L$0 = cafeAsyncState0;
                                this.L$1 = null;
                                this.label = 1;
                                object0 = this.$errorHandler.invoke(ocafeError0, this);
                                if(object0 == object1) {
                                    return object1;
                                }
                                goto label_16;
                            }
                        }
                        break;
                    }
                    case 1: {
                        OcafeError ocafeError1 = (OcafeError)this.L$1;
                        kotlin.r.throwOnFailure(object0);
                    label_16:
                        if(((Boolean)object0).booleanValue()) {
                            ((Error)cafeAsyncState0).setConsumed(true);
                        }
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        });
    }

    default h onStart(h h0, l l0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(l0, "block");
        return j.onEach(h0, new p(null) {
            final l $block;
            Object L$0;
            int label;

            {
                this.$block = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.onStart.1(this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((CafeAsyncState)object0), ((d)object1));
            }

            public final Object invoke(CafeAsyncState cafeAsyncState0, d d0) {
                return ((net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.onStart.1)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(cafeAsyncState0 instanceof Loading) {
                            this.L$0 = null;
                            this.label = 1;
                            if(this.$block.invoke(this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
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
        });
    }

    default h onSuccess(h h0, p p0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(p0, "block");
        return j.onEach(h0, new p(null) {
            final p $block;
            Object L$0;
            int label;

            {
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.onSuccess.1(this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((CafeAsyncState)object0), ((d)object1));
            }

            public final Object invoke(CafeAsyncState cafeAsyncState0, d d0) {
                return ((net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.onSuccess.1)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(cafeAsyncState0 instanceof Success) {
                            Object object2 = ((Success)cafeAsyncState0).getData();
                            this.L$0 = null;
                            this.label = 1;
                            if(this.$block.invoke(object2, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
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
        });
    }

    default h showLoading(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        return j.onEach(h0, new p(null) {
            Object L$0;
            int label;

            {
                CafeAsyncStateFlow.this = cafeAsyncStateFlow0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.showLoading.1(CafeAsyncStateFlow.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((CafeAsyncState)object0), ((d)object1));
            }

            public final Object invoke(CafeAsyncState cafeAsyncState0, d d0) {
                return ((net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.showLoading.1)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        t t0 = CafeAsyncStateFlow.this.getShowLoadingDialog();
                        this.L$0 = null;
                        this.label = 1;
                        return CafeAsyncStateFlow.this.emit(t0, O7.a.boxBoolean(cafeAsyncState0 instanceof Loading), this) == object1 ? object1 : L.INSTANCE;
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
        });
    }

    default Object success(h h0, d d0) {
        return CafeAsyncStateFlow.success$suspendImpl(this, h0, d0);
    }

    static Object success$suspendImpl(CafeAsyncStateFlow cafeAsyncStateFlow0, h h0, d d0) {
        net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.1 cafeAsyncStateFlow$success$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.1) {
            cafeAsyncStateFlow$success$10 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.1)d0;
            int v = cafeAsyncStateFlow$success$10.label;
            if((v & 0x80000000) == 0) {
                cafeAsyncStateFlow$success$10 = new ContinuationImpl(cafeAsyncStateFlow0, d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        CafeAsyncStateFlow.this = cafeAsyncStateFlow0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CafeAsyncStateFlow.success$suspendImpl(CafeAsyncStateFlow.this, null, this);
                    }
                };
            }
            else {
                cafeAsyncStateFlow$success$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeAsyncStateFlow$success$10 = new ContinuationImpl(cafeAsyncStateFlow0, d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    CafeAsyncStateFlow.this = cafeAsyncStateFlow0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CafeAsyncStateFlow.success$suspendImpl(CafeAsyncStateFlow.this, null, this);
                }
            };
        }
        Object object0 = cafeAsyncStateFlow$success$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(cafeAsyncStateFlow$success$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.suspendImpl..inlined.filterIsInstance.1 cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$10 = new h(h0) {
                    final h $this_unsafeTransform$inlined;

                    {
                        this.$this_unsafeTransform$inlined = h0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.h
                    public Object collect(i i0, d d0) {
                        net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.suspendImpl..inlined.filterIsInstance.1.2 cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$20 = new i() {
                            final i $this_unsafeFlow;

                            {
                                this.$this_unsafeFlow = i0;
                                super();
                            }

                            @Override  // kotlinx.coroutines.flow.i
                            public final Object emit(Object object0, d d0) {
                                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.suspendImpl..inlined.filterIsInstance.1.2.1 cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10;
                                if(d0 instanceof net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.suspendImpl..inlined.filterIsInstance.1.2.1) {
                                    cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.suspendImpl..inlined.filterIsInstance.1.2.1)d0;
                                    int v = cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10.label;
                                    if((v & 0x80000000) == 0) {
                                        cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10 = new ContinuationImpl(d0) {
                                            int I$0;
                                            Object L$0;
                                            Object L$1;
                                            Object L$2;
                                            Object L$3;
                                            int label;
                                            Object result;

                                            {
                                                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.suspendImpl..inlined.filterIsInstance.1.2.this = cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$20;
                                                super(d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                this.result = object0;
                                                this.label |= 0x80000000;
                                                return net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.suspendImpl..inlined.filterIsInstance.1.2.this.emit(null, this);
                                            }
                                        };
                                    }
                                    else {
                                        cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10.label = v ^ 0x80000000;
                                    }
                                }
                                else {
                                    cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10 = new ContinuationImpl(d0) {
                                        int I$0;
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
                                        Object L$3;
                                        int label;
                                        Object result;

                                        {
                                            net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.suspendImpl..inlined.filterIsInstance.1.2.this = cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$20;
                                            super(d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            this.result = object0;
                                            this.label |= 0x80000000;
                                            return net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.suspendImpl..inlined.filterIsInstance.1.2.this.emit(null, this);
                                        }
                                    };
                                }
                                Object object1 = cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10.result;
                                Object object2 = a.getCOROUTINE_SUSPENDED();
                                switch(cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object1);
                                        i i0 = this.$this_unsafeFlow;
                                        if(object0 instanceof Success) {
                                            cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10.L$0 = null;
                                            cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10.L$1 = null;
                                            cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10.L$2 = null;
                                            cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10.L$3 = null;
                                            cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10.I$0 = 0;
                                            cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10.label = 1;
                                            if(i0.emit(object0, cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10) == object2) {
                                                return object2;
                                            }
                                        }
                                        return L.INSTANCE;
                                    }
                                    case 1: {
                                        i i1 = (i)cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10.L$3;
                                        net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.suspendImpl..inlined.filterIsInstance.1.2.1 cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$11 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.success.suspendImpl..inlined.filterIsInstance.1.2.1)cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$2$10.L$1;
                                        kotlin.r.throwOnFailure(object1);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        Object object0 = this.$this_unsafeTransform$inlined.collect(cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$1$20, d0);
                        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
                    }
                };
                cafeAsyncStateFlow$success$10.L$0 = null;
                cafeAsyncStateFlow$success$10.L$1 = null;
                cafeAsyncStateFlow$success$10.label = 1;
                object0 = j.first(cafeAsyncStateFlow$success$suspendImpl$$inlined$filterIsInstance$10, cafeAsyncStateFlow$success$10);
                return object0 == object1 ? object1 : ((Success)object0).getData();
            }
            case 1: {
                h h1 = (h)cafeAsyncStateFlow$success$10.L$1;
                CafeAsyncStateFlow cafeAsyncStateFlow1 = (CafeAsyncStateFlow)cafeAsyncStateFlow$success$10.L$0;
                kotlin.r.throwOnFailure(object0);
                return ((Success)object0).getData();
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    default h transformIfSuccess(h h0, q q0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(q0, "transform");
        return j.flow(new p(null, q0) {
            final h $this_transform;
            final q $transform$inlined;
            private Object L$0;
            int label;

            {
                this.$this_transform = h0;
                this.$transform$inlined = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.transformIfSuccess..inlined.transform.1(this.$this_transform, d0, this.$transform$inlined);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.transformIfSuccess..inlined.transform.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.transformIfSuccess..inlined.transform.1.1 cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$10 = new i(this.$transform$inlined) {
                            final i $$this$flow;
                            final q $transform$inlined;

                            {
                                this.$transform$inlined = q0;
                                this.$$this$flow = i0;
                                super();
                            }

                            @Override  // kotlinx.coroutines.flow.i
                            public final Object emit(Object object0, d d0) {
                                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.transformIfSuccess..inlined.transform.1.1.1 cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10;
                                if(d0 instanceof net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.transformIfSuccess..inlined.transform.1.1.1) {
                                    cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.transformIfSuccess..inlined.transform.1.1.1)d0;
                                    int v = cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.label;
                                    if((v & 0x80000000) == 0) {
                                        cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10 = new ContinuationImpl(d0) {
                                            int I$0;
                                            Object L$0;
                                            Object L$1;
                                            Object L$2;
                                            Object L$3;
                                            int label;
                                            Object result;

                                            {
                                                net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.transformIfSuccess..inlined.transform.1.1.this = cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$10;
                                                super(d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                this.result = object0;
                                                this.label |= 0x80000000;
                                                return net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.transformIfSuccess..inlined.transform.1.1.this.emit(null, this);
                                            }
                                        };
                                    }
                                    else {
                                        cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.label = v ^ 0x80000000;
                                    }
                                }
                                else {
                                    cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10 = new ContinuationImpl(d0) {
                                        int I$0;
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
                                        Object L$3;
                                        int label;
                                        Object result;

                                        {
                                            net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.transformIfSuccess..inlined.transform.1.1.this = cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$10;
                                            super(d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            this.result = object0;
                                            this.label |= 0x80000000;
                                            return net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow.transformIfSuccess..inlined.transform.1.1.this.emit(null, this);
                                        }
                                    };
                                }
                                Object object1 = cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.result;
                                Object object2 = a.getCOROUTINE_SUSPENDED();
                                switch(cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object1);
                                        i i0 = this.$$this$flow;
                                        if(((CafeAsyncState)object0) instanceof Success) {
                                            Object object3 = ((Success)(((CafeAsyncState)object0))).getData();
                                            cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.L$0 = null;
                                            cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.L$1 = null;
                                            cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.L$2 = O7.i.nullOutSpilledVariable(((CafeAsyncState)object0));
                                            cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.L$3 = null;
                                            cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.I$0 = 0;
                                            cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.label = 1;
                                            if(this.$transform$inlined.invoke(i0, object3, cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10) == object2) {
                                                return object2;
                                            }
                                        }
                                        else {
                                            cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.L$0 = null;
                                            cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.L$1 = null;
                                            cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.L$2 = O7.i.nullOutSpilledVariable(((CafeAsyncState)object0));
                                            cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.L$3 = null;
                                            cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.I$0 = 0;
                                            cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.label = 2;
                                            if(i0.emit(((CafeAsyncState)object0), cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10) == object2) {
                                                return object2;
                                            }
                                        }
                                        return L.INSTANCE;
                                    }
                                    case 1: 
                                    case 2: {
                                        i i1 = (i)cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.L$3;
                                        CafeAsyncState cafeAsyncState0 = (CafeAsyncState)cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.L$2;
                                        d d1 = (d)cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$1$10.L$1;
                                        kotlin.r.throwOnFailure(object1);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.L$0 = null;
                        this.label = 1;
                        return this.$this_transform.collect(cafeAsyncStateFlow$transformIfSuccess$$inlined$transform$1$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        i i0 = (i)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    default boolean tryEmit(r r0, Object object0) {
        return CafeFlow.super.tryEmit(r0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    default boolean tryEmit(t t0, Object object0) {
        return CafeFlow.super.tryEmit(t0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    default Object update(e0 e00, p p0, d d0) {
        return CafeFlow.super.update(e00, p0, d0);
    }
}

