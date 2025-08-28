package androidx.compose.foundation.text.selection;

import B.e;
import O.i;
import androidx.compose.foundation.text.Handle;
import kotlin.jvm.internal.s;

public final class x {
    public static final int $stable;
    public final Handle a;
    public final long b;
    public final SelectionHandleAnchor c;
    public final boolean d;

    public x(Handle handle0, long v, SelectionHandleAnchor selectionHandleAnchor0, boolean z, s s0) {
        super();
        this.a = handle0;
        this.b = v;
        this.c = selectionHandleAnchor0;
        this.d = z;
    }

    public final Handle component1() {
        return this.a;
    }

    public final long component2-F1C5BW0() {
        return this.b;
    }

    public final SelectionHandleAnchor component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final x copy-ubNVwUQ(Handle handle0, long v, SelectionHandleAnchor selectionHandleAnchor0, boolean z) {
        return new x(handle0, v, selectionHandleAnchor0, z, null);
    }

    public static x copy-ubNVwUQ$default(x x0, Handle handle0, long v, SelectionHandleAnchor selectionHandleAnchor0, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            handle0 = x0.a;
        }
        if((v1 & 2) != 0) {
            v = x0.b;
        }
        if((v1 & 4) != 0) {
            selectionHandleAnchor0 = x0.c;
        }
        if((v1 & 8) != 0) {
            z = x0.d;
        }
        return x0.copy-ubNVwUQ(handle0, v, selectionHandleAnchor0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof x)) {
            return false;
        }
        if(this.a != ((x)object0).a) {
            return false;
        }
        if(!i.equals-impl0(this.b, ((x)object0).b)) {
            return false;
        }
        return this.c == ((x)object0).c ? this.d == ((x)object0).d : false;
    }

    public final SelectionHandleAnchor getAnchor() {
        return this.c;
    }

    public final Handle getHandle() {
        return this.a;
    }

    public final long getPosition-F1C5BW0() {
        return this.b;
    }

    public final boolean getVisible() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.d) + (this.c.hashCode() + (i.hashCode-impl(this.b) + this.a.hashCode() * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("SelectionHandleInfo(handle=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", position=");
        stringBuilder0.append(i.toString-impl(this.b));
        stringBuilder0.append(", anchor=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", visible=");
        return e.s(stringBuilder0, this.d, ')');
    }
}

