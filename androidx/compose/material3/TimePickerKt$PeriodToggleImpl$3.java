package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TimePickerKt.PeriodToggleImpl.3 extends Lambda implements p {
    final int $$changed;
    final F2 $colors;
    final w1 $endShape;
    final n0 $measurePolicy;
    final w $modifier;
    final w1 $startShape;
    final L2 $state;

    public TimePickerKt.PeriodToggleImpl.3(w w0, L2 l20, F2 f20, n0 n00, w1 w10, w1 w11, int v) {
        this.$modifier = w0;
        this.$state = l20;
        this.$colors = f20;
        this.$measurePolicy = n00;
        this.$startShape = w10;
        this.$endShape = w11;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        TimePickerKt.access$PeriodToggleImpl(this.$modifier, this.$state, this.$colors, this.$measurePolicy, this.$startShape, this.$endShape, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

