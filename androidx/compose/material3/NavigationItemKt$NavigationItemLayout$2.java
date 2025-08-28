package androidx.compose.material3;

import U7.a;
import U7.p;
import androidx.compose.foundation.interaction.m;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.w1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class NavigationItemKt.NavigationItemLayout.2 extends Lambda implements p {
    final int $$changed;
    final int $$changed1;
    final a $animationProgress;
    final p $icon;
    final int $iconPosition;
    final long $indicatorColor;
    final float $indicatorHorizontalPadding;
    final w1 $indicatorShape;
    final float $indicatorToLabelVerticalPadding;
    final float $indicatorVerticalPadding;
    final m $interactionSource;
    final p $label;
    final float $startIconToLabelHorizontalPadding;
    final float $topIconItemVerticalPadding;

    public NavigationItemKt.NavigationItemLayout.2(m m0, long v, w1 w10, p p0, int v1, p p1, a a0, float f, float f1, float f2, float f3, float f4, int v2, int v3) {
        this.$interactionSource = m0;
        this.$indicatorColor = v;
        this.$indicatorShape = w10;
        this.$icon = p0;
        this.$iconPosition = v1;
        this.$label = p1;
        this.$animationProgress = a0;
        this.$indicatorHorizontalPadding = f;
        this.$indicatorVerticalPadding = f1;
        this.$indicatorToLabelVerticalPadding = f2;
        this.$startIconToLabelHorizontalPadding = f3;
        this.$topIconItemVerticalPadding = f4;
        this.$$changed = v2;
        this.$$changed1 = v3;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        NavigationItemKt.access$NavigationItemLayout-KmRX-Dg(this.$interactionSource, this.$indicatorColor, this.$indicatorShape, this.$icon, this.$iconPosition, this.$label, this.$animationProgress, this.$indicatorHorizontalPadding, this.$indicatorVerticalPadding, this.$indicatorToLabelVerticalPadding, this.$startIconToLabelHorizontalPadding, this.$topIconItemVerticalPadding, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1));
    }
}

