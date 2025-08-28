package androidx.compose.material3;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DatePickerKt.Year.3 extends Lambda implements p {
    final int $$changed;
    final DatePickerColors $colors;
    final p $content;
    final boolean $currentYear;
    final String $description;
    final boolean $enabled;
    final w $modifier;
    final a $onClick;
    final boolean $selected;

    public DatePickerKt.Year.3(w w0, boolean z, boolean z1, a a0, boolean z2, String s, DatePickerColors datePickerColors0, p p0, int v) {
        this.$modifier = w0;
        this.$selected = z;
        this.$currentYear = z1;
        this.$onClick = a0;
        this.$enabled = z2;
        this.$description = s;
        this.$colors = datePickerColors0;
        this.$content = p0;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        DatePickerKt.access$Year(this.$modifier, this.$selected, this.$currentYear, this.$onClick, this.$enabled, this.$description, this.$colors, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

