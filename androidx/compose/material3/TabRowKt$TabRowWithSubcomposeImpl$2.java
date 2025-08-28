package androidx.compose.material3;

import U7.p;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TabRowKt.TabRowWithSubcomposeImpl.2 extends Lambda implements p {
    final int $$changed;
    final long $containerColor;
    final long $contentColor;
    final p $divider;
    final q $indicator;
    final w $modifier;
    final p $tabs;

    public TabRowKt.TabRowWithSubcomposeImpl.2(w w0, long v, long v1, q q0, p p0, p p1, int v2) {
        this.$modifier = w0;
        this.$containerColor = v;
        this.$contentColor = v1;
        this.$indicator = q0;
        this.$divider = p0;
        this.$tabs = p1;
        this.$$changed = v2;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        TabRowKt.access$TabRowWithSubcomposeImpl-DTcfvLk(this.$modifier, this.$containerColor, this.$contentColor, this.$indicator, this.$divider, this.$tabs, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

