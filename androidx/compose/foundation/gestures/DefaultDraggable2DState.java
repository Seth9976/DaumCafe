package androidx.compose.foundation.gestures;

import O.i;
import U7.l;
import U7.p;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public final class DefaultDraggable2DState implements z {
    public final l a;
    public final m b;
    public final MutatorMutex c;

    public DefaultDraggable2DState(l l0) {
        super();
        this.a = l0;
        this.b = new m(this);
        this.c = new MutatorMutex();
    }

    @Override  // androidx.compose.foundation.gestures.z
    public void dispatchRawDelta-k-4lQ0M(long v) {
        i i0 = i.box-impl(v);
        this.a.invoke(i0);
    }

    @Override  // androidx.compose.foundation.gestures.z
    public Object drag(MutatePriority mutatePriority0, p p0, d d0) {
        Object object0 = W.coroutineScope(new p(mutatePriority0, p0, null) {
            final p $block;
            final MutatePriority $dragPriority;
            int label;

            {
                DefaultDraggable2DState.this = defaultDraggable2DState0;
                this.$dragPriority = mutatePriority0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.gestures.DefaultDraggable2DState.drag.2(DefaultDraggable2DState.this, this.$dragPriority, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.gestures.DefaultDraggable2DState.drag.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return DefaultDraggable2DState.this.c.mutateWith(DefaultDraggable2DState.this.b, this.$dragPriority, this.$block, this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final l getOnDelta() {
        return this.a;
    }
}

