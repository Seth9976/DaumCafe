package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TimePickerKt.TimeSelector.4 extends Lambda implements p {
    final int $$changed;
    final F2 $colors;
    final w $modifier;
    final int $selection;
    final L2 $state;
    final int $value;

    public TimePickerKt.TimeSelector.4(w w0, int v, L2 l20, int v1, F2 f20, int v2) {
        this.$modifier = w0;
        this.$value = v;
        this.$state = l20;
        this.$selection = v1;
        this.$colors = f20;
        this.$$changed = v2;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        TimePickerKt.access$TimeSelector-SAnMeKU(this.$modifier, this.$value, this.$state, this.$selection, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

