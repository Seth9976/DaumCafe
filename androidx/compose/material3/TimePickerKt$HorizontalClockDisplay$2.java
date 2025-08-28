package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TimePickerKt.HorizontalClockDisplay.2 extends Lambda implements p {
    final int $$changed;
    final F2 $colors;
    final L2 $state;

    public TimePickerKt.HorizontalClockDisplay.2(L2 l20, F2 f20, int v) {
        this.$state = l20;
        this.$colors = f20;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        TimePickerKt.access$HorizontalClockDisplay(this.$state, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

