package androidx.compose.material3;

import U7.l;
import U7.r;
import Z7.q;
import androidx.compose.animation.d;
import androidx.compose.material3.internal.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u000B¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/d;", "Landroidx/compose/material3/q0;", "mode", "Lkotlin/L;", "invoke-fYndouo", "(Landroidx/compose/animation/d;ILandroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DatePickerKt.SwitchableDateEntryContent.3 extends Lambda implements r {
    final n $calendarModel;
    final DatePickerColors $colors;
    final d0 $dateFormatter;
    final long $displayedMonthMillis;
    final l $onDateSelectionChange;
    final l $onDisplayedMonthChange;
    final Z1 $selectableDates;
    final Long $selectedDateMillis;
    final q $yearRange;

    public DatePickerKt.SwitchableDateEntryContent.3(Long long0, long v, l l0, l l1, n n0, q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0) {
        this.$selectedDateMillis = long0;
        this.$displayedMonthMillis = v;
        this.$onDateSelectionChange = l0;
        this.$onDisplayedMonthChange = l1;
        this.$calendarModel = n0;
        this.$yearRange = q0;
        this.$dateFormatter = d00;
        this.$selectableDates = z10;
        this.$colors = datePickerColors0;
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.invoke-fYndouo(((d)object0), ((q0)object1).unbox-impl(), ((o)object2), ((Number)object3).intValue());
        return L.INSTANCE;
    }

    public final void invoke-fYndouo(d d0, int v, o o0, int v1) {
        p0 p00 = q0.Companion;
        if(q0.equals-impl0(v, p00.getPicker-jFl-4v0())) {
            ((s)o0).startReplaceGroup(-1870116901);
            DatePickerKt.access$DatePickerContent(this.$selectedDateMillis, this.$displayedMonthMillis, this.$onDateSelectionChange, this.$onDisplayedMonthChange, this.$calendarModel, this.$yearRange, this.$dateFormatter, this.$selectableDates, this.$colors, ((s)o0), 0);
            ((s)o0).endReplaceGroup();
            return;
        }
        if(q0.equals-impl0(v, p00.getInput-jFl-4v0())) {
            ((s)o0).startReplaceGroup(0x90889054);
            DateInputKt.DateInputContent(this.$selectedDateMillis, this.$onDateSelectionChange, this.$calendarModel, this.$yearRange, this.$dateFormatter, this.$selectableDates, this.$colors, ((s)o0), 0);
            ((s)o0).endReplaceGroup();
            return;
        }
        ((s)o0).startReplaceGroup(0x808F7ABD);
        ((s)o0).endReplaceGroup();
    }
}

