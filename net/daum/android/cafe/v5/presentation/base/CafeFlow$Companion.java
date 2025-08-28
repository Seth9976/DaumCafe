package net.daum.android.cafe.v5.presentation.base;

import U7.l;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Y;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.j;

public final class CafeFlow.Companion {
    public static final CafeFlow.Companion a;

    static {
        CafeFlow.Companion.a = new CafeFlow.Companion();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final t mapToCafeFlow(t t0, V v0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(v0, "scope");
        A.checkNotNullParameter(l0, "transform");
        t t1 = this.stateFlow(l0.invoke(((i)t0).getValue()));
        A.checkNotNull(t1, "null cannot be cast to non-null type net.daum.android.cafe.v5.presentation.base.CafeFlow.CafeStateFlowImpl<R of net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion.mapToCafeFlow>");
        j.launchIn(j.onEach(new net.daum.android.cafe.v5.presentation.base.j(((i)t0).asMutableStateFlow(), l0), new p(null) {
            final i $newFlow;
            Object L$0;
            int label;

            {
                this.$newFlow = i0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion.mapToCafeFlow.2(this.$newFlow, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((d)object1));
            }

            public final Object invoke(Object object0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion.mapToCafeFlow.2)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = this.L$0;
                Object object2 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.L$0 = null;
                        this.label = 1;
                        return this.$newFlow.emit(object1, this) == object2 ? object2 : L.INSTANCE;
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
        }), v0);
        return (i)t1;
    }

    public final net.daum.android.cafe.v5.presentation.base.r sharedFlow(int v, int v1, BufferOverflow bufferOverflow0) {
        A.checkNotNullParameter(bufferOverflow0, "onBufferOverflow");
        return new h(Y.MutableSharedFlow(v, v1, bufferOverflow0));
    }

    public static net.daum.android.cafe.v5.presentation.base.r sharedFlow$default(CafeFlow.Companion cafeFlow$Companion0, int v, int v1, BufferOverflow bufferOverflow0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = 1;
        }
        if((v2 & 4) != 0) {
            bufferOverflow0 = BufferOverflow.DROP_OLDEST;
        }
        return cafeFlow$Companion0.sharedFlow(v, v1, bufferOverflow0);
    }

    public final t stateFlow() {
        return new i(f0.MutableStateFlow(null));
    }

    public final t stateFlow(Object object0) {
        return new i(f0.MutableStateFlow(object0));
    }

    public final t stateFlow(V v0, e0 e00) {
        A.checkNotNullParameter(v0, "scope");
        A.checkNotNullParameter(e00, "srcFlow");
        t t0 = this.stateFlow(e00.getValue());
        j.launchIn(j.onEach(e00, new p(null) {
            final t $targetFlow;
            Object L$0;
            int label;

            {
                this.$targetFlow = t0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion.stateFlow.1.1(this.$targetFlow, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((d)object1));
            }

            public final Object invoke(Object object0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion.stateFlow.1.1)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = this.L$0;
                Object object2 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        A.checkNotNull(this.$targetFlow, "null cannot be cast to non-null type net.daum.android.cafe.v5.presentation.base.CafeFlow.CafeStateFlowImpl<T of net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion.stateFlow>");
                        this.L$0 = null;
                        this.label = 1;
                        return ((i)this.$targetFlow).emit(object1, this) == object2 ? object2 : L.INSTANCE;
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
        }), v0);
        return t0;
    }
}

