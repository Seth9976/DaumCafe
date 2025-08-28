package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ListItemKt.ListItemLayout.1 extends Lambda implements p {
    final int $$changed;
    final p $headline;
    final p $leading;
    final p $overline;
    final p $supporting;
    final p $trailing;

    public ListItemKt.ListItemLayout.1(p p0, p p1, p p2, p p3, p p4, int v) {
        this.$leading = p0;
        this.$trailing = p1;
        this.$headline = p2;
        this.$overline = p3;
        this.$supporting = p4;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        ListItemKt.access$ListItemLayout(this.$leading, this.$trailing, this.$headline, this.$overline, this.$supporting, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

