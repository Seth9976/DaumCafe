package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.internal.ChannelFlow;

public final class a extends e {
    public final p c;

    public a(p p0, m m0, int v, BufferOverflow bufferOverflow0) {
        super(p0, m0, v, bufferOverflow0);
        this.c = p0;
    }

    public a(p p0, m m0, int v, BufferOverflow bufferOverflow0, int v1, s s0) {
        if((v1 & 2) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 4) != 0) {
            v = -2;
        }
        if((v1 & 8) != 0) {
            bufferOverflow0 = BufferOverflow.SUSPEND;
        }
        this(p0, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.e
    public final Object b(y y0, d d0) {
        CallbackFlowBuilder.collectTo.1 callbackFlowBuilder$collectTo$10;
        if(d0 instanceof CallbackFlowBuilder.collectTo.1) {
            callbackFlowBuilder$collectTo$10 = (CallbackFlowBuilder.collectTo.1)d0;
            int v = callbackFlowBuilder$collectTo$10.label;
            if((v & 0x80000000) == 0) {
                callbackFlowBuilder$collectTo$10 = new CallbackFlowBuilder.collectTo.1(this, d0);
            }
            else {
                callbackFlowBuilder$collectTo$10.label = v ^ 0x80000000;
            }
        }
        else {
            callbackFlowBuilder$collectTo$10 = new CallbackFlowBuilder.collectTo.1(this, d0);
        }
        Object object0 = callbackFlowBuilder$collectTo$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(callbackFlowBuilder$collectTo$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                callbackFlowBuilder$collectTo$10.L$0 = y0;
                callbackFlowBuilder$collectTo$10.label = 1;
                if(super.b(y0, callbackFlowBuilder$collectTo$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                y0 = (y)callbackFlowBuilder$collectTo$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!y0.isClosedForSend()) {
            throw new IllegalStateException("\'awaitClose { yourCallbackOrListener.cancel() }\' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        }
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.e
    public final ChannelFlow c(m m0, int v, BufferOverflow bufferOverflow0) {
        return new a(this.c, m0, v, bufferOverflow0);
    }
}

