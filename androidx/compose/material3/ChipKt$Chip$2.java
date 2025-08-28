package androidx.compose.material3;

import U7.p;
import androidx.compose.foundation.layout.O0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.k0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ChipKt.Chip.2 extends Lambda implements p {
    final D $colors;
    final boolean $enabled;
    final p $label;
    final long $labelColor;
    final k0 $labelTextStyle;
    final p $leadingIcon;
    final float $minHeight;
    final O0 $paddingValues;
    final p $trailingIcon;

    public ChipKt.Chip.2(p p0, k0 k00, long v, p p1, p p2, D d0, boolean z, float f, O0 o00) {
        this.$label = p0;
        this.$labelTextStyle = k00;
        this.$labelColor = v;
        this.$leadingIcon = p1;
        this.$trailingIcon = p2;
        this.$colors = d0;
        this.$enabled = z;
        this.$minHeight = f;
        this.$paddingValues = o00;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        long v1 = this.$colors.leadingIconContentColor-vNxB06k$material3_release(this.$enabled);
        long v2 = this.$colors.trailingIconContentColor-vNxB06k$material3_release(this.$enabled);
        ChipKt.access$ChipContent-fe0OD_I(this.$label, this.$labelTextStyle, this.$labelColor, this.$leadingIcon, null, this.$trailingIcon, v1, v2, this.$minHeight, this.$paddingValues, o0, 0x6000);
    }
}

