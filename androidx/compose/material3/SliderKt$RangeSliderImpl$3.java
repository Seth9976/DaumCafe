package androidx.compose.material3;

import U7.p;
import U7.q;
import androidx.compose.foundation.interaction.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SliderKt.RangeSliderImpl.3 extends Lambda implements p {
    final int $$changed;
    final boolean $enabled;
    final o $endInteractionSource;
    final q $endThumb;
    final w $modifier;
    final o $startInteractionSource;
    final q $startThumb;
    final RangeSliderState $state;
    final q $track;

    public SliderKt.RangeSliderImpl.3(w w0, RangeSliderState rangeSliderState0, boolean z, o o0, o o1, q q0, q q1, q q2, int v) {
        this.$modifier = w0;
        this.$state = rangeSliderState0;
        this.$enabled = z;
        this.$startInteractionSource = o0;
        this.$endInteractionSource = o1;
        this.$startThumb = q0;
        this.$endThumb = q1;
        this.$track = q2;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.o o0, int v) {
        SliderKt.access$RangeSliderImpl(this.$modifier, this.$state, this.$enabled, this.$startInteractionSource, this.$endInteractionSource, this.$startThumb, this.$endThumb, this.$track, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

