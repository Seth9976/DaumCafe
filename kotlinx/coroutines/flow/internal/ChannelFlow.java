package kotlinx.coroutines.flow.internal;

import androidx.compose.animation.j0;
import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.Y;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public abstract class ChannelFlow implements p {
    public final int capacity;
    public final m context;
    public final BufferOverflow onBufferOverflow;

    public ChannelFlow(m m0, int v, BufferOverflow bufferOverflow0) {
        super();
        this.context = m0;
        this.capacity = v;
        this.onBufferOverflow = bufferOverflow0;
    }

    public String a() {
        return null;
    }

    public abstract Object b(y arg1, d arg2);

    public abstract ChannelFlow c(m arg1, int arg2, BufferOverflow arg3);

    @Override  // kotlinx.coroutines.flow.internal.p
    public Object collect(i i0, d d0) {
        Object object0 = W.coroutineScope(new ChannelFlow.collect.2(i0, this, null), d0);
        return object0 != a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public h dropChannelOperators() {
        return null;
    }

    @Override  // kotlinx.coroutines.flow.internal.p
    public h fuse(m m0, int v, BufferOverflow bufferOverflow0) {
        m m1 = m0.plus(this.context);
        if(bufferOverflow0 == BufferOverflow.SUSPEND) {
            int v1 = this.capacity;
            if(v1 != -3) {
                if(v == -3) {
                    v = v1;
                }
                else if(v1 != -2) {
                    if(v == -2) {
                        v = v1;
                    }
                    else {
                        v += v1;
                        if(v < 0) {
                            v = 0x7FFFFFFF;
                        }
                    }
                }
            }
            bufferOverflow0 = this.onBufferOverflow;
        }
        return !A.areEqual(m1, this.context) || v != this.capacity || bufferOverflow0 != this.onBufferOverflow ? this.c(m1, v, bufferOverflow0) : this;
    }

    public final U7.p getCollectToFun$kotlinx_coroutines_core() {
        return new U7.p(null) {
            Object L$0;
            int label;

            {
                ChannelFlow.this = channelFlow0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.flow.internal.ChannelFlow.collectToFun.1(ChannelFlow.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.flow.internal.ChannelFlow.collectToFun.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ChannelFlow.this.b(((y)this.L$0), this) == object1 ? object1 : L.INSTANCE;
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
        };
    }

    public final int getProduceCapacity$kotlinx_coroutines_core() {
        return this.capacity == -3 ? -2 : this.capacity;
    }

    public kotlinx.coroutines.channels.A produceImpl(V v0) {
        int v1 = this.getProduceCapacity$kotlinx_coroutines_core();
        U7.p p0 = this.getCollectToFun$kotlinx_coroutines_core();
        return ProduceKt.produce$default(v0, this.context, v1, this.onBufferOverflow, CoroutineStart.ATOMIC, null, p0, 16, null);
    }

    @Override
    public String toString() {
        ArrayList arrayList0 = new ArrayList(4);
        String s = this.a();
        if(s != null) {
            arrayList0.add(s);
        }
        if(this.context != EmptyCoroutineContext.INSTANCE) {
            arrayList0.add("context=" + this.context);
        }
        if(this.capacity != -3) {
            arrayList0.add("capacity=" + this.capacity);
        }
        if(this.onBufferOverflow != BufferOverflow.SUSPEND) {
            arrayList0.add("onBufferOverflow=" + this.onBufferOverflow);
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(Y.getClassSimpleName(this));
        stringBuilder0.append('[');
        return j0.q(stringBuilder0, s0.joinToString$default(arrayList0, ", ", null, null, 0, null, null, 62, null), ']');
    }
}

