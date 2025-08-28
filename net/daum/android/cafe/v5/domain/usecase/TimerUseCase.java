package net.daum.android.cafe.v5.domain.usecase;

import U7.l;
import U7.p;
import Z7.v;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class TimerUseCase extends BaseUseCase {
    public static final int $stable;

    public TimerUseCase() {
        super();
    }

    public static final long access$getDelayTimeMillis(TimerUseCase timerUseCase0) {
        timerUseCase0.getClass();
        return 10L;
    }

    public static final h access$timer(TimerUseCase timerUseCase0, long v) {
        timerUseCase0.getClass();
        return new o(j.onEach(j.asFlow(new v(0L, v / 10L)), new TimerUseCase.timer.1(timerUseCase0, null)), v / 10L);
    }

    public final h invoke(long v, l l0) {
        A.checkNotNullParameter(l0, "block");
        return j.callbackFlow(new p(this, v, null) {
            final l $block;
            final long $timeMillis;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$block = l0;
                TimerUseCase.this = timerUseCase0;
                this.$timeMillis = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.usecase.TimerUseCase.invoke.1(this.$block, TimerUseCase.this, this.$timeMillis, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.TimerUseCase.invoke.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object3;
                b0 b02;
                y y0 = (y)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        b0 b01 = kotlinx.coroutines.l.async$default(y0, null, null, new p(this.$timeMillis, y0, null) {
                            final y $$this$callbackFlow;
                            final long $timeMillis;
                            int label;

                            {
                                TimerUseCase.this = timerUseCase0;
                                this.$timeMillis = v;
                                this.$$this$callbackFlow = y0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new net.daum.android.cafe.v5.domain.usecase.TimerUseCase.invoke.1.job.1(TimerUseCase.this, this.$timeMillis, this.$$this$callbackFlow, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((net.daum.android.cafe.v5.domain.usecase.TimerUseCase.invoke.1.job.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        h h0 = TimerUseCase.access$timer(TimerUseCase.this, this.$timeMillis);
                                        n n0 = new n(this.$$this$callbackFlow);
                                        this.label = 1;
                                        return h0.collect(n0, this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        }, 3, null);
                        this.L$0 = y0;
                        this.L$1 = b01;
                        this.label = 1;
                        Object object2 = this.$block.invoke(this);
                        if(object2 == object1) {
                            return object1;
                        }
                        b02 = b01;
                        object0 = object2;
                        goto label_21;
                    }
                    case 1: {
                        b0 b03 = (b0)this.L$1;
                        r.throwOnFailure(object0);
                        b02 = b03;
                    label_21:
                        this.L$0 = y0;
                        this.L$1 = null;
                        this.L$2 = object0;
                        this.label = 2;
                        if(b02.await(this) == object1) {
                            return object1;
                        }
                        object3 = object0;
                        break;
                    }
                    case 2: {
                        object3 = this.L$2;
                        b02 = (b0)this.L$1;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 3: {
                        b0 b00 = (b0)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                y0.trySend-JP2dKIU(new k(object3));
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 3;
                return ProduceKt.awaitClose$default(y0, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
            }
        });
    }
}

