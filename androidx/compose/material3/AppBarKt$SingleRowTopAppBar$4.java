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
final class AppBarKt.SingleRowTopAppBar.4 extends Lambda implements p {
    final int $$changed;
    final int $$default;
    final q $actions;
    final boolean $centeredTitle;
    final T2 $colors;
    final float $expandedHeight;
    final w $modifier;
    final p $navigationIcon;
    final U2 $scrollBehavior;
    final p $title;
    final k0 $titleTextStyle;
    final p1 $windowInsets;

    public AppBarKt.SingleRowTopAppBar.4(w w0, p p0, k0 k00, boolean z, p p1, q q0, float f, p1 p10, T2 t20, U2 u20, int v, int v1) {
        this.$modifier = w0;
        this.$title = p0;
        this.$titleTextStyle = k00;
        this.$centeredTitle = z;
        this.$navigationIcon = p1;
        this.$actions = q0;
        this.$expandedHeight = f;
        this.$windowInsets = p10;
        this.$colors = t20;
        this.$scrollBehavior = u20;
        this.$$changed = v;
        this.$$default = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        AppBarKt.access$SingleRowTopAppBar-cJHQLPU(this.$modifier, this.$title, this.$titleTextStyle, this.$centeredTitle, this.$navigationIcon, this.$actions, this.$expandedHeight, this.$windowInsets, this.$colors, this.$scrollBehavior, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
    }
}

