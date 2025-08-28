package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class i {
    public static final int $stable;
    public final D0 a;

    public i() {
        this(null, 1, null);
    }

    public i(h h0) {
        super();
        this.a = S1.mutableStateOf$default(h0, null, 2, null);
    }

    public i(h h0, int v, s s0) {
        if((v & 1) != 0) {
            h0 = f.INSTANCE;
        }
        this(h0);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof i ? A.areEqual(((i)object0).getStatus(), this.getStatus()) : false;
    }

    public final h getStatus() {
        return (h)this.a.getValue();
    }

    @Override
    public int hashCode() {
        return this.getStatus().hashCode();
    }

    public final void setStatus(h h0) {
        this.a.setValue(h0);
    }

    @Override
    public String toString() {
        return "ContextMenuState(status=" + this.getStatus() + ')';
    }
}

