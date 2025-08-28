package androidx.compose.foundation.text;

import U7.l;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.text.g;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/x0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/x0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextLinkScope.clipLink.1 extends Lambda implements l {
    final g $link;

    public TextLinkScope.clipLink.1(TextLinkScope textLinkScope0, g g0) {
        TextLinkScope.this = textLinkScope0;
        this.$link = g0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((x0)object0));
        return L.INSTANCE;
    }

    public final void invoke(x0 x00) {
        w1 w10 = TextLinkScope.access$shapeForRange(TextLinkScope.this, this.$link);
        if(w10 != null) {
            ((q1)x00).setShape(w10);
            ((q1)x00).setClip(true);
        }
    }
}

