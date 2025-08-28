package androidx.compose.foundation.text;

import U7.a;
import androidx.compose.ui.text.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/text/i;", "invoke", "()Landroidx/compose/ui/text/i;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BasicTextKt.LayoutWithLinksAndInlineContent.styledText.1.1 extends Lambda implements a {
    final i $text;
    final TextLinkScope $textScope;

    public BasicTextKt.LayoutWithLinksAndInlineContent.styledText.1.1(TextLinkScope textLinkScope0, i i0) {
        this.$textScope = textLinkScope0;
        this.$text = i0;
        super(0);
    }

    public final i invoke() {
        TextLinkScope textLinkScope0 = this.$textScope;
        if(textLinkScope0 != null) {
            i i0 = textLinkScope0.applyAnnotators$foundation_release();
            return i0 == null ? this.$text : i0;
        }
        return this.$text;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

