package androidx.compose.animation;

import U7.l;
import androidx.compose.runtime.a2;
import androidx.compose.ui.graphics.J1;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/x0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/x0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class EnterExitTransitionKt.createGraphicsLayerBlock.1.1.block.1 extends Lambda implements l {
    final a2 $alpha;
    final a2 $scale;
    final a2 $transformOrigin;

    public EnterExitTransitionKt.createGraphicsLayerBlock.1.1.block.1(a2 a20, a2 a21, a2 a22) {
        this.$alpha = a20;
        this.$scale = a21;
        this.$transformOrigin = a22;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((x0)object0));
        return L.INSTANCE;
    }

    public final void invoke(x0 x00) {
        float f = 1.0f;
        ((q1)x00).setAlpha((this.$alpha == null ? 1.0f : ((Number)this.$alpha.getValue()).floatValue()));
        ((q1)x00).setScaleX((this.$scale == null ? 1.0f : ((Number)this.$scale.getValue()).floatValue()));
        a2 a20 = this.$scale;
        if(a20 != null) {
            f = ((Number)a20.getValue()).floatValue();
        }
        ((q1)x00).setScaleY(f);
        ((q1)x00).setTransformOrigin-__ExYCQ((this.$transformOrigin == null ? J1.Companion.getCenter-SzJe1aQ() : ((J1)this.$transformOrigin.getValue()).unbox-impl()));
    }
}

