package androidx.compose.material3;

import U7.a;
import U7.l;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/x0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/x0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NavigationRailKt.NavigationRailItemLayout.1.2.1 extends Lambda implements l {
    final boolean $alwaysShowLabel;
    final a $animationProgress;

    public NavigationRailKt.NavigationRailItemLayout.1.2.1(boolean z, a a0) {
        this.$alwaysShowLabel = z;
        this.$animationProgress = a0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((x0)object0));
        return L.INSTANCE;
    }

    public final void invoke(x0 x00) {
        ((q1)x00).setAlpha((this.$alwaysShowLabel ? 1.0f : ((Number)this.$animationProgress.invoke()).floatValue()));
    }
}

