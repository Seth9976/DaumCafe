package androidx.compose.runtime;

import U7.p;
import java.util.Arrays;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class SnapshotStateKt__ProduceStateKt {
    public static final a2 produceState(Object object0, p p0, o o0, int v) {
        Object object1 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object1 == n0.getEmpty()) {
            object1 = S1.mutableStateOf$default(object0, null, 2, null);
            ((s)o0).updateRememberedValue(object1);
        }
        L l0 = L.INSTANCE;
        boolean z = ((s)o0).changedInstance(p0);
        Object object2 = ((s)o0).rememberedValue();
        if(z || object2 == n0.getEmpty()) {
            object2 = new p(p0, ((D0)object1), null) {
                final p $producer;
                final D0 $result;
                private Object L$0;
                int label;

                {
                    this.$producer = p0;
                    this.$result = d00;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState.1.1(this.$producer, this.$result, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            m m0 = ((V)this.L$0).getCoroutineContext();
                            ProduceStateScopeImpl produceStateScopeImpl0 = new ProduceStateScopeImpl(this.$result, m0);
                            this.label = 1;
                            return this.$producer.invoke(produceStateScopeImpl0, this) == object1 ? object1 : L.INSTANCE;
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
            ((s)o0).updateRememberedValue(object2);
        }
        EffectsKt.LaunchedEffect(l0, ((p)object2), ((s)o0), 6);
        return (D0)object1;
    }

    public static final a2 produceState(Object object0, Object object1, p p0, o o0, int v) {
        Object object2 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object2 == n0.getEmpty()) {
            object2 = S1.mutableStateOf$default(object0, null, 2, null);
            ((s)o0).updateRememberedValue(object2);
        }
        boolean z = ((s)o0).changedInstance(p0);
        Object object3 = ((s)o0).rememberedValue();
        if(z || object3 == n0.getEmpty()) {
            object3 = new p(p0, ((D0)object2), null) {
                final p $producer;
                final D0 $result;
                private Object L$0;
                int label;

                {
                    this.$producer = p0;
                    this.$result = d00;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState.2.1(this.$producer, this.$result, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            m m0 = ((V)this.L$0).getCoroutineContext();
                            ProduceStateScopeImpl produceStateScopeImpl0 = new ProduceStateScopeImpl(this.$result, m0);
                            this.label = 1;
                            return this.$producer.invoke(produceStateScopeImpl0, this) == object1 ? object1 : L.INSTANCE;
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
            ((s)o0).updateRememberedValue(object3);
        }
        EffectsKt.LaunchedEffect(object1, ((p)object3), ((s)o0), v >> 3 & 14);
        return (D0)object2;
    }

    public static final a2 produceState(Object object0, Object object1, Object object2, p p0, o o0, int v) {
        Object object3 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object3 == n0.getEmpty()) {
            object3 = S1.mutableStateOf$default(object0, null, 2, null);
            ((s)o0).updateRememberedValue(object3);
        }
        boolean z = ((s)o0).changedInstance(p0);
        Object object4 = ((s)o0).rememberedValue();
        if(z || object4 == n0.getEmpty()) {
            object4 = new p(p0, ((D0)object3), null) {
                final p $producer;
                final D0 $result;
                private Object L$0;
                int label;

                {
                    this.$producer = p0;
                    this.$result = d00;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState.3.1(this.$producer, this.$result, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            m m0 = ((V)this.L$0).getCoroutineContext();
                            ProduceStateScopeImpl produceStateScopeImpl0 = new ProduceStateScopeImpl(this.$result, m0);
                            this.label = 1;
                            return this.$producer.invoke(produceStateScopeImpl0, this) == object1 ? object1 : L.INSTANCE;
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
            ((s)o0).updateRememberedValue(object4);
        }
        EffectsKt.LaunchedEffect(object1, object2, ((p)object4), ((s)o0), v >> 3 & 0x7E);
        return (D0)object3;
    }

    public static final a2 produceState(Object object0, Object object1, Object object2, Object object3, p p0, o o0, int v) {
        Object object4 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object4 == n0.getEmpty()) {
            object4 = S1.mutableStateOf$default(object0, null, 2, null);
            ((s)o0).updateRememberedValue(object4);
        }
        boolean z = ((s)o0).changedInstance(p0);
        Object object5 = ((s)o0).rememberedValue();
        if(z || object5 == n0.getEmpty()) {
            object5 = new p(p0, ((D0)object4), null) {
                final p $producer;
                final D0 $result;
                private Object L$0;
                int label;

                {
                    this.$producer = p0;
                    this.$result = d00;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState.4.1(this.$producer, this.$result, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState.4.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            m m0 = ((V)this.L$0).getCoroutineContext();
                            ProduceStateScopeImpl produceStateScopeImpl0 = new ProduceStateScopeImpl(this.$result, m0);
                            this.label = 1;
                            return this.$producer.invoke(produceStateScopeImpl0, this) == object1 ? object1 : L.INSTANCE;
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
            ((s)o0).updateRememberedValue(object5);
        }
        EffectsKt.LaunchedEffect(object1, object2, object3, ((p)object5), ((s)o0), v >> 3 & 0x3FE);
        return (D0)object4;
    }

    public static final a2 produceState(Object object0, Object[] arr_object, p p0, o o0, int v) {
        Object object1 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object1 == n0.getEmpty()) {
            object1 = S1.mutableStateOf$default(object0, null, 2, null);
            ((s)o0).updateRememberedValue(object1);
        }
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
        boolean z = ((s)o0).changedInstance(p0);
        Object object2 = ((s)o0).rememberedValue();
        if(z || object2 == n0.getEmpty()) {
            object2 = new p(p0, ((D0)object1), null) {
                final p $producer;
                final D0 $result;
                private Object L$0;
                int label;

                {
                    this.$producer = p0;
                    this.$result = d00;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState.5.1(this.$producer, this.$result, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState.5.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            m m0 = ((V)this.L$0).getCoroutineContext();
                            ProduceStateScopeImpl produceStateScopeImpl0 = new ProduceStateScopeImpl(this.$result, m0);
                            this.label = 1;
                            return this.$producer.invoke(produceStateScopeImpl0, this) == object1 ? object1 : L.INSTANCE;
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
            ((s)o0).updateRememberedValue(object2);
        }
        EffectsKt.LaunchedEffect(arr_object1, ((p)object2), ((s)o0), 0);
        return (D0)object1;
    }
}

