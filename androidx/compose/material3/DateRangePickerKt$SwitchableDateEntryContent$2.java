package androidx.compose.material3;

import U7.l;
import U7.p;
import U7.q;
import androidx.compose.material3.internal.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/material3/q0;", "mode", "Lkotlin/L;", "invoke-QujVXRc", "(ILandroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DateRangePickerKt.SwitchableDateEntryContent.2 extends Lambda implements q {
    final n $calendarModel;
    final DatePickerColors $colors;
    final d0 $dateFormatter;
    final long $displayedMonthMillis;
    final p $onDatesSelectionChange;
    final l $onDisplayedMonthChange;
    final Z1 $selectableDates;
    final Long $selectedEndDateMillis;
    final Long $selectedStartDateMillis;
    final Z7.q $yearRange;

    public DateRangePickerKt.SwitchableDateEntryContent.2(Long long0, Long long1, long v, p p0, l l0, n n0, Z7.q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0) {
        this.$selectedStartDateMillis = long0;
        this.$selectedEndDateMillis = long1;
        this.$displayedMonthMillis = v;
        this.$onDatesSelectionChange = p0;
        this.$onDisplayedMonthChange = l0;
        this.$calendarModel = n0;
        this.$yearRange = q0;
        this.$dateFormatter = d00;
        this.$selectableDates = z10;
        this.$colors = datePickerColors0;
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke-QujVXRc(((q0)object0).unbox-impl(), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke-QujVXRc(int v, o o0, int v1) {
        if((((v1 & 6) == 0 ? v1 | (((s)o0).changed(v) ? 4 : 2) : v1) & 19) == 18 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        p0 p00 = q0.Companion;
        if(q0.equals-impl0(v, p00.getPicker-jFl-4v0())) {
            ((s)o0).startReplaceGroup(0x90763D8F);
            DateRangePickerKt.access$DateRangePickerContent(this.$selectedStartDateMillis, this.$selectedEndDateMillis, this.$displayedMonthMillis, this.$onDatesSelectionChange, this.$onDisplayedMonthChange, this.$calendarModel, this.$yearRange, this.$dateFormatter, this.$selectableDates, this.$colors, ((s)o0), 0);
            ((s)o0).endReplaceGroup();
            return;
        }
        if(q0.equals-impl0(v, p00.getInput-jFl-4v0())) {
            ((s)o0).startReplaceGroup(0x90769088);
            DateRangeInputKt.DateRangeInputContent(this.$selectedStartDateMillis, this.$selectedEndDateMillis, this.$onDatesSelectionChange, this.$calendarModel, this.$yearRange, this.$dateFormatter, this.$selectableDates, this.$colors, ((s)o0), 0);
            ((s)o0).endReplaceGroup();
            return;
        }
        ((s)o0).startReplaceGroup(2120399965);
        ((s)o0).endReplaceGroup();
    }
}

