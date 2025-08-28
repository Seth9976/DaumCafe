package androidx.compose.ui.layout;

import U7.p;
import androidx.compose.ui.node.V;
import g0.c;
import java.util.List;

public final class d0 extends V {
    public final g0 b;
    public final p c;

    public d0(g0 g00, p p0, String s) {
        this.b = g00;
        this.c = p0;
        super(s);
    }

    @Override  // androidx.compose.ui.node.V
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        g0 g00 = this.b;
        g0.access$getScope$p(g00).setLayoutDirection(q00.getLayoutDirection());
        g0.access$getScope$p(g00).setDensity(q00.getDensity());
        g0.access$getScope$p(g00).setFontScale(q00.getFontScale());
        p p0 = this.c;
        if(!q00.isLookingAhead() && g0.access$getRoot$p(g00).getLookaheadRoot$ui_release() != null) {
            g0.access$setCurrentPostLookaheadIndex$p(g00, 0);
            o0 o00 = (o0)p0.invoke(g0.access$getPostLookaheadMeasureScope$p(g00), c.box-impl(v));
            return new b0(o00, g00, g0.access$getCurrentPostLookaheadIndex$p(g00), o00);
        }
        g0.access$setCurrentIndex$p(g00, 0);
        o0 o01 = (o0)p0.invoke(g0.access$getScope$p(g00), c.box-impl(v));
        return new c0(o01, g00, g0.access$getCurrentIndex$p(g00), o01);
    }
}

