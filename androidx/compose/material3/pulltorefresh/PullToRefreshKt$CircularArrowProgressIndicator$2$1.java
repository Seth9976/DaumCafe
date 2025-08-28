package androidx.compose.material3.pulltorefresh;

import B.e;
import O.m;
import O.s;
import U7.a;
import U7.l;
import androidx.compose.runtime.a2;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PullToRefreshKt.CircularArrowProgressIndicator.2.1 extends Lambda implements l {
    final a2 $alphaState;
    final long $color;
    final U0 $path;
    final a $progress;

    public PullToRefreshKt.CircularArrowProgressIndicator.2.1(a a0, a2 a20, long v, U0 u00) {
        this.$progress = a0;
        this.$alphaState = a20;
        this.$color = v;
        this.$path = u00;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((DrawScope)object0));
        return L.INSTANCE;
    }

    public final void invoke(DrawScope drawScope0) {
        androidx.compose.material3.pulltorefresh.a a0 = PullToRefreshKt.access$ArrowValues(((Number)this.$progress.invoke()).floatValue());
        float f = ((Number)this.$alphaState.getValue()).floatValue();
        float f1 = a0.getRotation();
        long v = drawScope0.getCenter-F1C5BW0();
        b b0 = (b)drawScope0.getDrawContext();
        long v1 = b0.getSize-NH-jbRc();
        b0.getCanvas().save();
        try {
            ((d)b0.getTransform()).rotate-Uv8p0NA(f1, v);
            float f2 = drawScope0.toPx-0680j_4(PullToRefreshKt.access$getArcRadius$p());
            float f3 = drawScope0.toPx-0680j_4(PullToRefreshKt.access$getStrokeWidth$p());
            O.l l0 = m.Rect-3MmeM6k(s.getCenter-uvyYCjk(drawScope0.getSize-NH-jbRc()), f3 / 2.0f + f2);
            PullToRefreshKt.access$drawCircularIndicator-KzyDr3Q(drawScope0, this.$color, f, a0, l0, PullToRefreshKt.access$getStrokeWidth$p());
            PullToRefreshKt.access$drawArrow-uDrxG_w(drawScope0, this.$path, l0, this.$color, f, a0, PullToRefreshKt.access$getStrokeWidth$p());
        }
        catch(Throwable throwable0) {
            e.A(b0, v1);
            throw throwable0;
        }
        e.A(b0, v1);
    }
}

