package androidx.compose.foundation.text;

import androidx.compose.ui.graphics.r;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.g;
import g0.x;
import g0.y;

public final class f0 implements n0 {
    public final TextLinkScope a;
    public final g b;

    public f0(TextLinkScope textLinkScope0, g g0) {
        super();
        this.a = textLinkScope0;
        this.b = g0;
    }

    @Override  // androidx.compose.foundation.text.n0
    public final k0 measure(l0 l00) {
        a0 a00 = this.a.getTextLayoutResult();
        if(a00 == null) {
            return l00.layout(0, 0, TextLinkScope.textRange.1.layoutResult.1.INSTANCE);
        }
        g g0 = TextLinkScope.b(this.b, a00);
        if(g0 == null) {
            return l00.layout(0, 0, TextLinkScope.textRange.1.updatedRange.1.INSTANCE);
        }
        x x0 = y.roundToIntRect(((r)a00.getPathForRange(g0.getStart(), g0.getEnd())).getBounds());
        return l00.layout(x0.getWidth(), x0.getHeight(), new TextLinkScope.textRange.1.1(x0));
    }
}

