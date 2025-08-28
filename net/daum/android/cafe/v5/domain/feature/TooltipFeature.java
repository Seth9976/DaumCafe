package net.daum.android.cafe.v5.domain.feature;

import java.time.Instant;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.v5.data.local.CafeDataStore;

public final class TooltipFeature {
    public static final int $stable = 8;
    public final CafeDataStore a;

    public TooltipFeature(CafeDataStore cafeDataStore0) {
        A.checkNotNullParameter(cafeDataStore0, "dataStore");
        super();
        this.a = cafeDataStore0;
    }

    public final Object isShowTooltipFlow(s s0, d d0) {
        Instant instant1;
        s s1;
        net.daum.android.cafe.v5.domain.feature.TooltipFeature.isShowTooltipFlow.1 tooltipFeature$isShowTooltipFlow$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.feature.TooltipFeature.isShowTooltipFlow.1) {
            tooltipFeature$isShowTooltipFlow$10 = (net.daum.android.cafe.v5.domain.feature.TooltipFeature.isShowTooltipFlow.1)d0;
            int v = tooltipFeature$isShowTooltipFlow$10.label;
            if((v & 0x80000000) == 0) {
                tooltipFeature$isShowTooltipFlow$10 = new ContinuationImpl(d0) {
                    long J$0;
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        TooltipFeature.this = tooltipFeature0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TooltipFeature.this.isShowTooltipFlow(null, this);
                    }
                };
            }
            else {
                tooltipFeature$isShowTooltipFlow$10.label = v ^ 0x80000000;
            }
        }
        else {
            tooltipFeature$isShowTooltipFlow$10 = new ContinuationImpl(d0) {
                long J$0;
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    TooltipFeature.this = tooltipFeature0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TooltipFeature.this.isShowTooltipFlow(null, this);
                }
            };
        }
        Object object0 = tooltipFeature$isShowTooltipFlow$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        boolean z = false;
        CafeDataStore cafeDataStore0 = this.a;
        switch(tooltipFeature$isShowTooltipFlow$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = cafeDataStore0.getFirstTooltipClickedTime(s0.getFirst());
                s1 = s0;
                tooltipFeature$isShowTooltipFlow$10.L$0 = s1;
                tooltipFeature$isShowTooltipFlow$10.label = 1;
                object0 = j.first(h0, tooltipFeature$isShowTooltipFlow$10);
                if(object0 == object1) {
                    return object1;
                }
                goto label_25;
            }
            case 1: {
                s1 = (s)tooltipFeature$isShowTooltipFlow$10.L$0;
                r.throwOnFailure(object0);
            label_25:
                long v1 = ((Number)object0).longValue();
                Instant instant0 = Instant.now();
                if(v1 == 0L) {
                    return O7.a.boxBoolean(true);
                }
                if(instant0.getEpochSecond() - v1 > ((long)K.ONE_WEEK_SECONDS)) {
                    return O7.a.boxBoolean(false);
                }
                h h1 = cafeDataStore0.getLastTooltipSeenTimePerDay(s1.getLast());
                tooltipFeature$isShowTooltipFlow$10.L$0 = null;
                tooltipFeature$isShowTooltipFlow$10.L$1 = instant0;
                tooltipFeature$isShowTooltipFlow$10.J$0 = v1;
                tooltipFeature$isShowTooltipFlow$10.label = 2;
                Object object2 = j.first(h1, tooltipFeature$isShowTooltipFlow$10);
                if(object2 == object1) {
                    return object1;
                }
                instant1 = instant0;
                object0 = object2;
                break;
            }
            case 2: {
                instant1 = (Instant)tooltipFeature$isShowTooltipFlow$10.L$1;
                s s2 = (s)tooltipFeature$isShowTooltipFlow$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(instant1.getEpochSecond() - ((Number)object0).longValue() > ((long)K.ONE_DAY_SECONDS)) {
            z = true;
        }
        return O7.a.boxBoolean(z);
    }

    public final Object setFirstTooltipShownToday(s s0, d d0) {
        s s2;
        Instant instant1;
        long v1;
        s s3;
        long v2;
        s s4;
        net.daum.android.cafe.v5.domain.feature.TooltipFeature.setFirstTooltipShownToday.1 tooltipFeature$setFirstTooltipShownToday$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.feature.TooltipFeature.setFirstTooltipShownToday.1) {
            tooltipFeature$setFirstTooltipShownToday$10 = (net.daum.android.cafe.v5.domain.feature.TooltipFeature.setFirstTooltipShownToday.1)d0;
            int v = tooltipFeature$setFirstTooltipShownToday$10.label;
            if((v & 0x80000000) == 0) {
                tooltipFeature$setFirstTooltipShownToday$10 = new ContinuationImpl(d0) {
                    long J$0;
                    long J$1;
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        TooltipFeature.this = tooltipFeature0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TooltipFeature.this.setFirstTooltipShownToday(null, this);
                    }
                };
            }
            else {
                tooltipFeature$setFirstTooltipShownToday$10.label = v ^ 0x80000000;
            }
        }
        else {
            tooltipFeature$setFirstTooltipShownToday$10 = new ContinuationImpl(d0) {
                long J$0;
                long J$1;
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    TooltipFeature.this = tooltipFeature0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TooltipFeature.this.setFirstTooltipShownToday(null, this);
                }
            };
        }
        Object object0 = tooltipFeature$setFirstTooltipShownToday$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        CafeDataStore cafeDataStore0 = this.a;
        switch(tooltipFeature$setFirstTooltipShownToday$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Instant instant2 = Instant.now();
                h h0 = cafeDataStore0.getFirstTooltipClickedTime(s0.getFirst());
                tooltipFeature$setFirstTooltipShownToday$10.L$0 = s0;
                tooltipFeature$setFirstTooltipShownToday$10.L$1 = instant2;
                tooltipFeature$setFirstTooltipShownToday$10.label = 1;
                Object object2 = j.first(h0, tooltipFeature$setFirstTooltipShownToday$10);
                if(object2 == object1) {
                    return object1;
                }
                s4 = s0;
                instant1 = instant2;
                object0 = object2;
                break;
            }
            case 1: {
                instant1 = (Instant)tooltipFeature$setFirstTooltipShownToday$10.L$1;
                s4 = (s)tooltipFeature$setFirstTooltipShownToday$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                v2 = tooltipFeature$setFirstTooltipShownToday$10.J$0;
                instant1 = (Instant)tooltipFeature$setFirstTooltipShownToday$10.L$1;
                s3 = (s)tooltipFeature$setFirstTooltipShownToday$10.L$0;
                r.throwOnFailure(object0);
                goto label_57;
            }
            case 3: {
                v1 = tooltipFeature$setFirstTooltipShownToday$10.J$0;
                instant1 = (Instant)tooltipFeature$setFirstTooltipShownToday$10.L$1;
                s2 = (s)tooltipFeature$setFirstTooltipShownToday$10.L$0;
                r.throwOnFailure(object0);
                goto label_67;
            }
            case 4: {
                Instant instant0 = (Instant)tooltipFeature$setFirstTooltipShownToday$10.L$1;
                s s1 = (s)tooltipFeature$setFirstTooltipShownToday$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        long v3 = ((Number)object0).longValue();
        if(v3 == 0L) {
            long v4 = instant1.getEpochSecond();
            tooltipFeature$setFirstTooltipShownToday$10.L$0 = s4;
            tooltipFeature$setFirstTooltipShownToday$10.L$1 = instant1;
            tooltipFeature$setFirstTooltipShownToday$10.J$0 = 0L;
            tooltipFeature$setFirstTooltipShownToday$10.label = 2;
            if(cafeDataStore0.setFirstTooltipClickedTime(s4.getFirst(), v4, tooltipFeature$setFirstTooltipShownToday$10) == object1) {
                return object1;
            }
        }
        else if(instant1.getEpochSecond() - v3 > ((long)K.ONE_WEEK_SECONDS)) {
            return L.INSTANCE;
        }
        s3 = s4;
        v2 = v3;
    label_57:
        h h1 = cafeDataStore0.getLastTooltipSeenTimePerDay(s3.getLast());
        tooltipFeature$setFirstTooltipShownToday$10.L$0 = s3;
        tooltipFeature$setFirstTooltipShownToday$10.L$1 = instant1;
        tooltipFeature$setFirstTooltipShownToday$10.J$0 = v2;
        tooltipFeature$setFirstTooltipShownToday$10.label = 3;
        object0 = j.first(h1, tooltipFeature$setFirstTooltipShownToday$10);
        if(object0 == object1) {
            return object1;
        }
        v1 = v2;
        s2 = s3;
    label_67:
        long v5 = ((Number)object0).longValue();
        if(instant1.getEpochSecond() - v5 > ((long)K.ONE_DAY_SECONDS)) {
            long v6 = instant1.getEpochSecond();
            tooltipFeature$setFirstTooltipShownToday$10.L$0 = null;
            tooltipFeature$setFirstTooltipShownToday$10.L$1 = null;
            tooltipFeature$setFirstTooltipShownToday$10.J$0 = v1;
            tooltipFeature$setFirstTooltipShownToday$10.J$1 = v5;
            tooltipFeature$setFirstTooltipShownToday$10.label = 4;
            return cafeDataStore0.setLastTooltipSeenTimePerDay(s2.getLast(), v6, tooltipFeature$setFirstTooltipShownToday$10) == object1 ? object1 : L.INSTANCE;
        }
        return L.INSTANCE;
    }
}

