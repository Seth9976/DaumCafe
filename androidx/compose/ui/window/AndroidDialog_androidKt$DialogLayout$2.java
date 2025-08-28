package androidx.compose.ui.window;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class AndroidDialog_androidKt.DialogLayout.2 extends Lambda implements p {
    final int $$changed;
    final int $$default;
    final p $content;
    final w $modifier;

    public AndroidDialog_androidKt.DialogLayout.2(w w0, p p0, int v, int v1) {
        this.$modifier = w0;
        this.$content = p0;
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
        AndroidDialog_androidKt.access$DialogLayout(this.$modifier, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
    }
}

