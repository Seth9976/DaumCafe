package com.airbnb.lottie.compose;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.channels.t;

public final class LottieRetrySignal {
    public static final int $stable;
    public final k a;
    public final D0 b;

    public LottieRetrySignal() {
        super();
        this.a = n.Channel$default(1, BufferOverflow.DROP_OLDEST, null, 4, null);
        this.b = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }

    public final Object awaitRetry(d d0) {
        LottieRetrySignal lottieRetrySignal0;
        com.airbnb.lottie.compose.LottieRetrySignal.awaitRetry.1 lottieRetrySignal$awaitRetry$10;
        if(d0 instanceof com.airbnb.lottie.compose.LottieRetrySignal.awaitRetry.1) {
            lottieRetrySignal$awaitRetry$10 = (com.airbnb.lottie.compose.LottieRetrySignal.awaitRetry.1)d0;
            int v = lottieRetrySignal$awaitRetry$10.label;
            if((v & 0x80000000) == 0) {
                lottieRetrySignal$awaitRetry$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        LottieRetrySignal.this = lottieRetrySignal0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return LottieRetrySignal.this.awaitRetry(this);
                    }
                };
            }
            else {
                lottieRetrySignal$awaitRetry$10.label = v ^ 0x80000000;
            }
        }
        else {
            lottieRetrySignal$awaitRetry$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    LottieRetrySignal.this = lottieRetrySignal0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return LottieRetrySignal.this.awaitRetry(this);
                }
            };
        }
        Object object0 = lottieRetrySignal$awaitRetry$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(lottieRetrySignal$awaitRetry$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    this.b.setValue(Boolean.TRUE);
                    lottieRetrySignal$awaitRetry$10.L$0 = this;
                    lottieRetrySignal$awaitRetry$10.label = 1;
                    if(this.a.receive(lottieRetrySignal$awaitRetry$10) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    lottieRetrySignal0 = this;
                    lottieRetrySignal0.b.setValue(Boolean.FALSE);
                    throw throwable0;
                }
                lottieRetrySignal0 = this;
                break;
            }
            case 1: {
                lottieRetrySignal0 = (LottieRetrySignal)lottieRetrySignal$awaitRetry$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                }
                lottieRetrySignal0.b.setValue(Boolean.FALSE);
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        lottieRetrySignal0.b.setValue(Boolean.FALSE);
        return L.INSTANCE;
    }

    public final boolean isAwaitingRetry() {
        return ((Boolean)this.b.getValue()).booleanValue();
    }

    public final void retry() {
        t.trySendBlocking(this.a, L.INSTANCE);
    }
}

