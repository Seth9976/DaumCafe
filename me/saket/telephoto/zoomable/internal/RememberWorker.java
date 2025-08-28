package me.saket.telephoto.zoomable.internal;

import U7.p;
import androidx.compose.runtime.p1;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o1;

public abstract class RememberWorker implements p1 {
    public static final int $stable = 8;
    public V b;

    public RememberWorker() {
        super();
    }

    @Override  // androidx.compose.runtime.p1
    public void onAbandoned() {
        V v0 = this.b;
        if(v0 != null) {
            W.cancel$default(v0, null, 1, null);
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onForgotten() {
        V v0 = this.b;
        if(v0 != null) {
            W.cancel$default(v0, null, 1, null);
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onRemembered() {
        V v0 = W.CoroutineScope(((JobSupport)o1.SupervisorJob$default(null, 1, null)).plus(j0.getMain().getImmediate()));
        this.b = v0;
        A.checkNotNull(v0);
        l.launch$default(v0, null, null, new p(null) {
            int label;

            {
                RememberWorker.this = rememberWorker0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new me.saket.telephoto.zoomable.internal.RememberWorker.onRemembered.1(RememberWorker.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((me.saket.telephoto.zoomable.internal.RememberWorker.onRemembered.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return RememberWorker.this.work(this) == object1 ? object1 : L.INSTANCE;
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

    public abstract Object work(d arg1);
}

