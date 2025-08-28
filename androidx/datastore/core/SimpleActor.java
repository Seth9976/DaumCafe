package androidx.datastore.core;

import U7.l;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.channels.o;
import kotlinx.coroutines.channels.r;

public final class SimpleActor {
    public final V a;
    public final p b;
    public final k c;
    public final c d;

    public SimpleActor(V v0, l l0, p p0, p p1) {
        A.checkNotNullParameter(v0, "scope");
        A.checkNotNullParameter(l0, "onComplete");
        A.checkNotNullParameter(p0, "onUndeliveredElement");
        A.checkNotNullParameter(p1, "consumeMessage");
        super();
        this.a = v0;
        this.b = p1;
        this.c = n.Channel$default(0x7FFFFFFF, null, null, 6, null);
        this.d = new c(0);
        N0 n00 = (N0)v0.getCoroutineContext().get(N0.Key);
        if(n00 != null) {
            n00.invokeOnCompletion(new l(this, p0) {
                final l $onComplete;
                final p $onUndeliveredElement;

                {
                    this.$onComplete = l0;
                    SimpleActor.this = simpleActor0;
                    this.$onUndeliveredElement = p0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Throwable)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Throwable throwable0) {
                    L l0;
                    this.$onComplete.invoke(throwable0);
                    SimpleActor.access$getMessageQueue$p(SimpleActor.this).close(throwable0);
                    do {
                        Object object0 = r.getOrNull-impl(SimpleActor.access$getMessageQueue$p(SimpleActor.this).tryReceive-PtdJZtk());
                        if(object0 == null) {
                            l0 = null;
                        }
                        else {
                            this.$onUndeliveredElement.invoke(object0, throwable0);
                            l0 = L.INSTANCE;
                        }
                    }
                    while(l0 != null);
                }
            });
        }
    }

    public final void offer(Object object0) {
        Object object1 = this.c.trySend-JP2dKIU(object0);
        if(object1 instanceof o) {
            Throwable throwable0 = r.exceptionOrNull-impl(object1);
            if(throwable0 == null) {
                throwable0 = new ClosedSendChannelException("Channel was closed normally");
            }
            throw throwable0;
        }
        if(!r.isSuccess-impl(object1)) {
            throw new IllegalStateException("Check failed.");
        }
        if(this.d.getAndIncrement() == 0) {
            androidx.datastore.core.SimpleActor.offer.2 simpleActor$offer$20 = new p(null) {
                Object L$0;
                int label;

                {
                    SimpleActor.this = simpleActor0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.datastore.core.SimpleActor.offer.2(SimpleActor.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.datastore.core.SimpleActor.offer.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    p p0;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            kotlin.r.throwOnFailure(object0);
                            if(SimpleActor.this.d.get() <= 0) {
                                throw new IllegalStateException("Check failed.");
                            }
                            goto label_12;
                        }
                        case 1: {
                            p0 = (p)this.L$0;
                            kotlin.r.throwOnFailure(object0);
                            goto label_19;
                        }
                        case 2: {
                            kotlin.r.throwOnFailure(object0);
                            break;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    do {
                        if(SimpleActor.this.d.decrementAndGet() == 0) {
                            return L.INSTANCE;
                        }
                    label_12:
                        W.ensureActive(SimpleActor.this.a);
                        p0 = SimpleActor.this.b;
                        this.L$0 = p0;
                        this.label = 1;
                        object0 = SimpleActor.this.c.receive(this);
                        if(object0 == object1) {
                            return object1;
                        }
                    label_19:
                        this.L$0 = null;
                        this.label = 2;
                    }
                    while(p0.invoke(object0, this) != object1);
                    return object1;
                }
            };
            kotlinx.coroutines.l.launch$default(this.a, null, null, simpleActor$offer$20, 3, null);
        }
    }
}

