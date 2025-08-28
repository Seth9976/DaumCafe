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
final class ChipKt.SelectableChip.2 extends Lambda implements p {
    final p $avatar;
    final W1 $colors;
    final boolean $enabled;
    final p $label;
    final k0 $labelTextStyle;
    final p $leadingIcon;
    final float $minHeight;
    final O0 $paddingValues;
    final boolean $selected;
    final p $trailingIcon;

    public ChipKt.SelectableChip.2(W1 w10, boolean z, boolean z1, p p0, k0 k00, p p1, p p2, p p3, float f, O0 o00) {
        this.$colors = w10;
        this.$enabled = z;
        this.$selected = z1;
        this.$label = p0;
        this.$labelTextStyle = k00;
        this.$leadingIcon = p1;
        this.$avatar = p2;
        this.$trailingIcon = p3;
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
        long v1 = this.$colors.labelColor-WaAFU9c$material3_release(this.$enabled, this.$selected);
        long v2 = this.$colors.leadingIconContentColor-WaAFU9c$material3_release(this.$enabled, this.$selected);
        long v3 = this.$colors.trailingIconContentColor-WaAFU9c$material3_release(this.$enabled, this.$selected);
        ChipKt.access$ChipContent-fe0OD_I(this.$label, this.$labelTextStyle, v1, this.$leadingIcon, this.$avatar, this.$trailingIcon, v2, v3, this.$minHeight, this.$paddingValues, o0, 0);
    }
}

