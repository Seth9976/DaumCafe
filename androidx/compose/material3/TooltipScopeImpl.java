package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.draw.j;
import androidx.compose.ui.w;

public final class TooltipScopeImpl implements R2 {
    public static final int $stable;
    public final a a;

    public TooltipScopeImpl(a a0) {
        super();
        this.a = a0;
    }

    @Override  // androidx.compose.material3.R2
    public w drawCaret(w w0, p p0) {
        return i.drawWithCache(w0, new l(this) {
            final p $draw;

            {
                this.$draw = p0;
                TooltipScopeImpl.this = tooltipScopeImpl0;
                super(1);
            }

            public final j invoke(CacheDrawScope cacheDrawScope0) {
                Object object0 = TooltipScopeImpl.this.getGetAnchorBounds().invoke();
                return (j)this.$draw.invoke(cacheDrawScope0, object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((CacheDrawScope)object0));
            }
        });
    }

    public final a getGetAnchorBounds() {
        return this.a;
    }
}

