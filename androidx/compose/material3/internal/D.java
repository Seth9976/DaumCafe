package androidx.compose.material3.internal;

import androidx.compose.ui.e;
import androidx.compose.ui.unit.LayoutDirection;
import g0.x;
import kotlin.jvm.internal.A;

public final class d implements H {
    public static final int $stable;
    public final e a;
    public final e b;
    public final int c;

    public d(e e0, e e1, int v) {
        super();
        this.a = e0;
        this.b = e1;
        this.c = v;
    }

    public final d copy(e e0, e e1, int v) {
        return new d(e0, e1, v);
    }

    public static d copy$default(d d0, e e0, e e1, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            e0 = d0.a;
        }
        if((v1 & 2) != 0) {
            e1 = d0.b;
        }
        if((v1 & 4) != 0) {
            v = d0.c;
        }
        return d0.copy(e0, e1, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        if(!A.areEqual(this.a, ((d)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((d)object0).b) ? this.c == ((d)object0).c : false;
    }

    @Override
    public int hashCode() {
        return this.c + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    @Override  // androidx.compose.material3.internal.H
    public int position-95KtPRI(x x0, long v, int v1, LayoutDirection layoutDirection0) {
        return x0.getLeft() + this.b.align(0, x0.getWidth(), layoutDirection0) - this.a.align(0, v1, layoutDirection0) + (layoutDirection0 == LayoutDirection.Ltr ? this.c : -this.c);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Horizontal(menuAlignment=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", anchorAlignment=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", offset=");
        return B.e.r(stringBuilder0, this.c, ')');
    }
}

