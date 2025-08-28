package androidx.compose.material3;

import U7.l;
import U7.p;
import Z7.q;
import androidx.compose.material3.internal.n;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DatePickerKt.YearPicker.2 extends Lambda implements p {
    final int $$changed;
    final n $calendarModel;
    final DatePickerColors $colors;
    final long $displayedMonthMillis;
    final w $modifier;
    final l $onYearSelected;
    final Z1 $selectableDates;
    final q $yearRange;

    public DatePickerKt.YearPicker.2(w w0, long v, l l0, Z1 z10, n n0, q q0, DatePickerColors datePickerColors0, int v1) {
        this.$modifier = w0;
        this.$displayedMonthMillis = v;
        this.$onYearSelected = l0;
        this.$selectableDates = z10;
        this.$calendarModel = n0;
        this.$yearRange = q0;
        this.$colors = datePickerColors0;
        this.$$changed = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        DatePickerKt.access$YearPicker(this.$modifier, this.$displayedMonthMillis, this.$onYearSelected, this.$selectableDates, this.$calendarModel, this.$yearRange, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

