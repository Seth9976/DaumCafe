package androidx.lifecycle;

import U7.l;
import U7.p;
import java.time.Duration;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

public abstract class CoroutineLiveDataKt {
    public static final long DEFAULT_TIMEOUT = 5000L;

    public static final Object addDisposableSource(V v0, S s0, d d0) {
        return j.withContext(j0.getMain().getImmediate(), new p(v0, s0, null) {
            final S $source;
            final V $this_addDisposableSource;
            int label;

            {
                this.$this_addDisposableSource = v0;
                this.$source = s0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.lifecycle.CoroutineLiveDataKt.addDisposableSource.2(this.$this_addDisposableSource, this.$source, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((androidx.lifecycle.CoroutineLiveDataKt.addDisposableSource.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                h h0 = new h(new l() {
                    final V $this_addDisposableSource;

                    {
                        this.$this_addDisposableSource = v0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(object0);
                        return L.INSTANCE;
                    }

                    public final void invoke(Object object0) {
                        this.$this_addDisposableSource.setValue(object0);
                    }
                });
                this.$this_addDisposableSource.addSource(this.$source, h0);
                return new EmittedSource(this.$source, this.$this_addDisposableSource);
            }
        }, d0);
    }

    public static final S liveData(p p0) {
        A.checkNotNullParameter(p0, "block");
        return CoroutineLiveDataKt.liveData$default(null, 0L, p0, 3, null);
    }

    public static final S liveData(Duration duration0, p p0) {
        A.checkNotNullParameter(duration0, "timeout");
        A.checkNotNullParameter(p0, "block");
        return CoroutineLiveDataKt.liveData$default(duration0, null, p0, 2, null);
    }

    public static final S liveData(Duration duration0, m m0, p p0) {
        A.checkNotNullParameter(duration0, "timeout");
        A.checkNotNullParameter(m0, "context");
        A.checkNotNullParameter(p0, "block");
        return new CoroutineLiveData(m0, c.INSTANCE.toMillis(duration0), p0);
    }

    public static final S liveData(m m0, long v, p p0) {
        A.checkNotNullParameter(m0, "context");
        A.checkNotNullParameter(p0, "block");
        return new CoroutineLiveData(m0, v, p0);
    }

    public static final S liveData(m m0, p p0) {
        A.checkNotNullParameter(m0, "context");
        A.checkNotNullParameter(p0, "block");
        return CoroutineLiveDataKt.liveData$default(m0, 0L, p0, 2, null);
    }

    public static S liveData$default(Duration duration0, m m0, p p0, int v, Object object0) {
        if((v & 2) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        return CoroutineLiveDataKt.liveData(duration0, m0, p0);
    }

    public static S liveData$default(m m0, long v, p p0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 2) != 0) {
            v = 5000L;
        }
        return CoroutineLiveDataKt.liveData(m0, v, p0);
    }
}

