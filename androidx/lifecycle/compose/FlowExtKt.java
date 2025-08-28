package androidx.lifecycle.compose;

import androidx.compose.runtime.N1;
import androidx.compose.runtime.Y0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.y;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.j;

public abstract class FlowExtKt {
    public static final a2 collectAsStateWithLifecycle(e0 e00, F f0, Lifecycle.State lifecycle$State0, m m0, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            f0 = (F)((s)o0).consume(p.getLocalLifecycleOwner());
        }
        if((v1 & 2) != 0) {
            lifecycle$State0 = Lifecycle.State.STARTED;
        }
        if((v1 & 4) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        return FlowExtKt.collectAsStateWithLifecycle(e00, e00.getValue(), f0.getLifecycle(), lifecycle$State0, m0, o0, v & 14 | v << 3 & 0x1C00 | v << 3 & 0xE000, 0);
    }

    public static final a2 collectAsStateWithLifecycle(e0 e00, y y0, Lifecycle.State lifecycle$State0, m m0, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            lifecycle$State0 = Lifecycle.State.STARTED;
        }
        if((v1 & 4) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        return FlowExtKt.collectAsStateWithLifecycle(e00, e00.getValue(), y0, lifecycle$State0, m0, o0, v & 14 | v << 3 & 0x380 | v << 3 & 0x1C00 | v << 3 & 0xE000, 0);
    }

    public static final a2 collectAsStateWithLifecycle(h h0, Object object0, F f0, Lifecycle.State lifecycle$State0, m m0, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            f0 = (F)((s)o0).consume(p.getLocalLifecycleOwner());
        }
        if((v1 & 4) != 0) {
            lifecycle$State0 = Lifecycle.State.STARTED;
        }
        if((v1 & 8) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        return FlowExtKt.collectAsStateWithLifecycle(h0, object0, f0.getLifecycle(), lifecycle$State0, m0, o0, v & 14 | (v >> 3 & 8) << 3 | v & 0x70 | v & 0x1C00 | 0xE000 & v, 0);
    }

    public static final a2 collectAsStateWithLifecycle(h h0, Object object0, y y0, Lifecycle.State lifecycle$State0, m m0, o o0, int v, int v1) {
        if((v1 & 4) != 0) {
            lifecycle$State0 = Lifecycle.State.STARTED;
        }
        if((v1 & 8) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        Object[] arr_object = {h0, y0, lifecycle$State0, m0};
        boolean z = ((s)o0).changedInstance(y0);
        boolean z1 = (v & 0x1C00 ^ 0xC00) > 0x800 && ((s)o0).changed(lifecycle$State0) || (v & 0xC00) == 0x800;
        boolean z2 = ((s)o0).changedInstance(m0);
        boolean z3 = ((s)o0).changedInstance(h0);
        Object object1 = ((s)o0).rememberedValue();
        if((z | z1 | z2 | z3) != 0 || object1 == o.Companion.getEmpty()) {
            object1 = new U7.p(y0, lifecycle$State0, m0, h0, null) {
                final m $context;
                final y $lifecycle;
                final Lifecycle.State $minActiveState;
                final h $this_collectAsStateWithLifecycle;
                private Object L$0;
                int label;

                {
                    this.$lifecycle = y0;
                    this.$minActiveState = lifecycle$State0;
                    this.$context = m0;
                    this.$this_collectAsStateWithLifecycle = h0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle.1.1(this.$lifecycle, this.$minActiveState, this.$context, this.$this_collectAsStateWithLifecycle, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                public final Object invoke(Y0 y00, d d0) {
                    return ((androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle.1.1)this.create(y00, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((Y0)object0), ((d)object1));
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle.1.1.1 flowExtKt$collectAsStateWithLifecycle$1$1$10 = new U7.p(this.$this_collectAsStateWithLifecycle, ((Y0)this.L$0), null) {
                                final Y0 $$this$produceState;
                                final m $context;
                                final h $this_collectAsStateWithLifecycle;
                                int label;

                                {
                                    this.$context = m0;
                                    this.$this_collectAsStateWithLifecycle = h0;
                                    this.$$this$produceState = y00;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle.1.1.1(this.$context, this.$this_collectAsStateWithLifecycle, this.$$this$produceState, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            if(A.areEqual(this.$context, EmptyCoroutineContext.INSTANCE)) {
                                                androidx.lifecycle.compose.a a0 = new androidx.lifecycle.compose.a(this.$$this$produceState);
                                                this.label = 1;
                                                if(this.$this_collectAsStateWithLifecycle.collect(a0, this) == object1) {
                                                    return object1;
                                                }
                                            }
                                            else {
                                                androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle.1.1.1.2 flowExtKt$collectAsStateWithLifecycle$1$1$1$20 = new U7.p(this.$$this$produceState, null) {
                                                    final Y0 $$this$produceState;
                                                    final h $this_collectAsStateWithLifecycle;
                                                    int label;

                                                    {
                                                        this.$this_collectAsStateWithLifecycle = h0;
                                                        this.$$this$produceState = y00;
                                                        super(2, d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final d create(Object object0, d d0) {
                                                        return new androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle.1.1.1.2(this.$this_collectAsStateWithLifecycle, this.$$this$produceState, d0);
                                                    }

                                                    @Override  // U7.p
                                                    public Object invoke(Object object0, Object object1) {
                                                        return this.invoke(((V)object0), ((d)object1));
                                                    }

                                                    public final Object invoke(V v0, d d0) {
                                                        return ((androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle.1.1.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                                        switch(this.label) {
                                                            case 0: {
                                                                r.throwOnFailure(object0);
                                                                b b0 = new b(this.$$this$produceState);
                                                                this.label = 1;
                                                                return this.$this_collectAsStateWithLifecycle.collect(b0, this) == object1 ? object1 : L.INSTANCE;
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
                                                this.label = 2;
                                                if(j.withContext(this.$context, flowExtKt$collectAsStateWithLifecycle$1$1$1$20, this) == object1) {
                                                    return object1;
                                                }
                                            }
                                            return L.INSTANCE;
                                        }
                                        case 1: 
                                        case 2: {
                                            r.throwOnFailure(object0);
                                            return L.INSTANCE;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                }
                            };
                            this.label = 1;
                            return RepeatOnLifecycleKt.repeatOnLifecycle(this.$lifecycle, this.$minActiveState, flowExtKt$collectAsStateWithLifecycle$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
            ((s)o0).updateRememberedValue(object1);
        }
        return N1.produceState(object0, arr_object, ((U7.p)object1), ((s)o0), v >> 3 & 14);
    }
}

