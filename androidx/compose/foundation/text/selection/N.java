package androidx.compose.foundation.text.selection;

import androidx.compose.animation.j0;
import androidx.compose.ui.text.style.ResolvedTextDirection;

public final class n {
    public static final int $stable;
    public final ResolvedTextDirection a;
    public final int b;
    public final long c;

    public n(ResolvedTextDirection resolvedTextDirection0, int v, long v1) {
        super();
        this.a = resolvedTextDirection0;
        this.b = v;
        this.c = v1;
    }

    public final ResolvedTextDirection component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final long component3() {
        return this.c;
    }

    public final n copy(ResolvedTextDirection resolvedTextDirection0, int v, long v1) {
        return new n(resolvedTextDirection0, v, v1);
    }

    public static n copy$default(n n0, ResolvedTextDirection resolvedTextDirection0, int v, long v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            resolvedTextDirection0 = n0.a;
        }
        if((v2 & 2) != 0) {
            v = n0.b;
        }
        if((v2 & 4) != 0) {
            v1 = n0.c;
        }
        return n0.copy(resolvedTextDirection0, v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n)) {
            return false;
        }
        if(this.a != ((n)object0).a) {
            return false;
        }
        return this.b == ((n)object0).b ? this.c == ((n)object0).c : false;
    }

    public final ResolvedTextDirection getDirection() {
        return this.a;
    }

    public final int getOffset() {
        return this.b;
    }

    public final long getSelectableId() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.c) + j0.c(this.b, this.a.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        return "AnchorInfo(direction=" + this.a + ", offset=" + this.b + ", selectableId=" + this.c + ')';
    }
}

