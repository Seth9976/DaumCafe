package androidx.compose.material3;

import U7.l;
import androidx.compose.runtime.a2;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class CheckboxKt.CheckboxImpl.1.1 extends Lambda implements l {
    final a2 $borderColor;
    final a2 $boxColor;
    final x $checkCache;
    final a2 $checkCenterGravitationShiftFraction;
    final a2 $checkColor;
    final a2 $checkDrawFraction;

    public CheckboxKt.CheckboxImpl.1.1(a2 a20, a2 a21, a2 a22, a2 a23, a2 a24, x x0) {
        this.$boxColor = a20;
        this.$borderColor = a21;
        this.$checkColor = a22;
        this.$checkDrawFraction = a23;
        this.$checkCenterGravitationShiftFraction = a24;
        this.$checkCache = x0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((DrawScope)object0));
        return L.INSTANCE;
    }

    public final void invoke(DrawScope drawScope0) {
        float f = (float)Math.floor(drawScope0.toPx-0680j_4(CheckboxKt.access$getStrokeWidth$p()));
        CheckboxKt.access$drawBox-1wkBAMs(drawScope0, ((b0)this.$boxColor.getValue()).unbox-impl(), ((b0)this.$borderColor.getValue()).unbox-impl(), drawScope0.toPx-0680j_4(CheckboxKt.access$getRadiusSize$p()), f);
        CheckboxKt.access$drawCheck-3IgeMak(drawScope0, ((b0)this.$checkColor.getValue()).unbox-impl(), ((Number)this.$checkDrawFraction.getValue()).floatValue(), ((Number)this.$checkCenterGravitationShiftFraction.getValue()).floatValue(), f, this.$checkCache);
    }
}

