package androidx.compose.material3;

import U7.l;
import androidx.compose.animation.j0;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NavigationRailKt.placeIcon.1 extends Lambda implements l {
    final int $height;
    final N0 $iconPlaceable;
    final int $iconX;
    final int $iconY;
    final N0 $indicatorPlaceable;
    final N0 $indicatorRipplePlaceable;
    final int $rippleX;
    final int $rippleY;
    final int $width;

    public NavigationRailKt.placeIcon.1(N0 n00, N0 n01, int v, int v1, N0 n02, int v2, int v3, int v4, int v5) {
        this.$indicatorPlaceable = n00;
        this.$iconPlaceable = n01;
        this.$iconX = v;
        this.$iconY = v1;
        this.$indicatorRipplePlaceable = n02;
        this.$rippleX = v2;
        this.$rippleY = v3;
        this.$width = v4;
        this.$height = v5;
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
            M0.placeRelative$default(m00, n00, j0.C(n00, this.$width, 2), j0.g(n00, this.$height, 2), 0.0f, 4, null);
        }
        M0.placeRelative$default(m00, this.$iconPlaceable, this.$iconX, this.$iconY, 0.0f, 4, null);
        M0.placeRelative$default(m00, this.$indicatorRipplePlaceable, this.$rippleX, this.$rippleY, 0.0f, 4, null);
    }
}

