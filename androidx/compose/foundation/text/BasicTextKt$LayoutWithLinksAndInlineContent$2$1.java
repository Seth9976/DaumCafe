package androidx.compose.foundation.text;

import U7.l;
import androidx.compose.ui.text.a0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/a0;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/text/a0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BasicTextKt.LayoutWithLinksAndInlineContent.2.1 extends Lambda implements l {
    final l $onTextLayout;
    final TextLinkScope $textScope;

    public BasicTextKt.LayoutWithLinksAndInlineContent.2.1(TextLinkScope textLinkScope0, l l0) {
        this.$textScope = textLinkScope0;
        this.$onTextLayout = l0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((a0)object0));
        return L.INSTANCE;
    }

    public final void invoke(a0 a00) {
        TextLinkScope textLinkScope0 = this.$textScope;
        if(textLinkScope0 != null) {
            textLinkScope0.setTextLayoutResult(a00);
        }
        l l0 = this.$onTextLayout;
        if(l0 != null) {
            l0.invoke(a00);
        }
    }
}

