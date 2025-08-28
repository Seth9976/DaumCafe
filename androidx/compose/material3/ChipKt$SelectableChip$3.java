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
final class ChipKt.SelectableChip.3 extends Lambda implements p {
    final int $$changed;
    final int $$changed1;
    final p $avatar;
    final r $border;
    final W1 $colors;
    final Y1 $elevation;
    final boolean $enabled;
    final o $interactionSource;
    final p $label;
    final k0 $labelTextStyle;
    final p $leadingIcon;
    final float $minHeight;
    final w $modifier;
    final a $onClick;
    final O0 $paddingValues;
    final boolean $selected;
    final w1 $shape;
    final p $trailingIcon;

    public ChipKt.SelectableChip.3(boolean z, w w0, a a0, boolean z1, p p0, k0 k00, p p1, p p2, p p3, w1 w10, W1 w11, Y1 y10, r r0, float f, O0 o00, o o0, int v, int v1) {
        this.$selected = z;
        this.$modifier = w0;
        this.$onClick = a0;
        this.$enabled = z1;
        this.$label = p0;
        this.$labelTextStyle = k00;
        this.$leadingIcon = p1;
        this.$avatar = p2;
        this.$trailingIcon = p3;
        this.$shape = w10;
        this.$colors = w11;
        this.$elevation = y10;
        this.$border = r0;
        this.$minHeight = f;
        this.$paddingValues = o00;
        this.$interactionSource = o0;
        this.$$changed = v;
        this.$$changed1 = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.o o0, int v) {
        ChipKt.access$SelectableChip-u0RnIRE(this.$selected, this.$modifier, this.$onClick, this.$enabled, this.$label, this.$labelTextStyle, this.$leadingIcon, this.$avatar, this.$trailingIcon, this.$shape, this.$colors, this.$elevation, this.$border, this.$minHeight, this.$paddingValues, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1));
    }
}

