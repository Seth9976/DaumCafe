package androidx.lifecycle;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.B;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

public abstract class FlowExtKt {
    public static final h flowWithLifecycle(h h0, y y0, Lifecycle.State lifecycle$State0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(lifecycle$State0, "minActiveState");
        return j.callbackFlow(new p(y0, lifecycle$State0, h0, null) {
            final y $lifecycle;
            final Lifecycle.State $minActiveState;
            final h $this_flowWithLifecycle;
            private Object L$0;
            int label;

            {
                this.$lifecycle = y0;
                this.$minActiveState = lifecycle$State0;
                this.$this_flowWithLifecycle = h0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.lifecycle.FlowExtKt.flowWithLifecycle.1(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.channels.y)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.channels.y y0, d d0) {
                return ((androidx.lifecycle.FlowExtKt.flowWithLifecycle.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                kotlinx.coroutines.channels.y y1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        kotlinx.coroutines.channels.y y0 = (kotlinx.coroutines.channels.y)this.L$0;
                        androidx.lifecycle.FlowExtKt.flowWithLifecycle.1.1 flowExtKt$flowWithLifecycle$1$10 = new p(y0, null) {
                            final kotlinx.coroutines.channels.y $$this$callbackFlow;
                            final h $this_flowWithLifecycle;
                            int label;

                            {
                                this.$this_flowWithLifecycle = h0;
                                this.$$this$callbackFlow = y0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.lifecycle.FlowExtKt.flowWithLifecycle.1.1(this.$this_flowWithLifecycle, this.$$this$callbackFlow, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.lifecycle.FlowExtKt.flowWithLifecycle.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        n n0 = new n(this.$$this$callbackFlow);
                                        this.label = 1;
                                        return this.$this_flowWithLifecycle.collect(n0, this) == object1 ? object1 : L.INSTANCE;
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
                        this.L$0 = y0;
                        this.label = 1;
                        if(RepeatOnLifecycleKt.repeatOnLifecycle(this.$lifecycle, this.$minActiveState, flowExtKt$flowWithLifecycle$1$10, this) == object1) {
                            return object1;
                        }
                        y1 = y0;
                        break;
                    }
                    case 1: {
                        y1 = (kotlinx.coroutines.channels.y)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                B.close$default(y1, null, 1, null);
                return L.INSTANCE;
            }
        });
    }

    public static h flowWithLifecycle$default(h h0, y y0, Lifecycle.State lifecycle$State0, int v, Object object0) {
        if((v & 2) != 0) {
            lifecycle$State0 = Lifecycle.State.STARTED;
        }
        return FlowExtKt.flowWithLifecycle(h0, y0, lifecycle$State0);
    }
}

