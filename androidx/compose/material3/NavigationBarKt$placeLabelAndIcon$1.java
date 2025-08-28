package androidx.compose.material3;

import U7.l;
import W7.d;
import androidx.compose.animation.j0;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.q0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NavigationBarKt.placeLabelAndIcon.1 extends Lambda implements l {
    final boolean $alwaysShowLabel;
    final float $animationProgress;
    final int $containerWidth;
    final N0 $iconPlaceable;
    final int $iconX;
    final N0 $indicatorPlaceable;
    final N0 $indicatorRipplePlaceable;
    final N0 $labelPlaceable;
    final int $labelX;
    final float $labelY;
    final float $offset;
    final int $rippleX;
    final float $rippleY;
    final float $selectedIconY;
    final q0 $this_placeLabelAndIcon;

    public NavigationBarKt.placeLabelAndIcon.1(N0 n00, boolean z, float f, N0 n01, int v, float f1, float f2, N0 n02, int v1, float f3, N0 n03, int v2, float f4, int v3, q0 q00) {
        this.$indicatorPlaceable = n00;
        this.$alwaysShowLabel = z;
        this.$animationProgress = f;
        this.$labelPlaceable = n01;
        this.$labelX = v;
        this.$labelY = f1;
        this.$offset = f2;
        this.$iconPlaceable = n02;
        this.$iconX = v1;
        this.$selectedIconY = f3;
        this.$indicatorRipplePlaceable = n03;
        this.$rippleX = v2;
        this.$rippleY = f4;
        this.$containerWidth = v3;
        this.$this_placeLabelAndIcon = q00;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((M0)object0));
        return L.INSTANCE;
    }

    public final void invoke(M0 m00) {
        N0 n00 = this.$indicatorPlaceable;
        if(n00 != null) {
            int v = j0.C(n00, this.$containerWidth, 2);
            float f = (float)this.$this_placeLabelAndIcon.roundToPx-0680j_4(NavigationBarKt.getIndicatorVerticalPadding());
            M0.placeRelative$default(m00, n00, v, d.roundToInt(this.$selectedIconY - f + this.$offset), 0.0f, 4, null);
        }
        if(this.$alwaysShowLabel || this.$animationProgress != 0.0f) {
            int v1 = d.roundToInt(this.$labelY + this.$offset);
            M0.placeRelative$default(m00, this.$labelPlaceable, this.$labelX, v1, 0.0f, 4, null);
        }
        int v2 = d.roundToInt(this.$selectedIconY + this.$offset);
        M0.placeRelative$default(m00, this.$iconPlaceable, this.$iconX, v2, 0.0f, 4, null);
        int v3 = d.roundToInt(this.$rippleY + this.$offset);
        M0.placeRelative$default(m00, this.$indicatorRipplePlaceable, this.$rippleX, v3, 0.0f, 4, null);
    }
}

