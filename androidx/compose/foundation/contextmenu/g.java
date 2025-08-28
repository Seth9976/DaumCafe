package androidx.compose.foundation.contextmenu;

import O.i;
import O.j;
import kotlin.jvm.internal.s;

public final class g extends h {
    public static final int $stable;
    public final long a;

    public g(long v, s s0) {
        super(null);
        this.a = v;
        if(!j.isSpecified-k-4lQ0M(v)) {
            throw new IllegalStateException("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.");
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof g ? i.equals-impl0(this.a, ((g)object0).a) : false;
    }

    public final long getOffset-F1C5BW0() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return i.hashCode-impl(this.a);
    }

    @Override
    public String toString() {
        return "Open(offset=" + i.toString-impl(this.a) + ')';
    }
}

