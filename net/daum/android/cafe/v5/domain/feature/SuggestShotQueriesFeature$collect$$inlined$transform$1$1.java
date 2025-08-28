package net.daum.android.cafe.v5.domain.feature;

import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;

public final class SuggestShotQueriesFeature.collect..inlined.transform.1.1 implements i {
    public final i b;
    public final SuggestShotQueriesFeature c;

    public SuggestShotQueriesFeature.collect..inlined.transform.1.1(i i0, SuggestShotQueriesFeature suggestShotQueriesFeature0) {
        this.c = suggestShotQueriesFeature0;
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        i i3;
        int v3;
        String s2;
        int v1;
        String s1;
        Object object3;
        i i1;
        net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect..inlined.transform.1.1.1 suggestShotQueriesFeature$collect$$inlined$transform$1$1$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect..inlined.transform.1.1.1) {
            suggestShotQueriesFeature$collect$$inlined$transform$1$1$10 = (net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect..inlined.transform.1.1.1)d0;
            int v = suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.label;
            if((v & 0x80000000) == 0) {
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    int label;
                    Object result;

                    {
                        SuggestShotQueriesFeature.collect..inlined.transform.1.1.this = suggestShotQueriesFeature$collect$$inlined$transform$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SuggestShotQueriesFeature.collect..inlined.transform.1.1.this.emit(null, this);
                    }
                };
            }
            else {
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.label = v ^ 0x80000000;
            }
        }
        else {
            suggestShotQueriesFeature$collect$$inlined$transform$1$1$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                int label;
                Object result;

                {
                    SuggestShotQueriesFeature.collect..inlined.transform.1.1.this = suggestShotQueriesFeature$collect$$inlined$transform$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SuggestShotQueriesFeature.collect..inlined.transform.1.1.this.emit(null, this);
                }
            };
        }
        Object object1 = suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$0 = null;
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$1 = null;
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$2 = (String)object0;
                i1 = this.b;
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$3 = i1;
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.I$0 = 0;
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.label = 1;
                object3 = SuggestShotQueriesFeature.access$getGetSuggestShotQueriesUseCase$p(this.c).invoke(((String)object0), suggestShotQueriesFeature$collect$$inlined$transform$1$1$10);
                if(object3 == object2) {
                    return object2;
                }
                s1 = (String)object0;
                v1 = 0;
                goto label_42;
            }
            case 1: {
                int v2 = suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.I$0;
                i i2 = (i)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$3;
                s1 = (String)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$2;
                d d2 = (d)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$1;
                r.throwOnFailure(object1);
                v1 = v2;
                i1 = i2;
                object3 = object1;
            label_42:
                net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect.lambda.1..inlined.firstState.1 suggestShotQueriesFeature$collect$lambda$1$$inlined$firstState$10 = new net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect.lambda.1..inlined.firstState.1(null);
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$0 = null;
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$1 = null;
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$2 = s1;
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$3 = i1;
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$4 = O7.i.nullOutSpilledVariable(((h)object3));
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$5 = null;
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.I$0 = v1;
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.I$1 = 0;
                suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.label = 2;
                Object object4 = j.first(((h)object3), suggestShotQueriesFeature$collect$lambda$1$$inlined$firstState$10, suggestShotQueriesFeature$collect$$inlined$transform$1$1$10);
                if(object4 == object2) {
                    return object2;
                }
                s2 = s1;
                v3 = v1;
                object1 = object4;
                i3 = i1;
                break;
            }
            case 2: {
                v3 = suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.I$0;
                net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect..inlined.transform.1.1.1 suggestShotQueriesFeature$collect$$inlined$transform$1$1$11 = (net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature.collect..inlined.transform.1.1.1)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$5;
                h h0 = (h)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$4;
                i3 = (i)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$3;
                s2 = (String)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$2;
                d d3 = (d)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$1;
                r.throwOnFailure(object1);
                break;
            }
            case 3: {
                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$5;
                List list0 = (List)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$4;
                i i0 = (i)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$3;
                String s = (String)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$2;
                d d1 = (d)suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        net.daum.android.cafe.v5.domain.feature.r r0 = new net.daum.android.cafe.v5.domain.feature.r(s2, (CafeAsyncStateKt.isSuccess(((CafeAsyncState)object1)) ? ((List)((Success)(((CafeAsyncState)object1))).getData()) : h0.emptyList()));
        suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$0 = null;
        suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$1 = null;
        suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$2 = null;
        suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$3 = null;
        suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$4 = null;
        suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.L$5 = O7.i.nullOutSpilledVariable(((CafeAsyncState)object1));
        suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.I$0 = v3;
        suggestShotQueriesFeature$collect$$inlined$transform$1$1$10.label = 3;
        return i3.emit(r0, suggestShotQueriesFeature$collect$$inlined$transform$1$1$10) == object2 ? object2 : L.INSTANCE;
    }
}

