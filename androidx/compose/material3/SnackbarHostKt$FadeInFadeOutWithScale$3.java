package androidx.compose.material3;

import U7.p;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SnackbarHostKt.FadeInFadeOutWithScale.3 extends Lambda implements p {
    final int $$changed;
    final int $$default;
    final q $content;
    final p2 $current;
    final w $modifier;

    public SnackbarHostKt.FadeInFadeOutWithScale.3(p2 p20, w w0, q q0, int v, int v1) {
        this.$current = p20;
        this.$modifier = w0;
        this.$content = q0;
        this.$$changed = v;
        this.$$default = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        SnackbarHostKt.access$FadeInFadeOutWithScale(this.$current, this.$modifier, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
    }
}

