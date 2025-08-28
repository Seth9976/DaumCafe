package androidx.compose.material3;

import U7.a;
import U7.p;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.r;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ChipKt.Chip.3 extends Lambda implements p {
    final int $$changed;
    final int $$changed1;
    final r $border;
    final D $colors;
    final F $elevation;
    final boolean $enabled;
    final o $interactionSource;
    final p $label;
    final long $labelColor;
    final k0 $labelTextStyle;
    final p $leadingIcon;
    final float $minHeight;
    final w $modifier;
    final a $onClick;
    final O0 $paddingValues;
    final w1 $shape;
    final p $trailingIcon;

    public ChipKt.Chip.3(w w0, a a0, boolean z, p p0, k0 k00, long v, p p1, p p2, w1 w10, D d0, F f0, r r0, float f1, O0 o00, o o0, int v1, int v2) {
        this.$modifier = w0;
        this.$onClick = a0;
        this.$enabled = z;
        this.$label = p0;
        this.$labelTextStyle = k00;
        this.$labelColor = v;
        this.$leadingIcon = p1;
        this.$trailingIcon = p2;
        this.$shape = w10;
        this.$colors = d0;
        this.$elevation = f0;
        this.$border = r0;
        this.$minHeight = f1;
        this.$paddingValues = o00;
        this.$interactionSource = o0;
        this.$$changed = v1;
        this.$$changed1 = v2;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.o o0, int v) {
        ChipKt.access$Chip-nkUnTEs(this.$modifier, this.$onClick, this.$enabled, this.$label, this.$labelTextStyle, this.$labelColor, this.$leadingIcon, this.$trailingIcon, this.$shape, this.$colors, this.$elevation, this.$border, this.$minHeight, this.$paddingValues, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1));
    }
}

