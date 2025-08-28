package androidx.compose.material3;

import U7.p;
import androidx.compose.foundation.layout.A;
import androidx.compose.foundation.layout.s;
import androidx.compose.runtime.o;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class AppBarKt.TopAppBarLayout.3 extends Lambda implements p {
    final int $$changed;
    final int $$changed1;
    final long $actionIconContentColor;
    final p $actions;
    final boolean $hideTitleSemantics;
    final w $modifier;
    final p $navigationIcon;
    final long $navigationIconContentColor;
    final R1 $scrolledOffset;
    final p $title;
    final float $titleAlpha;
    final int $titleBottomPadding;
    final long $titleContentColor;
    final s $titleHorizontalArrangement;
    final k0 $titleTextStyle;
    final A $titleVerticalArrangement;

    public AppBarKt.TopAppBarLayout.3(w w0, R1 r10, long v, long v1, long v2, p p0, k0 k00, float f, A a0, s s0, int v3, boolean z, p p1, p p2, int v4, int v5) {
        this.$modifier = w0;
        this.$scrolledOffset = r10;
        this.$navigationIconContentColor = v;
        this.$titleContentColor = v1;
        this.$actionIconContentColor = v2;
        this.$title = p0;
        this.$titleTextStyle = k00;
        this.$titleAlpha = f;
        this.$titleVerticalArrangement = a0;
        this.$titleHorizontalArrangement = s0;
        this.$titleBottomPadding = v3;
        this.$hideTitleSemantics = z;
        this.$navigationIcon = p1;
        this.$actions = p2;
        this.$$changed = v4;
        this.$$changed1 = v5;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        AppBarKt.access$TopAppBarLayout-kXwM9vE(this.$modifier, this.$scrolledOffset, this.$navigationIconContentColor, this.$titleContentColor, this.$actionIconContentColor, this.$title, this.$titleTextStyle, this.$titleAlpha, this.$titleVerticalArrangement, this.$titleHorizontalArrangement, this.$titleBottomPadding, this.$hideTitleSemantics, this.$navigationIcon, this.$actions, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1));
    }
}

