package androidx.compose.material3;

import G.g0;
import O.i;
import O.j;
import O.s;
import U7.l;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.node.Y;
import g0.m;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TimePickerKt.drawSelector.1 extends Lambda implements l {
    final F2 $colors;
    final AnalogTimePickerState $state;

    public TimePickerKt.drawSelector.1(AnalogTimePickerState analogTimePickerState0, F2 f20) {
        this.$state = analogTimePickerState0;
        this.$colors = f20;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((f)object0));
        return L.INSTANCE;
    }

    public final void invoke(f f0) {
        long v = j.Offset(((Y)f0).toPx-0680j_4(m.getX-D9Ej5fM(TimePickerKt.getSelectorPos(this.$state))), ((Y)f0).toPx-0680j_4(m.getY-D9Ej5fM(TimePickerKt.getSelectorPos(this.$state))));
        float f1 = ((Y)f0).toPx-0680j_4(g0.INSTANCE.getClockDialSelectorHandleContainerSize-D9Ej5fM());
        long v1 = this.$colors.getSelectorColor-0d7_KjU();
        DrawScope.drawCircle-VaOC9Bg$default(((Y)f0), b0.Companion.getBlack-0d7_KjU(), f1 / 2.0f, v, 0.0f, null, null, K.Companion.getClear-0nO6VwU(), 56, null);
        ((Y)f0).drawContent();
        DrawScope.drawCircle-VaOC9Bg$default(((Y)f0), v1, f1 / 2.0f, v, 0.0f, null, null, K.Companion.getXor-0nO6VwU(), 56, null);
        float f2 = ((Y)f0).toPx-0680j_4(g0.INSTANCE.getClockDialSelectorTrackContainerWidth-D9Ej5fM());
        long v2 = i.minus-MK-Hz9U(v, j.Offset(((float)Math.cos(this.$state.getCurrentAngle())) * (f1 / 2.0f), ((float)Math.sin(this.$state.getCurrentAngle())) * (f1 / 2.0f)));
        DrawScope.drawLine-NGM6Ib0$default(((Y)f0), v1, s.getCenter-uvyYCjk(((Y)f0).getSize-NH-jbRc()), v2, f2, 0, null, 0.0f, null, K.Companion.getSrcOver-0nO6VwU(), 0xF0, null);
        DrawScope.drawCircle-VaOC9Bg$default(((Y)f0), v1, ((Y)f0).toPx-0680j_4(g0.INSTANCE.getClockDialSelectorCenterContainerSize-D9Ej5fM()) / 2.0f, s.getCenter-uvyYCjk(((Y)f0).getSize-NH-jbRc()), 0.0f, null, null, 0, 120, null);
        DrawScope.drawCircle-VaOC9Bg$default(((Y)f0), this.$colors.clockDialContentColor-vNxB06k$material3_release(true), f1 / 2.0f, v, 0.0f, null, null, K.Companion.getDstOver-0nO6VwU(), 56, null);
    }
}

