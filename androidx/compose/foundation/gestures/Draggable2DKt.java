package androidx.compose.foundation.gestures;

import O.i;
import U7.l;
import U7.q;
import androidx.compose.foundation.interaction.o;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.f;

public abstract class Draggable2DKt {
    public static final q a;
    public static final l b;
    public static final q c;
    public static final l d;

    static {
        Draggable2DKt.a = new Draggable2DKt.NoOpOnDragStarted.1(null);
        Draggable2DKt.b = Draggable2DKt.NoOpOnDragStart.1.INSTANCE;
        Draggable2DKt.c = new Draggable2DKt.NoOpOnDragStopped.1(null);
        Draggable2DKt.d = Draggable2DKt.NoOpOnDragStop.1.INSTANCE;
    }

    public static final z Draggable2DState(l l0) {
        return new DefaultDraggable2DState(l0);
    }

    public static final w draggable2D(w w0, z z0, boolean z1, o o0, boolean z2, l l0, l l1, boolean z3) {
        return w0.then(new Draggable2DElement(z0, z1, o0, z2, l0, l1, z3));
    }

    @f
    public static final w draggable2D(w w0, z z0, boolean z1, o o0, boolean z2, q q0, q q1, boolean z3) {
        return w0.then(new Draggable2DCompatElement(z0, z1, o0, z2, q0, q1, z3));
    }

    public static w draggable2D$default(w w0, z z0, boolean z1, o o0, boolean z2, l l0, l l1, boolean z3, int v, Object object0) {
        boolean z4 = false;
        l l2 = (v & 16) == 0 ? l0 : Draggable2DKt.b;
        l l3 = (v & 0x20) == 0 ? l1 : Draggable2DKt.d;
        if((v & 0x40) == 0) {
            z4 = z3;
        }
        return Draggable2DKt.draggable2D(w0, z0, ((v & 2) == 0 ? z1 : true), ((v & 4) == 0 ? o0 : null), ((v & 8) == 0 ? z2 : false), l2, l3, z4);
    }

    public static w draggable2D$default(w w0, z z0, boolean z1, o o0, boolean z2, q q0, q q1, boolean z3, int v, Object object0) {
        boolean z4 = false;
        q q2 = (v & 16) == 0 ? q0 : Draggable2DKt.a;
        q q3 = (v & 0x20) == 0 ? q1 : Draggable2DKt.c;
        if((v & 0x40) == 0) {
            z4 = z3;
        }
        return Draggable2DKt.draggable2D(w0, z0, ((v & 2) == 0 ? z1 : true), ((v & 4) == 0 ? o0 : null), ((v & 8) == 0 ? z2 : false), q2, q3, z4);
    }

    public static final z rememberDraggable2DState(l l0, androidx.compose.runtime.o o0, int v) {
        a2 a20 = N1.rememberUpdatedState(l0, o0, v & 14);
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object0 = Draggable2DKt.Draggable2DState(new l(a20) {
                final a2 $onDeltaState;

                {
                    this.$onDeltaState = a20;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                    return L.INSTANCE;
                }

                public final void invoke-k-4lQ0M(long v) {
                    ((l)this.$onDeltaState.getValue()).invoke(i.box-impl(v));
                }
            });
            ((s)o0).updateRememberedValue(object0);
        }
        return (z)object0;
    }
}

