package androidx.compose.foundation.gestures;

import O.i;
import U7.l;
import U7.q;
import androidx.compose.foundation.interaction.o;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import g0.J;
import g0.K;
import kotlin.L;

public abstract class DraggableKt {
    public static final q a;
    public static final q b;

    static {
        DraggableKt.a = new DraggableKt.NoOpOnDragStarted.1(null);
        DraggableKt.b = new DraggableKt.NoOpOnDragStopped.1(null);
    }

    public static final D DraggableState(l l0) {
        return new DefaultDraggableState(l0);
    }

    public static final float access$toFloat-3MmeM6k(long v, Orientation orientation0) {
        return orientation0 == Orientation.Vertical ? i.getY-impl(v) : i.getX-impl(v);
    }

    public static final float access$toFloat-sF-c-tU(long v, Orientation orientation0) {
        return orientation0 == Orientation.Vertical ? J.getY-impl(v) : J.getX-impl(v);
    }

    public static final long access$toValidVelocity-TH1AsA0(long v) {
        float f = 0.0f;
        float f1 = Float.isNaN(J.getX-impl(v)) ? 0.0f : J.getX-impl(v);
        if(!Float.isNaN(J.getY-impl(v))) {
            f = J.getY-impl(v);
        }
        return K.Velocity(f1, f);
    }

    public static final w draggable(w w0, D d0, Orientation orientation0, boolean z, o o0, boolean z1, q q0, q q1, boolean z2) {
        return w0.then(new DraggableElement(d0, orientation0, z, o0, z1, q0, q1, z2));
    }

    public static w draggable$default(w w0, D d0, Orientation orientation0, boolean z, o o0, boolean z1, q q0, q q1, boolean z2, int v, Object object0) {
        boolean z3 = (v & 4) == 0 ? z : true;
        o o1 = (v & 8) == 0 ? o0 : null;
        boolean z4 = (v & 16) == 0 ? z1 : false;
        q q2 = (v & 0x20) == 0 ? q0 : DraggableKt.a;
        q q3 = (v & 0x40) == 0 ? q1 : DraggableKt.b;
        return (v & 0x80) == 0 ? DraggableKt.draggable(w0, d0, orientation0, z3, o1, z4, q2, q3, z2) : DraggableKt.draggable(w0, d0, orientation0, z3, o1, z4, q2, q3, false);
    }

    public static final D rememberDraggableState(l l0, androidx.compose.runtime.o o0, int v) {
        a2 a20 = N1.rememberUpdatedState(l0, o0, v & 14);
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object0 = DraggableKt.DraggableState(new l(a20) {
                final a2 $onDeltaState;

                {
                    this.$onDeltaState = a20;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).floatValue());
                    return L.INSTANCE;
                }

                public final void invoke(float f) {
                    ((l)this.$onDeltaState.getValue()).invoke(f);
                }
            });
            ((s)o0).updateRememberedValue(object0);
        }
        return (D)object0;
    }
}

