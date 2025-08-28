package androidx.compose.material3.internal;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TextFieldImplKt.Decoration.2 extends Lambda implements p {
    final int $$changed;
    final p $content;
    final long $contentColor;

    public TextFieldImplKt.Decoration.2(long v, p p0, int v1) {
        this.$contentColor = v;
        this.$content = p0;
        this.$$changed = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        TextFieldImplKt.access$Decoration-Iv8Zu3U(this.$contentColor, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

