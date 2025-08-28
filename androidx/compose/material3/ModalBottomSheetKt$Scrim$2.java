package androidx.compose.material3;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ModalBottomSheetKt.Scrim.2 extends Lambda implements p {
    final int $$changed;
    final long $color;
    final a $onDismissRequest;
    final boolean $visible;

    public ModalBottomSheetKt.Scrim.2(long v, a a0, boolean z, int v1) {
        this.$color = v;
        this.$onDismissRequest = a0;
        this.$visible = z;
        this.$$changed = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        ModalBottomSheetKt.access$Scrim-3J-VO9M(this.$color, this.$onDismissRequest, this.$visible, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

