package androidx.lifecycle;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.l;

public final class EmittedSource implements l0 {
    public final S b;
    public final V c;
    public boolean d;

    public EmittedSource(S s0, V v0) {
        A.checkNotNullParameter(s0, "source");
        A.checkNotNullParameter(v0, "mediator");
        super();
        this.b = s0;
        this.c = v0;
    }

    public static final void access$removeSource(EmittedSource emittedSource0) {
        if(!emittedSource0.d) {
            emittedSource0.c.removeSource(emittedSource0.b);
            emittedSource0.d = true;
        }
    }

    @Override  // kotlinx.coroutines.l0
    public void dispose() {
        l.launch$default(W.CoroutineScope(j0.getMain().getImmediate()), null, null, new p(null) {
            int label;

            {
                EmittedSource.this = emittedSource0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.lifecycle.EmittedSource.dispose.1(EmittedSource.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((androidx.lifecycle.EmittedSource.dispose.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                EmittedSource.access$removeSource(EmittedSource.this);
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public final Object disposeNow(d d0) {
        Object object0 = j.withContext(j0.getMain().getImmediate(), new p(null) {
            int label;

            {
                EmittedSource.this = emittedSource0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.lifecycle.EmittedSource.disposeNow.2(EmittedSource.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((androidx.lifecycle.EmittedSource.disposeNow.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                EmittedSource.access$removeSource(EmittedSource.this);
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

