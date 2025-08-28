package androidx.compose.material3;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DatePickerKt.MonthsNavigation.2 extends Lambda implements p {
    final int $$changed;
    final DatePickerColors $colors;
    final w $modifier;
    final boolean $nextAvailable;
    final a $onNextClicked;
    final a $onPreviousClicked;
    final a $onYearPickerButtonClicked;
    final boolean $previousAvailable;
    final String $yearPickerText;
    final boolean $yearPickerVisible;

    public DatePickerKt.MonthsNavigation.2(w w0, boolean z, boolean z1, boolean z2, String s, a a0, a a1, a a2, DatePickerColors datePickerColors0, int v) {
        this.$modifier = w0;
        this.$nextAvailable = z;
        this.$previousAvailable = z1;
        this.$yearPickerVisible = z2;
        this.$yearPickerText = s;
        this.$onNextClicked = a0;
        this.$onPreviousClicked = a1;
        this.$onYearPickerButtonClicked = a2;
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
        DatePickerKt.access$MonthsNavigation(this.$modifier, this.$nextAvailable, this.$previousAvailable, this.$yearPickerVisible, this.$yearPickerText, this.$onNextClicked, this.$onPreviousClicked, this.$onYearPickerButtonClicked, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

