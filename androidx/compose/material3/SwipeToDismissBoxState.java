package androidx.compose.material3;

import U7.a;
import U7.l;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.g;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class SwipeToDismissBoxState {
    public static final int $stable;
    public static final SwipeToDismissBoxState.Companion Companion;
    public final e a;
    public final AnchoredDraggableState b;

    static {
        SwipeToDismissBoxState.Companion = new SwipeToDismissBoxState.Companion(null);
    }

    public SwipeToDismissBoxState(SwipeToDismissBoxValue swipeToDismissBoxValue0, e e0, l l0, l l1) {
        super();
        this.a = e0;
        this.b = new AnchoredDraggableState(swipeToDismissBoxValue0, l1, new a() {
            {
                SwipeToDismissBoxState.this = swipeToDismissBoxState0;
                super(0);
            }

            public final Float invoke() {
                return SwipeToDismissBoxState.this.getDensity$material3_release().toPx-0680j_4(SwipeToDismissBoxKt.a);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, g.INSTANCE.getAnimationSpec(), l0);
    }

    public SwipeToDismissBoxState(SwipeToDismissBoxValue swipeToDismissBoxValue0, e e0, l l0, l l1, int v, s s0) {
        if((v & 4) != 0) {
            l0 = androidx.compose.material3.SwipeToDismissBoxState.1.INSTANCE;
        }
        this(swipeToDismissBoxValue0, e0, l0, l1);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/material3/SwipeToDismissBoxValue;", "invoke", "(Landroidx/compose/material3/SwipeToDismissBoxValue;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.SwipeToDismissBoxState.1 extends Lambda implements l {
            public static final androidx.compose.material3.SwipeToDismissBoxState.1 INSTANCE;

            static {
                androidx.compose.material3.SwipeToDismissBoxState.1.INSTANCE = new androidx.compose.material3.SwipeToDismissBoxState.1();
            }

            public androidx.compose.material3.SwipeToDismissBoxState.1() {
                super(1);
            }

            public final Boolean invoke(SwipeToDismissBoxValue swipeToDismissBoxValue0) {
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((SwipeToDismissBoxValue)object0));
            }
        }

    }

    public final Object dismiss(SwipeToDismissBoxValue swipeToDismissBoxValue0, d d0) {
        Object object0 = AnchoredDraggableKt.animateTo$default(this.b, swipeToDismissBoxValue0, 0.0f, d0, 2, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final AnchoredDraggableState getAnchoredDraggableState$material3_release() {
        return this.b;
    }

    public final SwipeToDismissBoxValue getCurrentValue() {
        return (SwipeToDismissBoxValue)this.b.getCurrentValue();
    }

    public final e getDensity$material3_release() {
        return this.a;
    }

    public final SwipeToDismissBoxValue getDismissDirection() {
        if(this.getOffset$material3_release() == 0.0f || Float.isNaN(this.getOffset$material3_release())) {
            return SwipeToDismissBoxValue.Settled;
        }
        return this.getOffset$material3_release() > 0.0f ? SwipeToDismissBoxValue.StartToEnd : SwipeToDismissBoxValue.EndToStart;
    }

    public final float getOffset$material3_release() {
        return this.b.getOffset();
    }

    public final float getProgress() {
        return this.b.getProgress();
    }

    public final SwipeToDismissBoxValue getTargetValue() {
        return (SwipeToDismissBoxValue)this.b.getTargetValue();
    }

    public final float requireOffset() {
        return this.b.requireOffset();
    }

    public final Object reset(d d0) {
        Object object0 = AnchoredDraggableKt.animateTo$default(this.b, SwipeToDismissBoxValue.Settled, 0.0f, d0, 2, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object snapTo(SwipeToDismissBoxValue swipeToDismissBoxValue0, d d0) {
        Object object0 = AnchoredDraggableKt.snapTo(this.b, swipeToDismissBoxValue0, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

