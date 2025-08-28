package kotlinx.coroutines.stream;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.stream.Stream;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class StreamFlow implements h {
    public final Stream b;
    public static final AtomicIntegerFieldUpdater c;
    private volatile int consumed$volatile;

    static {
        StreamFlow.c = AtomicIntegerFieldUpdater.newUpdater(StreamFlow.class, "consumed$volatile");
    }

    public StreamFlow(Stream stream0) {
        super();
        this.b = stream0;
        this.consumed$volatile = 0;
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        Iterator iterator0;
        i i1;
        StreamFlow streamFlow0;
        kotlinx.coroutines.stream.StreamFlow.collect.1 streamFlow$collect$10;
        if(d0 instanceof kotlinx.coroutines.stream.StreamFlow.collect.1) {
            streamFlow$collect$10 = (kotlinx.coroutines.stream.StreamFlow.collect.1)d0;
            int v = streamFlow$collect$10.label;
            if((v & 0x80000000) == 0) {
                streamFlow$collect$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        StreamFlow.this = streamFlow0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return StreamFlow.this.collect(null, this);
                    }
                };
            }
            else {
                streamFlow$collect$10.label = v ^ 0x80000000;
            }
        }
        else {
            streamFlow$collect$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    StreamFlow.this = streamFlow0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return StreamFlow.this.collect(null, this);
                }
            };
        }
        Object object0 = streamFlow$collect$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(streamFlow$collect$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(StreamFlow.c.compareAndSet(this, 0, 1)) {
                    try {
                        streamFlow0 = this;
                        i1 = i0;
                        iterator0 = this.b.iterator();
                        goto label_25;
                    }
                    catch(Throwable throwable0) {
                        break;
                    }
                }
                throw new IllegalStateException("Stream.consumeAsFlow can be collected only once");
            }
            case 1: {
                iterator0 = (Iterator)streamFlow$collect$10.L$2;
                i i2 = (i)streamFlow$collect$10.L$1;
                streamFlow0 = (StreamFlow)streamFlow$collect$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    i1 = i2;
                    while(true) {
                    label_25:
                        if(!iterator0.hasNext()) {
                            goto label_38;
                        }
                        Object object2 = iterator0.next();
                        streamFlow$collect$10.L$0 = streamFlow0;
                        streamFlow$collect$10.L$1 = i1;
                        streamFlow$collect$10.L$2 = iterator0;
                        streamFlow$collect$10.label = 1;
                        if(i1.emit(object2, streamFlow$collect$10) == object1) {
                            return object1;
                        }
                    }
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        streamFlow0.b.close();
        throw throwable0;
    label_38:
        streamFlow0.b.close();
        return L.INSTANCE;
    }
}

