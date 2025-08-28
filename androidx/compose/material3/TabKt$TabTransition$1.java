package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TabKt.TabTransition.1 extends Lambda implements p {
    final int $$changed;
    final long $activeColor;
    final p $content;
    final long $inactiveColor;
    final boolean $selected;

    public TabKt.TabTransition.1(long v, long v1, boolean z, p p0, int v2) {
        this.$activeColor = v;
        this.$inactiveColor = v1;
        this.$selected = z;
        this.$content = p0;
        this.$$changed = v2;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        TabKt.access$TabTransition-Klgx-Pg(this.$activeColor, this.$inactiveColor, this.$selected, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

