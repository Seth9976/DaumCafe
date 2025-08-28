package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TimePickerKt.ClockText.4 extends Lambda implements p {
    final int $$changed;
    final boolean $autoSwitchToMinute;
    final w $modifier;
    final AnalogTimePickerState $state;
    final int $value;

    public TimePickerKt.ClockText.4(w w0, AnalogTimePickerState analogTimePickerState0, int v, boolean z, int v1) {
        this.$modifier = w0;
        this.$state = analogTimePickerState0;
        this.$value = v;
        this.$autoSwitchToMinute = z;
        this.$$changed = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        TimePickerKt.access$ClockText(this.$modifier, this.$state, this.$value, this.$autoSwitchToMinute, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

