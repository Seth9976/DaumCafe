package B;

import O.c;
import O.l;
import O.p;
import O.s;
import androidx.compose.ui.graphics.M0;
import androidx.compose.ui.graphics.N0;
import androidx.compose.ui.graphics.O0;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.A;

public final class j extends a {
    public static final int $stable;

    public j(b b0, b b1, b b2, b b3) {
        super(b0, b1, b2, b3);
    }

    @Override  // B.a
    public a copy(b b0, b b1, b b2, b b3) {
        return this.copy(b0, b1, b2, b3);
    }

    public j copy(b b0, b b1, b b2, b b3) {
        return new j(b0, b1, b2, b3);
    }

    @Override  // B.a
    public O0 createOutline-LjSzlW0(long v, float f, float f1, float f2, float f3, LayoutDirection layoutDirection0) {
        if(f + f1 + f2 + f3 == 0.0f) {
            return new M0(s.toRect-uvyYCjk(v));
        }
        l l0 = s.toRect-uvyYCjk(v);
        long v1 = c.CornerRadius$default((layoutDirection0 == LayoutDirection.Ltr ? f : f1), 0.0f, 2, null);
        long v2 = c.CornerRadius$default((layoutDirection0 == LayoutDirection.Ltr ? f1 : f), 0.0f, 2, null);
        long v3 = c.CornerRadius$default((layoutDirection0 == LayoutDirection.Ltr ? f2 : f3), 0.0f, 2, null);
        return layoutDirection0 == LayoutDirection.Ltr ? new N0(p.RoundRect-ZAM2FJo(l0, v1, v2, v3, c.CornerRadius$default(f3, 0.0f, 2, null))) : new N0(p.RoundRect-ZAM2FJo(l0, v1, v2, v3, c.CornerRadius$default(f2, 0.0f, 2, null)));
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        if(!A.areEqual(this.getTopStart(), ((j)object0).getTopStart())) {
            return false;
        }
        if(!A.areEqual(this.getTopEnd(), ((j)object0).getTopEnd())) {
            return false;
        }
        return A.areEqual(this.getBottomEnd(), ((j)object0).getBottomEnd()) ? A.areEqual(this.getBottomStart(), ((j)object0).getBottomStart()) : false;
    }

    @Override
    public int hashCode() {
        return this.getBottomStart().hashCode() + (this.getBottomEnd().hashCode() + (this.getTopEnd().hashCode() + this.getTopStart().hashCode() * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "RoundedCornerShape(topStart = " + this.getTopStart() + ", topEnd = " + this.getTopEnd() + ", bottomEnd = " + this.getBottomEnd() + ", bottomStart = " + this.getBottomStart() + ')';
    }
}

