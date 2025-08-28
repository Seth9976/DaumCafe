package androidx.lifecycle;

import U7.p;
import android.annotation.SuppressLint;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

public final class LiveDataScopeImpl implements T {
    public CoroutineLiveData a;
    public final m b;

    public LiveDataScopeImpl(CoroutineLiveData coroutineLiveData0, m m0) {
        A.checkNotNullParameter(coroutineLiveData0, "target");
        A.checkNotNullParameter(m0, "context");
        super();
        this.a = coroutineLiveData0;
        this.b = m0.plus(j0.getMain().getImmediate());
    }

    @Override  // androidx.lifecycle.T
    @SuppressLint({"NullSafeMutableLiveData"})
    public Object emit(Object object0, d d0) {
        androidx.lifecycle.LiveDataScopeImpl.emit.2 liveDataScopeImpl$emit$20 = new p(object0, null) {
            final Object $value;
            int label;

            {
                LiveDataScopeImpl.this = liveDataScopeImpl0;
                this.$value = object0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.lifecycle.LiveDataScopeImpl.emit.2(LiveDataScopeImpl.this, this.$value, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.lifecycle.LiveDataScopeImpl.emit.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(LiveDataScopeImpl.this.getTarget$lifecycle_livedata_release().clearSource$lifecycle_livedata_release(this) == object1) {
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
                LiveDataScopeImpl.this.getTarget$lifecycle_livedata_release().setValue(this.$value);
                return L.INSTANCE;
            }
        };
        Object object1 = j.withContext(this.b, liveDataScopeImpl$emit$20, d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    @Override  // androidx.lifecycle.T
    public Object emitSource(S s0, d d0) {
        androidx.lifecycle.LiveDataScopeImpl.emitSource.2 liveDataScopeImpl$emitSource$20 = new p(s0, null) {
            final S $source;
            int label;

            {
                LiveDataScopeImpl.this = liveDataScopeImpl0;
                this.$source = s0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.lifecycle.LiveDataScopeImpl.emitSource.2(LiveDataScopeImpl.this, this.$source, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.lifecycle.LiveDataScopeImpl.emitSource.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = LiveDataScopeImpl.this.getTarget$lifecycle_livedata_release().emitSource$lifecycle_livedata_release(this.$source, this);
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
        };
        return j.withContext(this.b, liveDataScopeImpl$emitSource$20, d0);
    }

    @Override  // androidx.lifecycle.T
    public Object getLatestValue() {
        return this.a.getValue();
    }

    public final CoroutineLiveData getTarget$lifecycle_livedata_release() {
        return this.a;
    }

    public final void setTarget$lifecycle_livedata_release(CoroutineLiveData coroutineLiveData0) {
        A.checkNotNullParameter(coroutineLiveData0, "<set-?>");
        this.a = coroutineLiveData0;
    }
}

