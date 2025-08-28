package androidx.compose.material3;

import U7.p;
import U7.q;
import androidx.compose.foundation.layout.p1;
import androidx.compose.runtime.o;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class AppBarKt.TwoRowsTopAppBar.7 extends Lambda implements p {
    final int $$changed;
    final int $$changed1;
    final int $$default;
    final q $actions;
    final float $collapsedHeight;
    final T2 $colors;
    final float $expandedHeight;
    final w $modifier;
    final p $navigationIcon;
    final U2 $scrollBehavior;
    final p $smallTitle;
    final k0 $smallTitleTextStyle;
    final p $title;
    final float $titleBottomPadding;
    final k0 $titleTextStyle;
    final p1 $windowInsets;

    public AppBarKt.TwoRowsTopAppBar.7(w w0, p p0, k0 k00, float f, p p1, k0 k01, p p2, q q0, float f1, float f2, p1 p10, T2 t20, U2 u20, int v, int v1, int v2) {
        this.$modifier = w0;
        this.$title = p0;
        this.$titleTextStyle = k00;
        this.$titleBottomPadding = f;
        this.$smallTitle = p1;
        this.$smallTitleTextStyle = k01;
        this.$navigationIcon = p2;
        this.$actions = q0;
        this.$collapsedHeight = f1;
        this.$expandedHeight = f2;
        this.$windowInsets = p10;
        this.$colors = t20;
        this.$scrollBehavior = u20;
        this.$$changed = v;
        this.$$changed1 = v1;
        this.$$default = v2;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        AppBarKt.access$TwoRowsTopAppBar-nS6u9G4(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$collapsedHeight, this.$expandedHeight, this.$windowInsets, this.$colors, this.$scrollBehavior, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
    }
}

