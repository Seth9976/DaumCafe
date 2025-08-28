package androidx.compose.foundation.text;

import U7.l;
import U7.p;
import androidx.compose.runtime.o;
import java.util.Arrays;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TextLinkScope.StyleAnnotation.2 extends Lambda implements p {
    final int $$changed;
    final l $block;
    final Object[] $keys;
    final TextLinkScope $tmp1_rcvr;

    public TextLinkScope.StyleAnnotation.2(TextLinkScope textLinkScope0, Object[] arr_object, l l0, int v) {
        this.$tmp1_rcvr = textLinkScope0;
        this.$keys = arr_object;
        this.$block = l0;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        Object[] arr_object = Arrays.copyOf(this.$keys, this.$keys.length);
        TextLinkScope.access$StyleAnnotation(this.$tmp1_rcvr, arr_object, this.$block, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

