package androidx.compose.material3;

import U7.l;
import U7.p;
import androidx.compose.foundation.text.B;
import androidx.compose.foundation.text.D;
import androidx.compose.runtime.o;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TimePickerKt.TimePickerTextField.3 extends Lambda implements p {
    final int $$changed;
    final int $$default;
    final F2 $colors;
    final B $keyboardActions;
    final D $keyboardOptions;
    final w $modifier;
    final l $onValueChange;
    final int $selection;
    final L2 $state;
    final Y $value;

    public TimePickerKt.TimePickerTextField.3(w w0, Y y0, l l0, L2 l20, int v, D d0, B b0, F2 f20, int v1, int v2) {
        this.$modifier = w0;
        this.$value = y0;
        this.$onValueChange = l0;
        this.$state = l20;
        this.$selection = v;
        this.$keyboardOptions = d0;
        this.$keyboardActions = b0;
        this.$colors = f20;
        this.$$changed = v1;
        this.$$default = v2;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        TimePickerKt.access$TimePickerTextField-1vLObsk(this.$modifier, this.$value, this.$onValueChange, this.$state, this.$selection, this.$keyboardOptions, this.$keyboardActions, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
    }
}

