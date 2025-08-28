package kotlinx.coroutines.channels;

import U7.p;
import Z7.B;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.D0;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.b;
import kotlinx.coroutines.c;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.x0;

public abstract class TickerChannelsKt {
    public static final Object access$fixedDelayTicker(long v, long v1, C c0, d d0) {
        C c1;
        TickerChannelsKt.fixedDelayTicker.1 tickerChannelsKt$fixedDelayTicker$10;
        if(d0 instanceof TickerChannelsKt.fixedDelayTicker.1) {
            tickerChannelsKt$fixedDelayTicker$10 = (TickerChannelsKt.fixedDelayTicker.1)d0;
            int v2 = tickerChannelsKt$fixedDelayTicker$10.label;
            if((v2 & 0x80000000) == 0) {
                tickerChannelsKt$fixedDelayTicker$10 = new TickerChannelsKt.fixedDelayTicker.1(d0);
            }
            else {
                tickerChannelsKt$fixedDelayTicker$10.label = v2 ^ 0x80000000;
            }
        }
        else {
            tickerChannelsKt$fixedDelayTicker$10 = new TickerChannelsKt.fixedDelayTicker.1(d0);
        }
        Object object0 = tickerChannelsKt$fixedDelayTicker$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(tickerChannelsKt$fixedDelayTicker$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                tickerChannelsKt$fixedDelayTicker$10.L$0 = c0;
                tickerChannelsKt$fixedDelayTicker$10.J$0 = v;
                tickerChannelsKt$fixedDelayTicker$10.label = 1;
                if(DelayKt.delay(v1, tickerChannelsKt$fixedDelayTicker$10) != object1) {
                    goto label_31;
                }
                break;
            }
            case 1: {
                v = tickerChannelsKt$fixedDelayTicker$10.J$0;
                c0 = (C)tickerChannelsKt$fixedDelayTicker$10.L$0;
                r.throwOnFailure(object0);
                goto label_31;
            }
            case 2: {
                v = tickerChannelsKt$fixedDelayTicker$10.J$0;
                c1 = (C)tickerChannelsKt$fixedDelayTicker$10.L$0;
                r.throwOnFailure(object0);
                goto label_36;
            }
            case 3: {
                v = tickerChannelsKt$fixedDelayTicker$10.J$0;
                c1 = (C)tickerChannelsKt$fixedDelayTicker$10.L$0;
                r.throwOnFailure(object0);
                while(true) {
                    c0 = c1;
                label_31:
                    tickerChannelsKt$fixedDelayTicker$10.L$0 = c0;
                    tickerChannelsKt$fixedDelayTicker$10.J$0 = v;
                    tickerChannelsKt$fixedDelayTicker$10.label = 2;
                    if(c0.send(L.INSTANCE, tickerChannelsKt$fixedDelayTicker$10) == object1) {
                        break alab1;
                    }
                    c1 = c0;
                label_36:
                    tickerChannelsKt$fixedDelayTicker$10.L$0 = c1;
                    tickerChannelsKt$fixedDelayTicker$10.J$0 = v;
                    tickerChannelsKt$fixedDelayTicker$10.label = 3;
                    if(DelayKt.delay(v, tickerChannelsKt$fixedDelayTicker$10) != object1) {
                        continue;
                    }
                    break alab1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    }

    public static final Object access$fixedPeriodTicker(long v, long v1, C c0, d d0) {
        C c1;
        long v4;
        long v3;
        long v5;
        long v8;
        C c3;
        long v6;
        TickerChannelsKt.fixedPeriodTicker.1 tickerChannelsKt$fixedPeriodTicker$10;
        if(d0 instanceof TickerChannelsKt.fixedPeriodTicker.1) {
            tickerChannelsKt$fixedPeriodTicker$10 = (TickerChannelsKt.fixedPeriodTicker.1)d0;
            int v2 = tickerChannelsKt$fixedPeriodTicker$10.label;
            if((v2 & 0x80000000) == 0) {
                tickerChannelsKt$fixedPeriodTicker$10 = new TickerChannelsKt.fixedPeriodTicker.1(d0);
            }
            else {
                tickerChannelsKt$fixedPeriodTicker$10.label = v2 ^ 0x80000000;
            }
        }
        else {
            tickerChannelsKt$fixedPeriodTicker$10 = new TickerChannelsKt.fixedPeriodTicker.1(d0);
        }
        Object object0 = tickerChannelsKt$fixedPeriodTicker$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(tickerChannelsKt$fixedPeriodTicker$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                b b0 = c.a;
                long v9 = (b0 == null ? System.nanoTime() : b0.nanoTime()) + x0.delayToNanos(v1);
                c3 = c0;
                tickerChannelsKt$fixedPeriodTicker$10.L$0 = c3;
                tickerChannelsKt$fixedPeriodTicker$10.J$0 = v;
                tickerChannelsKt$fixedPeriodTicker$10.J$1 = v9;
                tickerChannelsKt$fixedPeriodTicker$10.label = 1;
                if(DelayKt.delay(v1, tickerChannelsKt$fixedPeriodTicker$10) != object1) {
                    v6 = v9;
                    v8 = x0.delayToNanos(v);
                    while(true) {
                    label_46:
                        long v10 = v6 + v8;
                        tickerChannelsKt$fixedPeriodTicker$10.L$0 = c3;
                        tickerChannelsKt$fixedPeriodTicker$10.J$0 = v10;
                        tickerChannelsKt$fixedPeriodTicker$10.J$1 = v8;
                        tickerChannelsKt$fixedPeriodTicker$10.label = 2;
                        if(c3.send(L.INSTANCE, tickerChannelsKt$fixedPeriodTicker$10) == object1) {
                            break;
                        }
                        c1 = c3;
                        v3 = v8;
                        v4 = v10;
                    label_55:
                        b b1 = c.a;
                        long v11 = b1 == null ? System.nanoTime() : b1.nanoTime();
                        long v12 = B.coerceAtLeast(v4 - v11, 0L);
                        if(v12 == 0L && v3 != 0L) {
                            long v13 = v3 - (v11 - v4) % v3;
                            v5 = v11 + v13;
                            tickerChannelsKt$fixedPeriodTicker$10.L$0 = c1;
                            tickerChannelsKt$fixedPeriodTicker$10.J$0 = v5;
                            tickerChannelsKt$fixedPeriodTicker$10.J$1 = v3;
                            tickerChannelsKt$fixedPeriodTicker$10.label = 3;
                            if(DelayKt.delay(v13 / 1000000L, tickerChannelsKt$fixedPeriodTicker$10) == object1) {
                                return object1;
                            }
                        label_67:
                            v6 = v5;
                        }
                        else {
                            tickerChannelsKt$fixedPeriodTicker$10.L$0 = c1;
                            tickerChannelsKt$fixedPeriodTicker$10.J$0 = v4;
                            tickerChannelsKt$fixedPeriodTicker$10.J$1 = v3;
                            tickerChannelsKt$fixedPeriodTicker$10.label = 4;
                            if(DelayKt.delay(v12 / 1000000L, tickerChannelsKt$fixedPeriodTicker$10) == object1) {
                                break;
                            }
                        label_76:
                            v6 = v4;
                        }
                        v8 = v3;
                        c3 = c1;
                    }
                }
                break;
            }
            case 1: {
                v6 = tickerChannelsKt$fixedPeriodTicker$10.J$1;
                long v7 = tickerChannelsKt$fixedPeriodTicker$10.J$0;
                C c2 = (C)tickerChannelsKt$fixedPeriodTicker$10.L$0;
                r.throwOnFailure(object0);
                c3 = c2;
                v8 = x0.delayToNanos(v7);
                goto label_46;
            }
            case 2: {
                v3 = tickerChannelsKt$fixedPeriodTicker$10.J$1;
                v4 = tickerChannelsKt$fixedPeriodTicker$10.J$0;
                c1 = (C)tickerChannelsKt$fixedPeriodTicker$10.L$0;
                r.throwOnFailure(object0);
                goto label_55;
            }
            case 3: {
                v3 = tickerChannelsKt$fixedPeriodTicker$10.J$1;
                v5 = tickerChannelsKt$fixedPeriodTicker$10.J$0;
                c1 = (C)tickerChannelsKt$fixedPeriodTicker$10.L$0;
                r.throwOnFailure(object0);
                goto label_67;
            }
            case 4: {
                v3 = tickerChannelsKt$fixedPeriodTicker$10.J$1;
                v4 = tickerChannelsKt$fixedPeriodTicker$10.J$0;
                c1 = (C)tickerChannelsKt$fixedPeriodTicker$10.L$0;
                r.throwOnFailure(object0);
                goto label_76;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    }

    public static final A ticker(long v, long v1, m m0, TickerMode tickerMode0) {
        if(Long.compare(v, 0L) < 0) {
            throw new IllegalArgumentException(androidx.compose.ui.contentcapture.a.j(v, "Expected non-negative delay, but has ", " ms").toString());
        }
        if(v1 < 0L) {
            throw new IllegalArgumentException(androidx.compose.ui.contentcapture.a.j(v1, "Expected non-negative initial delay, but has ", " ms").toString());
        }
        m m1 = j0.getUnconfined().plus(m0);
        kotlinx.coroutines.channels.TickerChannelsKt.ticker.3 tickerChannelsKt$ticker$30 = new p(tickerMode0, v, v1, null) {
            final long $delayMillis;
            final long $initialDelayMillis;
            final TickerMode $mode;
            private Object L$0;
            int label;

            {
                this.$mode = tickerMode0;
                this.$delayMillis = v;
                this.$initialDelayMillis = v1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.TickerChannelsKt.ticker.3(this.$mode, this.$delayMillis, this.$initialDelayMillis, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.TickerChannelsKt.ticker.3)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = (y)this.L$0;
                        switch(D.$EnumSwitchMapping$0[this.$mode.ordinal()]) {
                            case 1: {
                                C c0 = y0.getChannel();
                                this.label = 1;
                                if(TickerChannelsKt.access$fixedPeriodTicker(this.$delayMillis, this.$initialDelayMillis, c0, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 2: {
                                C c1 = y0.getChannel();
                                this.label = 2;
                                if(TickerChannelsKt.access$fixedDelayTicker(this.$delayMillis, this.$initialDelayMillis, c1, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            default: {
                                return L.INSTANCE;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        return ProduceKt.produce(D0.INSTANCE, m1, 0, tickerChannelsKt$ticker$30);
    }

    public static A ticker$default(long v, long v1, m m0, TickerMode tickerMode0, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = v;
        }
        if((v2 & 4) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v2 & 8) != 0) {
            tickerMode0 = TickerMode.FIXED_PERIOD;
        }
        return TickerChannelsKt.ticker(v, v1, m0, tickerMode0);
    }
}

