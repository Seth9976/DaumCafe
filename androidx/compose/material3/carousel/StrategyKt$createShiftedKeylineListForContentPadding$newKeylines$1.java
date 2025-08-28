package androidx.compose.material3.carousel;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/material3/carousel/t;", "Lkotlin/L;", "invoke", "(Landroidx/compose/material3/carousel/t;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class StrategyKt.createShiftedKeylineListForContentPadding.newKeylines.1 extends Lambda implements l {
    final r $from;
    final float $sizeReduction;

    public StrategyKt.createShiftedKeylineListForContentPadding.newKeylines.1(r r0, float f) {
        this.$from = r0;
        this.$sizeReduction = f;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((t)object0));
        return L.INSTANCE;
    }

    public final void invoke(t t0) {
        r r0 = this.$from;
        float f = this.$sizeReduction;
        int v = r0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            p p0 = (p)r0.get(v1);
            ((v)t0).add(p0.getSize() - Math.abs(f), p0.isAnchor());
        }
    }
}

