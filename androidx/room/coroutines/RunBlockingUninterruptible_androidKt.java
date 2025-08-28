package androidx.room.coroutines;

import U7.p;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.k;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.D0;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;

public abstract class RunBlockingUninterruptible_androidKt {
    public static final Object runBlockingUninterruptible(p p0) {
        A.checkNotNullParameter(p0, "block");
        Thread.interrupted();
        return j.runBlocking$default(null, new p(p0, null) {
            final p $block;
            private Object L$0;
            int label;

            {
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.room.coroutines.RunBlockingUninterruptible_androidKt.runBlockingUninterruptible.1(this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.coroutines.RunBlockingUninterruptible_androidKt.runBlockingUninterruptible.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                k k0 = ((V)this.L$0).getCoroutineContext().get(g.Key);
                A.checkNotNull(k0);
                g g0 = (g)k0;
                kotlinx.coroutines.A a0 = C.CompletableDeferred$default(null, 1, null);
                androidx.room.coroutines.RunBlockingUninterruptible_androidKt.runBlockingUninterruptible.1.1 runBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$10 = new p(this.$block, null) {
                    final p $block;
                    final kotlinx.coroutines.A $deferred;
                    private Object L$0;
                    int label;

                    {
                        this.$deferred = a0;
                        this.$block = p0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.room.coroutines.RunBlockingUninterruptible_androidKt.runBlockingUninterruptible.1.1(this.$deferred, this.$block, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.room.coroutines.RunBlockingUninterruptible_androidKt.runBlockingUninterruptible.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object2;
                        kotlinx.coroutines.A a1;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                V v0 = (V)this.L$0;
                                kotlinx.coroutines.A a0 = this.$deferred;
                                try {
                                    this.L$0 = a0;
                                    this.label = 1;
                                    object0 = this.$block.invoke(v0, this);
                                }
                                catch(Throwable throwable0) {
                                    a1 = a0;
                                    break;
                                }
                                if(object0 == object1) {
                                    return object1;
                                }
                                a1 = a0;
                                object2 = object0;
                                goto label_23;
                            }
                            case 1: {
                                a1 = (kotlinx.coroutines.A)this.L$0;
                                try {
                                    r.throwOnFailure(object0);
                                    object2 = object0;
                                    goto label_23;
                                }
                                catch(Throwable throwable0) {
                                }
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        object2 = Result.constructor-impl(r.createFailure(throwable0));
                    label_23:
                        C.completeWith(a1, object2);
                        return L.INSTANCE;
                    }
                };
                j.launch(D0.INSTANCE, g0, CoroutineStart.UNDISPATCHED, runBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$10);
            label_8:
                if(!((JobSupport)a0).isCompleted()) {
                    try {
                        return j.runBlocking(g0, new p(null) {
                            final kotlinx.coroutines.A $deferred;
                            int label;

                            {
                                this.$deferred = a0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.room.coroutines.RunBlockingUninterruptible_androidKt.runBlockingUninterruptible.1.2(this.$deferred, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.room.coroutines.RunBlockingUninterruptible_androidKt.runBlockingUninterruptible.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        object0 = ((B)this.$deferred).await(this);
                                        return object0 == object1 ? object1 : object0;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return object0;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        });
                    }
                    catch(InterruptedException unused_ex) {
                        goto label_8;
                    }
                }
                return ((B)a0).getCompleted();
            }
        }, 1, null);
    }
}

