package androidx.compose.material3;

import U7.l;
import androidx.compose.runtime.D0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import g0.B;
import g0.u;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/N;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/N;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TimePickerKt.ClockText.1.1 extends Lambda implements l {
    final D0 $center$delegate;
    final D0 $parentCenter$delegate;

    public TimePickerKt.ClockText.1.1(D0 d00, D0 d01) {
        this.$parentCenter$delegate = d00;
        this.$center$delegate = d01;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((N)object0));
        return L.INSTANCE;
    }

    public final void invoke(N n0) {
        N n1 = n0.getParentCoordinates();
        long v = n1 == null ? u.Companion.getZero-nOcc-ac() : B.getCenter-ozmzZPI(n1.getSize-YbymL2g());
        TimePickerKt.access$ClockText$lambda$33(this.$parentCenter$delegate, v);
        long v1 = O.boundsInParent(n0).getCenter-F1C5BW0();
        TimePickerKt.access$ClockText$lambda$30(this.$center$delegate, v1);
    }
}

