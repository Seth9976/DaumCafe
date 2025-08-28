package kotlinx.coroutines.reactive;

import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.channels.B;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.channels.q;
import kotlinx.coroutines.channels.r;
import oe.c;
import oe.d;

public final class ReactiveSubscriber implements c {
    public final long b;
    public d c;
    public final k d;

    public ReactiveSubscriber(int v, BufferOverflow bufferOverflow0, long v1) {
        super();
        this.b = v1;
        if(v == 0) {
            v = 1;
        }
        this.d = n.Channel$default(v, bufferOverflow0, null, 4, null);
    }

    public final void cancel() {
        d d0 = this.c;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("subscription");
            d0 = null;
        }
        d0.cancel();
    }

    public final void makeRequest() {
        d d0 = this.c;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("subscription");
            d0 = null;
        }
        d0.request(this.b);
    }

    @Override  // oe.c
    public void onComplete() {
        B.close$default(this.d, null, 1, null);
    }

    @Override  // oe.c
    public void onError(Throwable throwable0) {
        this.d.close(throwable0);
    }

    @Override  // oe.c
    public void onNext(Object object0) {
        k k0 = this.d;
        if(!r.isSuccess-impl(k0.trySend-JP2dKIU(object0))) {
            throw new IllegalArgumentException(("Element " + object0 + " was not added to channel because it was full, " + k0).toString());
        }
    }

    @Override  // oe.c
    public void onSubscribe(d d0) {
        this.c = d0;
        this.makeRequest();
    }

    public final Object takeNextOrNull(kotlin.coroutines.d d0) {
        Object object2;
        kotlinx.coroutines.reactive.ReactiveSubscriber.takeNextOrNull.1 reactiveSubscriber$takeNextOrNull$10;
        if(d0 instanceof kotlinx.coroutines.reactive.ReactiveSubscriber.takeNextOrNull.1) {
            reactiveSubscriber$takeNextOrNull$10 = (kotlinx.coroutines.reactive.ReactiveSubscriber.takeNextOrNull.1)d0;
            int v = reactiveSubscriber$takeNextOrNull$10.label;
            if((v & 0x80000000) == 0) {
                reactiveSubscriber$takeNextOrNull$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        ReactiveSubscriber.this = reactiveSubscriber0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ReactiveSubscriber.this.takeNextOrNull(this);
                    }
                };
            }
            else {
                reactiveSubscriber$takeNextOrNull$10.label = v ^ 0x80000000;
            }
        }
        else {
            reactiveSubscriber$takeNextOrNull$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    ReactiveSubscriber.this = reactiveSubscriber0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ReactiveSubscriber.this.takeNextOrNull(this);
                }
            };
        }
        Object object0 = reactiveSubscriber$takeNextOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(reactiveSubscriber$takeNextOrNull$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                reactiveSubscriber$takeNextOrNull$10.label = 1;
                object2 = this.d.receiveCatching-JP2dKIU(reactiveSubscriber$takeNextOrNull$10);
                if(object2 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
                object2 = ((r)object0).unbox-impl();
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Throwable throwable0 = r.exceptionOrNull-impl(object2);
        if(throwable0 != null) {
            throw throwable0;
        }
        if(object2 instanceof q) {
            r.exceptionOrNull-impl(object2);
            return null;
        }
        return object2;
    }
}

