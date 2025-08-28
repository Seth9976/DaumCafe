package androidx.compose.material3;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.w1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TimePickerKt.ToggleItem.2 extends Lambda implements p {
    final int $$changed;
    final boolean $checked;
    final F2 $colors;
    final q $content;
    final a $onClick;
    final w1 $shape;

    public TimePickerKt.ToggleItem.2(boolean z, w1 w10, a a0, F2 f20, q q0, int v) {
        this.$checked = z;
        this.$shape = w10;
        this.$onClick = a0;
        this.$colors = f20;
        this.$content = q0;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        TimePickerKt.access$ToggleItem(this.$checked, this.$shape, this.$onClick, this.$colors, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

