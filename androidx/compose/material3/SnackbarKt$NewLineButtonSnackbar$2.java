package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.text.k0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SnackbarKt.NewLineButtonSnackbar.2 extends Lambda implements p {
    final int $$changed;
    final p $action;
    final long $actionContentColor;
    final k0 $actionTextStyle;
    final p $dismissAction;
    final long $dismissActionContentColor;
    final p $text;

    public SnackbarKt.NewLineButtonSnackbar.2(p p0, p p1, p p2, k0 k00, long v, long v1, int v2) {
        this.$text = p0;
        this.$action = p1;
        this.$dismissAction = p2;
        this.$actionTextStyle = k00;
        this.$actionContentColor = v;
        this.$dismissActionContentColor = v1;
        this.$$changed = v2;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        SnackbarKt.access$NewLineButtonSnackbar-kKq0p4A(this.$text, this.$action, this.$dismissAction, this.$actionTextStyle, this.$actionContentColor, this.$dismissActionContentColor, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

