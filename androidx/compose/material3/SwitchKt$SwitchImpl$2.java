package androidx.compose.material3;

import U7.p;
import androidx.compose.foundation.interaction.m;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SwitchKt.SwitchImpl.2 extends Lambda implements p {
    final int $$changed;
    final boolean $checked;
    final x2 $colors;
    final boolean $enabled;
    final m $interactionSource;
    final w $modifier;
    final p $thumbContent;
    final w1 $thumbShape;

    public SwitchKt.SwitchImpl.2(w w0, boolean z, boolean z1, x2 x20, p p0, m m0, w1 w10, int v) {
        this.$modifier = w0;
        this.$checked = z;
        this.$enabled = z1;
        this.$colors = x20;
        this.$thumbContent = p0;
        this.$interactionSource = m0;
        this.$thumbShape = w10;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        SwitchKt.access$SwitchImpl(this.$modifier, this.$checked, this.$enabled, this.$colors, this.$thumbContent, this.$interactionSource, this.$thumbShape, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

