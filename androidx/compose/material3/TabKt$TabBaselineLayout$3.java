package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TabKt.TabBaselineLayout.3 extends Lambda implements p {
    final int $$changed;
    final p $icon;
    final p $text;

    public TabKt.TabBaselineLayout.3(p p0, p p1, int v) {
        this.$text = p0;
        this.$icon = p1;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        TabKt.access$TabBaselineLayout(this.$text, this.$icon, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

