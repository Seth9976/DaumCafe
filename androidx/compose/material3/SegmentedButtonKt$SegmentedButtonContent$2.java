package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SegmentedButtonKt.SegmentedButtonContent.2 extends Lambda implements p {
    final int $$changed;
    final p $content;
    final p $icon;

    public SegmentedButtonKt.SegmentedButtonContent.2(p p0, p p1, int v) {
        this.$icon = p0;
        this.$content = p1;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        SegmentedButtonKt.access$SegmentedButtonContent(this.$icon, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

