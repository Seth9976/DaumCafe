package androidx.compose.runtime;

import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.collections.n0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.l;

public abstract class RecomposerKt {
    public static final Object a;
    public static final Object b;

    static {
        RecomposerKt.a = new Object();
        RecomposerKt.b = new Object();
    }

    public static final boolean addMultiValue(Map map0, Object object0, Object object1) {
        Object object2 = map0.get(object0);
        if(object2 == null) {
            object2 = j0.u(map0, object0);
        }
        return ((List)object2).add(object1);
    }

    public static final Object removeLastMultiValue(Map map0, Object object0) {
        List list0 = (List)map0.get(object0);
        if(list0 != null) {
            Object object1 = n0.removeFirst(list0);
            if(list0.isEmpty()) {
                map0.remove(object0);
                return object1;
            }
            return object1;
        }
        return null;
    }

    public static final Object withRunningRecomposer(q q0, d d0) {
        return W.coroutineScope(new p(q0, null) {
            final q $block;
            private Object L$0;
            int label;

            {
                this.$block = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.runtime.RecomposerKt.withRunningRecomposer.2(this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.runtime.RecomposerKt.withRunningRecomposer.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Recomposer recomposer0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        recomposer0 = new Recomposer(v0.getCoroutineContext());
                        l.launch$default(v0, null, null, new p(null) {
                            final Recomposer $recomposer;
                            int label;

                            {
                                this.$recomposer = recomposer0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.compose.runtime.RecomposerKt.withRunningRecomposer.2.1(this.$recomposer, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.compose.runtime.RecomposerKt.withRunningRecomposer.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return this.$recomposer.runRecomposeAndApplyChanges(this) == object1 ? object1 : L.INSTANCE;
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
                        }, 3, null);
                        this.L$0 = recomposer0;
                        this.label = 1;
                        object0 = this.$block.invoke(v0, recomposer0, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        recomposer0 = (Recomposer)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        Object object2 = this.L$0;
                        r.throwOnFailure(object0);
                        return object2;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                recomposer0.close();
                this.L$0 = object0;
                this.label = 2;
                return recomposer0.join(this) == object1 ? object1 : object0;
            }
        }, d0);
    }
}

