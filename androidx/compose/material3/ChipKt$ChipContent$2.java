package androidx.compose.material3;

import U7.p;
import androidx.compose.foundation.layout.O0;
import androidx.compose.runtime.o;
import androidx.compose.ui.text.k0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ChipKt.ChipContent.2 extends Lambda implements p {
    final int $$changed;
    final p $avatar;
    final p $label;
    final long $labelColor;
    final k0 $labelTextStyle;
    final p $leadingIcon;
    final long $leadingIconColor;
    final float $minHeight;
    final O0 $paddingValues;
    final p $trailingIcon;
    final long $trailingIconColor;

    public ChipKt.ChipContent.2(p p0, k0 k00, long v, p p1, p p2, p p3, long v1, long v2, float f, O0 o00, int v3) {
        this.$label = p0;
        this.$labelTextStyle = k00;
        this.$labelColor = v;
        this.$leadingIcon = p1;
        this.$avatar = p2;
        this.$trailingIcon = p3;
        this.$leadingIconColor = v1;
        this.$trailingIconColor = v2;
        this.$minHeight = f;
        this.$paddingValues = o00;
        this.$$changed = v3;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        ChipKt.access$ChipContent-fe0OD_I(this.$label, this.$labelTextStyle, this.$labelColor, this.$leadingIcon, this.$avatar, this.$trailingIcon, this.$leadingIconColor, this.$trailingIconColor, this.$minHeight, this.$paddingValues, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

