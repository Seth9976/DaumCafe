package androidx.compose.material3;

import U7.l;
import U7.p;
import Z7.q;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.internal.n;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DateRangePickerKt.VerticalMonthsList.3 extends Lambda implements p {
    final int $$changed;
    final n $calendarModel;
    final DatePickerColors $colors;
    final d0 $dateFormatter;
    final LazyListState $lazyListState;
    final p $onDatesSelectionChange;
    final l $onDisplayedMonthChange;
    final Z1 $selectableDates;
    final Long $selectedEndDateMillis;
    final Long $selectedStartDateMillis;
    final q $yearRange;

    public DateRangePickerKt.VerticalMonthsList.3(LazyListState lazyListState0, Long long0, Long long1, p p0, l l0, n n0, q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0, int v) {
        this.$lazyListState = lazyListState0;
        this.$selectedStartDateMillis = long0;
        this.$selectedEndDateMillis = long1;
        this.$onDatesSelectionChange = p0;
        this.$onDisplayedMonthChange = l0;
        this.$calendarModel = n0;
        this.$yearRange = q0;
        this.$dateFormatter = d00;
        this.$selectableDates = z10;
        this.$colors = datePickerColors0;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        DateRangePickerKt.access$VerticalMonthsList(this.$lazyListState, this.$selectedStartDateMillis, this.$selectedEndDateMillis, this.$onDatesSelectionChange, this.$onDisplayedMonthChange, this.$calendarModel, this.$yearRange, this.$dateFormatter, this.$selectableDates, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

