package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DateRangePickerDefaults.DateRangePickerHeadline.6 extends Lambda implements p {
    final int $$changed;
    final int $$changed1;
    final d0 $dateFormatter;
    final p $datesDelimiter;
    final int $displayMode;
    final p $endDatePlaceholder;
    final String $endDateText;
    final w $modifier;
    final Long $selectedEndDateMillis;
    final Long $selectedStartDateMillis;
    final p $startDatePlaceholder;
    final String $startDateText;
    final DateRangePickerDefaults $tmp7_rcvr;

    public DateRangePickerDefaults.DateRangePickerHeadline.6(DateRangePickerDefaults dateRangePickerDefaults0, Long long0, Long long1, int v, d0 d00, w w0, String s, String s1, p p0, p p1, p p2, int v1, int v2) {
        this.$tmp7_rcvr = dateRangePickerDefaults0;
        this.$selectedStartDateMillis = long0;
        this.$selectedEndDateMillis = long1;
        this.$displayMode = v;
        this.$dateFormatter = d00;
        this.$modifier = w0;
        this.$startDateText = s;
        this.$endDateText = s1;
        this.$startDatePlaceholder = p0;
        this.$endDatePlaceholder = p1;
        this.$datesDelimiter = p2;
        this.$$changed = v1;
        this.$$changed1 = v2;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        DateRangePickerDefaults.access$DateRangePickerHeadline-0YIUgSQ(this.$tmp7_rcvr, this.$selectedStartDateMillis, this.$selectedEndDateMillis, this.$displayMode, this.$dateFormatter, this.$modifier, this.$startDateText, this.$endDateText, this.$startDatePlaceholder, this.$endDatePlaceholder, this.$datesDelimiter, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1));
    }
}

