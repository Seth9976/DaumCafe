package net.daum.android.cafe.v5.domain.feature;

import Kc.b;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.domain.model.CheckCreateOtableLimitModel;
import net.daum.android.cafe.v5.domain.model.ErrorHandleParam;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.ErrorHandlerList;
import net.daum.android.cafe.v5.presentation.base.I;
import net.daum.android.cafe.v5.presentation.model.CheckCreateOtableLimit;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;

public final class CheckCreateTableFeature extends a implements CafeFlow {
    public static final int $stable = 8;
    public final b b;
    public final T c;
    public final c d;

    public CheckCreateTableFeature(b b0, T t0) {
        A.checkNotNullParameter(b0, "checkCreateOtableLimitUseCase");
        A.checkNotNullParameter(t0, "ocafeUserStatusRepository");
        super();
        this.b = b0;
        this.c = t0;
        this.d = c.Companion.create();
    }

    public static final Object access$checkLimitPolicy$handleAuthError(T t0, Api ocafeError$Api0, d d0) {
        return O7.a.boxBoolean(t0.handleAuthError(ocafeError$Api0));
    }

    public final Object checkLimitPolicy(d d0) {
        Object object0 = this.collectWithState(this.onSuccess(this.onError(this.showLoading(this.b.invoke()), new ErrorHandlerList(new p[]{new p() {
            {
                super(2, object0, T.class, "handleAuthError", "handleAuthError(Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;)Z", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, d d0) {
                return CheckCreateTableFeature.access$checkLimitPolicy$handleAuthError(((T)this.receiver), ocafeError$Api0, d0);
            }
        }})), new p(null) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                CheckCreateTableFeature.this = checkCreateTableFeature0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.feature.CheckCreateTableFeature.checkLimitPolicy.3(CheckCreateTableFeature.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((CheckCreateOtableLimitModel)object0), ((d)object1));
            }

            public final Object invoke(CheckCreateOtableLimitModel checkCreateOtableLimitModel0, d d0) {
                return ((net.daum.android.cafe.v5.domain.feature.CheckCreateTableFeature.checkLimitPolicy.3)this.create(checkCreateOtableLimitModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                CheckCreateOtableLimitModel checkCreateOtableLimitModel0 = (CheckCreateOtableLimitModel)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        CheckCreateOtableLimit checkCreateOtableLimit0 = CheckCreateOtableLimit.Companion.from(checkCreateOtableLimitModel0);
                        OcafeError ocafeError0 = checkCreateOtableLimit0.toOcafeError();
                        if(ocafeError0 != null) {
                            net.daum.android.cafe.v5.presentation.base.r r0 = CheckCreateTableFeature.this.a().getShowAlertMessageEvent();
                            E e0 = new E(ocafeError0, I.INSTANCE, null, true, 0, 0, 52, null);
                            CheckCreateTableFeature.this.tryEmit(r0, e0);
                            return L.INSTANCE;
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 1;
                        return CheckCreateTableFeature.this.emit(CheckCreateTableFeature.this.d.getReadyToCreateTableEvent(), checkCreateOtableLimit0.getTableCreationLimitPolicy(), this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        OcafeError ocafeError1 = (OcafeError)this.L$2;
                        CheckCreateOtableLimit checkCreateOtableLimit1 = (CheckCreateOtableLimit)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }), new ErrorHandleParam(null, null, true, 3, null), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.domain.feature.a
    public Object getConnectedFlow() {
        return this.d;
    }
}

