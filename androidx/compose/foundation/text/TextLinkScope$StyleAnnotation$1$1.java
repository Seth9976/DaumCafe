package androidx.compose.foundation.text;

import U7.l;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/a0;", "Landroidx/compose/runtime/Y;", "invoke", "(Landroidx/compose/runtime/a0;)Landroidx/compose/runtime/Y;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextLinkScope.StyleAnnotation.1.1 extends Lambda implements l {
    final l $block;

    public TextLinkScope.StyleAnnotation.1.1(TextLinkScope textLinkScope0, l l0) {
        TextLinkScope.this = textLinkScope0;
        this.$block = l0;
        super(1);
    }

    public final Y invoke(a0 a00) {
        TextLinkScope.access$getAnnotators$p(TextLinkScope.this).add(this.$block);
        return new g0(TextLinkScope.this, this.$block);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((a0)object0));
    }
}

