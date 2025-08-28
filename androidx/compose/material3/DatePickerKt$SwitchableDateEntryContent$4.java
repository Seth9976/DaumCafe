package androidx.compose.material3;

import U7.l;
import U7.p;
import Z7.q;
import androidx.compose.material3.internal.n;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DatePickerKt.SwitchableDateEntryContent.4 extends Lambda implements p {
    final int $$changed;
    final n $calendarModel;
    final DatePickerColors $colors;
    final d0 $dateFormatter;
    final int $displayMode;
    final long $displayedMonthMillis;
    final l $onDateSelectionChange;
    final l $onDisplayedMonthChange;
    final Z1 $selectableDates;
    final Long $selectedDateMillis;
    final q $yearRange;

    public DatePickerKt.SwitchableDateEntryContent.4(Long long0, long v, int v1, l l0, l l1, n n0, q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0, int v2) {
        this.$selectedDateMillis = long0;
        this.$displayedMonthMillis = v;
        this.$displayMode = v1;
        this.$onDateSelectionChange = l0;
        this.$onDisplayedMonthChange = l1;
        this.$calendarModel = n0;
        this.$yearRange = q0;
        this.$dateFormatter = d00;
        this.$selectableDates = z10;
        this.$colors = datePickerColors0;
        this.$$changed = v2;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        DatePickerKt.access$SwitchableDateEntryContent-d7iavvg(this.$selectedDateMillis, this.$displayedMonthMillis, this.$displayMode, this.$onDateSelectionChange, this.$onDisplayedMonthChange, this.$calendarModel, this.$yearRange, this.$dateFormatter, this.$selectableDates, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

