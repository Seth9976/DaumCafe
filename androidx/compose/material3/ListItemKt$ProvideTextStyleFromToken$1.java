package androidx.compose.material3;

import U7.p;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ListItemKt.ProvideTextStyleFromToken.1 extends Lambda implements p {
    final int $$changed;
    final long $color;
    final p $content;
    final TypographyKeyTokens $textToken;

    public ListItemKt.ProvideTextStyleFromToken.1(long v, TypographyKeyTokens typographyKeyTokens0, p p0, int v1) {
        this.$color = v;
        this.$textToken = typographyKeyTokens0;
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
        ListItemKt.access$ProvideTextStyleFromToken-3J-VO9M(this.$color, this.$textToken, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

