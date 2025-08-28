package androidx.compose.material3.internal;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.core.e;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.saveable.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class AnchoredDraggableState.Companion {
    public AnchoredDraggableState.Companion(s s0) {
        super();
    }

    public final i Saver(e e0, l l0, l l1, a a0) {
        androidx.compose.material3.internal.AnchoredDraggableState.Companion.Saver.2 anchoredDraggableState$Companion$Saver$20 = new l(a0, e0, l0) {
            final e $animationSpec;
            final l $confirmValueChange;
            final l $positionalThreshold;
            final a $velocityThreshold;

            {
                this.$positionalThreshold = l0;
                this.$velocityThreshold = a0;
                this.$animationSpec = e0;
                this.$confirmValueChange = l1;
                super(1);
            }

            public final AnchoredDraggableState invoke(Object object0) {
                return new AnchoredDraggableState(object0, this.$positionalThreshold, this.$velocityThreshold, this.$animationSpec, this.$confirmValueChange);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        };
        return k.Saver(androidx.compose.material3.internal.AnchoredDraggableState.Companion.Saver.1.INSTANCE, anchoredDraggableState$Companion$Saver$20);

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001A\u0004\u0018\u00018\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u00022\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/material3/internal/AnchoredDraggableState;", "it", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/material3/internal/AnchoredDraggableState;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.internal.AnchoredDraggableState.Companion.Saver.1 extends Lambda implements p {
            public static final androidx.compose.material3.internal.AnchoredDraggableState.Companion.Saver.1 INSTANCE;

            static {
                androidx.compose.material3.internal.AnchoredDraggableState.Companion.Saver.1.INSTANCE = new androidx.compose.material3.internal.AnchoredDraggableState.Companion.Saver.1();
            }

            public androidx.compose.material3.internal.AnchoredDraggableState.Companion.Saver.1() {
                super(2);
            }

            public final Object invoke(androidx.compose.runtime.saveable.l l0, AnchoredDraggableState anchoredDraggableState0) {
                return anchoredDraggableState0.getCurrentValue();
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((androidx.compose.runtime.saveable.l)object0), ((AnchoredDraggableState)object1));
            }
        }

    }
}

