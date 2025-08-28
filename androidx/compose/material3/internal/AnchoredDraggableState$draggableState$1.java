package androidx.compose.material3.internal;

import U7.p;
import U7.q;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.D;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;

public final class AnchoredDraggableState.draggableState.1 implements D {
    public final i a;
    public final AnchoredDraggableState b;

    public AnchoredDraggableState.draggableState.1(AnchoredDraggableState anchoredDraggableState0) {
        super();
        this.b = anchoredDraggableState0;
        this.a = new i(anchoredDraggableState0);
    }

    @Override  // androidx.compose.foundation.gestures.D
    public void dispatchRawDelta(float f) {
        this.b.dispatchRawDelta(f);
    }

    @Override  // androidx.compose.foundation.gestures.D
    public Object drag(MutatePriority mutatePriority0, p p0, d d0) {
        androidx.compose.material3.internal.AnchoredDraggableState.draggableState.1.drag.2 anchoredDraggableState$draggableState$1$drag$20 = new q(p0, null) {
            final p $block;
            int label;

            {
                AnchoredDraggableState.draggableState.1.this = anchoredDraggableState$draggableState$10;
                this.$block = p0;
                super(3, d0);
            }

            public final Object invoke(f f0, v v0, d d0) {
                return new androidx.compose.material3.internal.AnchoredDraggableState.draggableState.1.drag.2(AnchoredDraggableState.draggableState.1.this, this.$block, d0).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((f)object0), ((v)object1), ((d)object2));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return this.$block.invoke(AnchoredDraggableState.draggableState.1.this.a, this) == object1 ? object1 : L.INSTANCE;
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
        Object object0 = this.b.anchoredDrag(mutatePriority0, anchoredDraggableState$draggableState$1$drag$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

