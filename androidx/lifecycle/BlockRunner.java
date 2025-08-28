package androidx.lifecycle;

import U7.a;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;

public final class BlockRunner {
    public final CoroutineLiveData a;
    public final p b;
    public final long c;
    public final V d;
    public final a e;
    public N0 f;
    public N0 g;

    public BlockRunner(CoroutineLiveData coroutineLiveData0, p p0, long v, V v1, a a0) {
        A.checkNotNullParameter(coroutineLiveData0, "liveData");
        A.checkNotNullParameter(p0, "block");
        A.checkNotNullParameter(v1, "scope");
        A.checkNotNullParameter(a0, "onDone");
        super();
        this.a = coroutineLiveData0;
        this.b = p0;
        this.c = v;
        this.d = v1;
        this.e = a0;
    }

    public final void cancel() {
        if(this.g != null) {
            throw new IllegalStateException("Cancel call cannot happen without a maybeRun");
        }
        c1 c10 = j0.getMain().getImmediate();
        androidx.lifecycle.BlockRunner.cancel.1 blockRunner$cancel$10 = new p(null) {
            int label;

            {
                BlockRunner.this = blockRunner0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.lifecycle.BlockRunner.cancel.1(BlockRunner.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.lifecycle.BlockRunner.cancel.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(DelayKt.delay(BlockRunner.this.c, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(!BlockRunner.this.a.hasActiveObservers()) {
                    N0 n00 = BlockRunner.this.f;
                    if(n00 != null) {
                        L0.cancel$default(n00, null, 1, null);
                    }
                    BlockRunner.this.f = null;
                }
                return L.INSTANCE;
            }
        };
        this.g = l.launch$default(this.d, c10, null, blockRunner$cancel$10, 2, null);
    }

    public final void maybeRun() {
        N0 n00 = this.g;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.g = null;
        if(this.f != null) {
            return;
        }
        androidx.lifecycle.BlockRunner.maybeRun.1 blockRunner$maybeRun$10 = new p(null) {
            private Object L$0;
            int label;

            {
                BlockRunner.this = blockRunner0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.lifecycle.BlockRunner.maybeRun.1(BlockRunner.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.lifecycle.BlockRunner.maybeRun.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        m m0 = ((V)this.L$0).getCoroutineContext();
                        LiveDataScopeImpl liveDataScopeImpl0 = new LiveDataScopeImpl(BlockRunner.this.a, m0);
                        this.label = 1;
                        if(BlockRunner.this.b.invoke(liveDataScopeImpl0, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                BlockRunner.this.e.invoke();
                return L.INSTANCE;
            }
        };
        this.f = l.launch$default(this.d, null, null, blockRunner$maybeRun$10, 3, null);
    }
}

