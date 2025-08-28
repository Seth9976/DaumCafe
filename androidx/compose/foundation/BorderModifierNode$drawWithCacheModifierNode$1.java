package androidx.compose.foundation;

import O.r;
import O.s;
import U7.l;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.j;
import androidx.compose.ui.graphics.L0;
import androidx.compose.ui.graphics.M0;
import androidx.compose.ui.graphics.N0;
import androidx.compose.ui.graphics.O0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/draw/CacheDrawScope;", "Landroidx/compose/ui/draw/j;", "invoke", "(Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/j;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BorderModifierNode.drawWithCacheModifierNode.1 extends Lambda implements l {
    public BorderModifierNode.drawWithCacheModifierNode.1(q q0) {
        q.this = q0;
        super(1);
    }

    public final j invoke(CacheDrawScope cacheDrawScope0) {
        if(cacheDrawScope0.toPx-0680j_4(q.this.getWidth-D9Ej5fM()) >= 0.0f && r.getMinDimension-impl(cacheDrawScope0.getSize-NH-jbRc()) > 0.0f) {
            float f = Math.min((g0.j.equals-impl0(q.this.getWidth-D9Ej5fM(), g0.j.Companion.getHairline-D9Ej5fM()) ? 1.0f : ((float)Math.ceil(cacheDrawScope0.toPx-0680j_4(q.this.getWidth-D9Ej5fM())))), ((float)Math.ceil(r.getMinDimension-impl(cacheDrawScope0.getSize-NH-jbRc()) / 2.0f)));
            long v = O.j.Offset(f / 2.0f, f / 2.0f);
            long v1 = s.Size(r.getWidth-impl(cacheDrawScope0.getSize-NH-jbRc()) - f, r.getHeight-impl(cacheDrawScope0.getSize-NH-jbRc()) - f);
            boolean z = 2.0f * f > r.getMinDimension-impl(cacheDrawScope0.getSize-NH-jbRc());
            O0 o00 = q.this.getShape().createOutline-Pq9zytI(cacheDrawScope0.getSize-NH-jbRc(), cacheDrawScope0.getLayoutDirection(), cacheDrawScope0);
            if(o00 instanceof L0) {
                return q.access$drawGenericBorder(q.this, cacheDrawScope0, q.this.getBrush(), ((L0)o00), z, f);
            }
            if(o00 instanceof N0) {
                return q.access$drawRoundRectBorder-JqoCqck(q.this, cacheDrawScope0, q.this.getBrush(), ((N0)o00), v, v1, z, f);
            }
            if(!(o00 instanceof M0)) {
                throw new NoWhenBranchMatchedException();
            }
            return p.access$drawRectBorder-NsqcLGU(cacheDrawScope0, q.this.getBrush(), v, v1, z, f);
        }
        return p.access$drawContentWithoutBorder(cacheDrawScope0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((CacheDrawScope)object0));
    }
}

