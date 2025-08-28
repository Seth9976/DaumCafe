package androidx.compose.material3;

import U7.l;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.h;
import androidx.compose.ui.semantics.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DateRangePickerDefaults.DateRangePickerHeadline.4.1 extends Lambda implements l {
    final String $endHeadlineDescription;
    final String $startHeadlineDescription;

    public DateRangePickerDefaults.DateRangePickerHeadline.4.1(String s, String s1) {
        this.$startHeadlineDescription = s;
        this.$endHeadlineDescription = s1;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((w)object0));
        return L.INSTANCE;
    }

    public final void invoke(w w0) {
        SemanticsPropertiesKt.setLiveRegion-hR3wRGc(w0, h.Companion.getPolite-0phEisY());
        SemanticsPropertiesKt.setContentDescription(w0, this.$startHeadlineDescription + ", " + this.$endHeadlineDescription);
    }
}

