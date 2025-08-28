package net.daum.android.cafe.v5.domain.feature;

import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.usecase.shot.GetSuggestShotQueriesUseCase;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.t;

public final class SuggestShotQueriesFeature implements CafeFlow {
    public static final int $stable = 0;
    public static final long API_INTERVAL = 300L;
    public static final p Companion;
    public final GetSuggestShotQueriesUseCase a;
    public final t b;

    static {
        SuggestShotQueriesFeature.Companion = new p(null);
    }

    public SuggestShotQueriesFeature(GetSuggestShotQueriesUseCase getSuggestShotQueriesUseCase0) {
        A.checkNotNullParameter(getSuggestShotQueriesUseCase0, "getSuggestShotQueriesUseCase");
        super();
        this.a = getSuggestShotQueriesUseCase0;
        this.b = CafeFlow.Companion.stateFlow("");
    }

    public static final GetSuggestShotQueriesUseCase access$getGetSuggestShotQueriesUseCase$p(SuggestShotQueriesFeature suggestShotQueriesFeature0) {
        return suggestShotQueriesFeature0.a;
    }

    public final Object collect(U7.p p0, d d0) {
        Object object0 = j.collectLatest(j.flow(new U7.p(null, this) {
            final h $this_transform;
            private Object L$0;
            int label;

            {
                this.$this_transform = h0;
                SuggestShotQueriesFeature.this = suggestShotQueriesFeature0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect..inlined.transform.1(this.$this_transform, d0, SuggestShotQueriesFeature.this);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect..inlined.transform.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        SuggestShotQueriesFeature.collect..inlined.transform.1.1 suggestShotQueriesFeature$collect$$inlined$transform$1$10 = new SuggestShotQueriesFeature.collect..inlined.transform.1.1(((i)this.L$0), SuggestShotQueriesFeature.this);
                        this.L$0 = null;
                        this.label = 1;
                        return this.$this_transform.collect(suggestShotQueriesFeature$collect$$inlined$transform$1$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        i i0 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }), p0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;

        @O7.d(c = "net.daum.android.cafe.v5.domain.base.BaseUseCaseKt$firstState$2", f = "BaseUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n¨\u0006\u0005"}, d2 = {"<anonymous>", "", "T", "it", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "net/daum/android/cafe/v5/domain/base/BaseUseCaseKt$firstState$2"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect.lambda.1..inlined.firstState.1 extends SuspendLambda implements U7.p {
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect.lambda.1..inlined.firstState.1(d d0) {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect.lambda.1..inlined.firstState.1(d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((CafeAsyncState)object0), ((d)object1));
            }

            public final Object invoke(CafeAsyncState cafeAsyncState0, d d0) {
                return ((net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect.lambda.1..inlined.firstState.1)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return cafeAsyncState0 instanceof Success || cafeAsyncState0 instanceof Error ? O7.a.boxBoolean(true) : O7.a.boxBoolean(false);
            }
        }

    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(net.daum.android.cafe.v5.presentation.base.r r0, Object object0, d d0) {
        return CafeFlow.super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(t t0, Object object0, d d0) {
        return CafeFlow.super.emit(t0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object invoke(t t0) {
        return CafeFlow.super.invoke(t0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValue(net.daum.android.cafe.v5.presentation.base.r r0) {
        return CafeFlow.super.lastValue(r0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValueOrNull(net.daum.android.cafe.v5.presentation.base.r r0) {
        return CafeFlow.super.lastValueOrNull(r0);
    }

    public final Object setQuery(String s, d d0) {
        Object object0 = this.emit(this.b, s, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(net.daum.android.cafe.v5.presentation.base.r r0, Object object0) {
        return CafeFlow.super.tryEmit(r0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(t t0, Object object0) {
        return CafeFlow.super.tryEmit(t0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object update(e0 e00, U7.p p0, d d0) {
        return CafeFlow.super.update(e00, p0, d0);
    }
}

