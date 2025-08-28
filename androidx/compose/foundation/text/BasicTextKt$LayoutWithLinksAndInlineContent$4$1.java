package androidx.compose.foundation.text;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class BasicTextKt.LayoutWithLinksAndInlineContent.4.1 extends Lambda implements a {
    final TextLinkScope $textScope;

    public BasicTextKt.LayoutWithLinksAndInlineContent.4.1(TextLinkScope textLinkScope0) {
        this.$textScope = textLinkScope0;
        super(0);
    }

    public final Boolean invoke() {
        return this.$textScope == null ? false : Boolean.valueOf(((Boolean)this.$textScope.getShouldMeasureLinks().invoke()).booleanValue());
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

