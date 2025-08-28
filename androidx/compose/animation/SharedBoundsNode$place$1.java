package androidx.compose.animation;

import O.i;
import U7.l;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.N;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SharedBoundsNode.place.1 extends Lambda implements l {
    final N0 $placeable;

    public SharedBoundsNode.place.1(SharedBoundsNode sharedBoundsNode0, N0 n00) {
        SharedBoundsNode.this = sharedBoundsNode0;
        this.$placeable = n00;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((M0)object0));
        return L.INSTANCE;
    }

    public final void invoke(M0 m00) {
        long v;
        if(!SharedBoundsNode.access$getSharedElement(SharedBoundsNode.this).getFoundMatch()) {
            N n0 = m00.getCoordinates();
            if(n0 != null) {
                SharedBoundsNode.access$updateCurrentBounds(SharedBoundsNode.this, n0);
            }
            M0.place$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
            return;
        }
        if(SharedBoundsNode.access$getSharedElement(SharedBoundsNode.this).getTargetBounds() != null) {
            BoundsAnimation boundsAnimation0 = SharedBoundsNode.access$getBoundsAnimation(SharedBoundsNode.this);
            O.l l0 = SharedBoundsNode.access$getSharedElement(SharedBoundsNode.this).getCurrentBounds();
            A.checkNotNull(l0);
            O.l l1 = SharedBoundsNode.access$getSharedElement(SharedBoundsNode.this).getTargetBounds();
            A.checkNotNull(l1);
            boundsAnimation0.animate(l0, l1);
        }
        O.l l2 = SharedBoundsNode.access$getBoundsAnimation(SharedBoundsNode.this).getValue();
        N n1 = m00.getCoordinates();
        i i0 = n1 == null ? null : i.box-impl(SharedBoundsNode.access$getRootCoords(SharedBoundsNode.this).localPositionOf-R5De75A(n1, i.Companion.getZero-F1C5BW0()));
        if(l2 == null) {
            if(SharedBoundsNode.access$getBoundsAnimation(SharedBoundsNode.this).getTarget()) {
                N n2 = m00.getCoordinates();
                if(n2 != null) {
                    SharedBoundsNode.access$updateCurrentBounds(SharedBoundsNode.this, n2);
                }
            }
            O.l l3 = SharedBoundsNode.access$getSharedElement(SharedBoundsNode.this).getCurrentBounds();
            A.checkNotNull(l3);
            v = l3.getTopLeft-F1C5BW0();
        }
        else {
            if(SharedBoundsNode.access$getBoundsAnimation(SharedBoundsNode.this).getTarget()) {
                SharedBoundsNode.access$getSharedElement(SharedBoundsNode.this).setCurrentBounds(l2);
            }
            v = l2.getTopLeft-F1C5BW0();
        }
        long v1 = i0 == null ? i.Companion.getZero-F1C5BW0() : i.minus-MK-Hz9U(v, i0.unbox-impl());
        M0.place$default(m00, this.$placeable, Math.round(i.getX-impl(v1)), Math.round(i.getY-impl(v1)), 0.0f, 4, null);
    }
}

