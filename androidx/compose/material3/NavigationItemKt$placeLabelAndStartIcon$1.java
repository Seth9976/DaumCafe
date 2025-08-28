package androidx.compose.material3;

import U7.l;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NavigationItemKt.placeLabelAndStartIcon.1 extends Lambda implements l {
    final N0 $iconPlaceable;
    final int $iconX;
    final int $iconY;
    final N0 $indicatorPlaceable;
    final N0 $indicatorRipplePlaceable;
    final int $indicatorX;
    final int $indicatorY;
    final N0 $labelPlaceable;
    final int $labelX;
    final int $labelY;
    final int $rippleX;
    final int $rippleY;

    public NavigationItemKt.placeLabelAndStartIcon.1(N0 n00, int v, int v1, N0 n01, int v2, int v3, N0 n02, int v4, int v5, N0 n03, int v6, int v7) {
        this.$indicatorPlaceable = n00;
        this.$indicatorX = v;
        this.$indicatorY = v1;
        this.$labelPlaceable = n01;
        this.$labelX = v2;
        this.$labelY = v3;
        this.$iconPlaceable = n02;
        this.$iconX = v4;
        this.$iconY = v5;
        this.$indicatorRipplePlaceable = n03;
        this.$rippleX = v6;
        this.$rippleY = v7;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((M0)object0));
        return L.INSTANCE;
    }

    public final void invoke(M0 m00) {
        M0.placeRelative$default(m00, this.$indicatorPlaceable, this.$indicatorX, this.$indicatorY, 0.0f, 4, null);
        M0.placeRelative$default(m00, this.$labelPlaceable, this.$labelX, this.$labelY, 0.0f, 4, null);
        M0.placeRelative$default(m00, this.$iconPlaceable, this.$iconX, this.$iconY, 0.0f, 4, null);
        M0.placeRelative$default(m00, this.$indicatorRipplePlaceable, this.$rippleX, this.$rippleY, 0.0f, 4, null);
    }
}

