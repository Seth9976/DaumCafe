package androidx.compose.material3;

import U7.p;
import androidx.compose.foundation.interaction.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class LabelKt.HandleInteractions.2 extends Lambda implements p {
    final int $$changed;
    final boolean $enabled;
    final o $interactionSource;
    final S2 $state;

    public LabelKt.HandleInteractions.2(boolean z, S2 s20, o o0, int v) {
        this.$enabled = z;
        this.$state = s20;
        this.$interactionSource = o0;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.o o0, int v) {
        LabelKt.access$HandleInteractions(this.$enabled, this.$state, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

