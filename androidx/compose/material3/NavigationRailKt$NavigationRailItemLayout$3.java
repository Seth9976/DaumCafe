package androidx.compose.material3;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class NavigationRailKt.NavigationRailItemLayout.3 extends Lambda implements p {
    final int $$changed;
    final boolean $alwaysShowLabel;
    final a $animationProgress;
    final p $icon;
    final p $indicator;
    final p $indicatorRipple;
    final p $label;

    public NavigationRailKt.NavigationRailItemLayout.3(p p0, p p1, p p2, p p3, boolean z, a a0, int v) {
        this.$indicatorRipple = p0;
        this.$indicator = p1;
        this.$icon = p2;
        this.$label = p3;
        this.$alwaysShowLabel = z;
        this.$animationProgress = a0;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        NavigationRailKt.access$NavigationRailItemLayout(this.$indicatorRipple, this.$indicator, this.$icon, this.$label, this.$alwaysShowLabel, this.$animationProgress, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

