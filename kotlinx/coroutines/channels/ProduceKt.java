package kotlinx.coroutines.channels;

import O7.f;
import U7.a;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.J;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.s;

public abstract class ProduceKt {
    public static final Object awaitClose(y y0, a a0, d d0) {
        kotlinx.coroutines.channels.ProduceKt.awaitClose.1 produceKt$awaitClose$10;
        if(d0 instanceof kotlinx.coroutines.channels.ProduceKt.awaitClose.1) {
            produceKt$awaitClose$10 = (kotlinx.coroutines.channels.ProduceKt.awaitClose.1)d0;
            int v = produceKt$awaitClose$10.label;
            if((v & 0x80000000) == 0) {
                produceKt$awaitClose$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ProduceKt.awaitClose(null, null, this);
                    }
                };
            }
            else {
                produceKt$awaitClose$10.label = v ^ 0x80000000;
            }
        }
        else {
            produceKt$awaitClose$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ProduceKt.awaitClose(null, null, this);
                }
            };
        }
        Object object0 = produceKt$awaitClose$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(produceKt$awaitClose$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(produceKt$awaitClose$10.getContext().get(N0.Key) != y0) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                try {
                    produceKt$awaitClose$10.L$0 = y0;
                    produceKt$awaitClose$10.L$1 = a0;
                    produceKt$awaitClose$10.label = 1;
                    s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(produceKt$awaitClose$10), 1);
                    s0.initCancellability();
                    y0.invokeOnClose(new l(s0) {
                        final kotlinx.coroutines.r $cont;

                        {
                            this.$cont = r0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Throwable)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(Throwable throwable0) {
                            this.$cont.resumeWith(L.INSTANCE);
                        }
                    });
                    Object object2 = s0.getResult();
                    if(object2 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                        f.probeCoroutineSuspended(produceKt$awaitClose$10);
                    }
                }
                catch(Throwable throwable0) {
                    a0.invoke();
                    throw throwable0;
                }
                if(object2 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                a0 = (a)produceKt$awaitClose$10.L$1;
                y y1 = (y)produceKt$awaitClose$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                    a0.invoke();
                    throw throwable0;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        a0.invoke();
        return L.INSTANCE;
    }

    public static Object awaitClose$default(y y0, a a0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = kotlinx.coroutines.channels.ProduceKt.awaitClose.2.INSTANCE;
        }
        return ProduceKt.awaitClose(y0, a0, d0);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.coroutines.channels.ProduceKt.awaitClose.2 extends Lambda implements a {
            public static final kotlinx.coroutines.channels.ProduceKt.awaitClose.2 INSTANCE;

            static {
                kotlinx.coroutines.channels.ProduceKt.awaitClose.2.INSTANCE = new kotlinx.coroutines.channels.ProduceKt.awaitClose.2();
            }

            public kotlinx.coroutines.channels.ProduceKt.awaitClose.2() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public static final A produce(V v0, m m0, int v1, p p0) {
        return ProduceKt.produce(v0, m0, v1, BufferOverflow.SUSPEND, CoroutineStart.DEFAULT, null, p0);
    }

    public static final A produce(V v0, m m0, int v1, CoroutineStart coroutineStart0, l l0, p p0) {
        return ProduceKt.produce(v0, m0, v1, BufferOverflow.SUSPEND, coroutineStart0, l0, p0);
    }

    public static final A produce(V v0, m m0, int v1, BufferOverflow bufferOverflow0, CoroutineStart coroutineStart0, l l0, p p0) {
        k k0 = n.Channel$default(v1, bufferOverflow0, null, 4, null);
        A a0 = new w(J.newCoroutineContext(v0, m0), k0);
        if(l0 != null) {
            ((JobSupport)a0).invokeOnCompletion(l0);
        }
        ((kotlinx.coroutines.a)a0).start(coroutineStart0, a0, p0);
        return a0;
    }

    public static A produce$default(V v0, m m0, int v1, p p0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        return ProduceKt.produce(v0, m0, v1, p0);
    }

    public static A produce$default(V v0, m m0, int v1, CoroutineStart coroutineStart0, l l0, p p0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        if((v2 & 4) != 0) {
            coroutineStart0 = CoroutineStart.DEFAULT;
        }
        if((v2 & 8) != 0) {
            l0 = null;
        }
        return ProduceKt.produce(v0, m0, v1, coroutineStart0, l0, p0);
    }

    public static A produce$default(V v0, m m0, int v1, BufferOverflow bufferOverflow0, CoroutineStart coroutineStart0, l l0, p p0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        if((v2 & 4) != 0) {
            bufferOverflow0 = BufferOverflow.SUSPEND;
        }
        if((v2 & 8) != 0) {
            coroutineStart0 = CoroutineStart.DEFAULT;
        }
        if((v2 & 16) != 0) {
            l0 = null;
        }
        return ProduceKt.produce(v0, m0, v1, bufferOverflow0, coroutineStart0, l0, p0);
    }
}

