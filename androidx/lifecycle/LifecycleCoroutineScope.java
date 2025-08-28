package androidx.lifecycle;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public abstract class LifecycleCoroutineScope implements V {
    public LifecycleCoroutineScope() {
        super();
    }

    @Override  // kotlinx.coroutines.V
    public abstract m getCoroutineContext();

    public abstract y getLifecycle$lifecycle_common();

    @f
    public final N0 launchWhenCreated(p p0) {
        A.checkNotNullParameter(p0, "block");
        return l.launch$default(this, null, null, new p(p0, null) {
            final p $block;
            int label;

            {
                LifecycleCoroutineScope.this = lifecycleCoroutineScope0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.lifecycle.LifecycleCoroutineScope.launchWhenCreated.1(LifecycleCoroutineScope.this, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.lifecycle.LifecycleCoroutineScope.launchWhenCreated.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                        this.label = 1;
                        return PausingDispatcherKt.whenCreated(y0, this.$block, this) == object1 ? object1 : L.INSTANCE;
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
    }

    @f
    public final N0 launchWhenResumed(p p0) {
        A.checkNotNullParameter(p0, "block");
        return l.launch$default(this, null, null, new p(p0, null) {
            final p $block;
            int label;

            {
                LifecycleCoroutineScope.this = lifecycleCoroutineScope0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.lifecycle.LifecycleCoroutineScope.launchWhenResumed.1(LifecycleCoroutineScope.this, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.lifecycle.LifecycleCoroutineScope.launchWhenResumed.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                        this.label = 1;
                        return PausingDispatcherKt.whenResumed(y0, this.$block, this) == object1 ? object1 : L.INSTANCE;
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
    }

    @f
    public final N0 launchWhenStarted(p p0) {
        A.checkNotNullParameter(p0, "block");
        return l.launch$default(this, null, null, new p(p0, null) {
            final p $block;
            int label;

            {
                LifecycleCoroutineScope.this = lifecycleCoroutineScope0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.lifecycle.LifecycleCoroutineScope.launchWhenStarted.1(LifecycleCoroutineScope.this, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.lifecycle.LifecycleCoroutineScope.launchWhenStarted.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                        this.label = 1;
                        return PausingDispatcherKt.whenStarted(y0, this.$block, this) == object1 ? object1 : L.INSTANCE;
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
    }
}

