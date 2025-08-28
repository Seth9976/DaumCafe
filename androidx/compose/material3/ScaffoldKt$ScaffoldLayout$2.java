package androidx.compose.material3;

import U7.p;
import U7.q;
import androidx.compose.foundation.layout.p1;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ScaffoldKt.ScaffoldLayout.2 extends Lambda implements p {
    final int $$changed;
    final p $bottomBar;
    final q $content;
    final p1 $contentWindowInsets;
    final p $fab;
    final int $fabPosition;
    final p $snackbar;
    final p $topBar;

    public ScaffoldKt.ScaffoldLayout.2(int v, p p0, q q0, p p1, p p2, p1 p10, p p3, int v1) {
        this.$fabPosition = v;
        this.$topBar = p0;
        this.$content = q0;
        this.$snackbar = p1;
        this.$fab = p2;
        this.$contentWindowInsets = p10;
        this.$bottomBar = p3;
        this.$$changed = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        ScaffoldKt.access$ScaffoldLayout-FMILGgc(this.$fabPosition, this.$topBar, this.$content, this.$snackbar, this.$fab, this.$contentWindowInsets, this.$bottomBar, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

