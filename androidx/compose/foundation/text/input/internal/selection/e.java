package androidx.compose.foundation.text.input.internal.selection;

import O.i;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.s;

public final class e {
    public static final int $stable;
    public static final d Companion;
    public final boolean a;
    public final long b;
    public final ResolvedTextDirection c;
    public final boolean d;
    public static final e e;

    static {
        e.Companion = new d(null);
        e.e = new e(false, i.Companion.getUnspecified-F1C5BW0(), ResolvedTextDirection.Ltr, false, null);
    }

    public e(boolean z, long v, ResolvedTextDirection resolvedTextDirection0, boolean z1, s s0) {
        super();
        this.a = z;
        this.b = v;
        this.c = resolvedTextDirection0;
        this.d = z1;
    }

    public static final e access$getHidden$cp() {
        return e.e;
    }

    public final boolean component1() {
        return this.a;
    }

    public final long component2-F1C5BW0() {
        return this.b;
    }

    public final ResolvedTextDirection component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final e copy-ubNVwUQ(boolean z, long v, ResolvedTextDirection resolvedTextDirection0, boolean z1) {
        return new e(z, v, resolvedTextDirection0, z1, null);
    }

    public static e copy-ubNVwUQ$default(e e0, boolean z, long v, ResolvedTextDirection resolvedTextDirection0, boolean z1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            z = e0.a;
        }
        if((v1 & 2) != 0) {
            v = e0.b;
        }
        if((v1 & 4) != 0) {
            resolvedTextDirection0 = e0.c;
        }
        if((v1 & 8) != 0) {
            z1 = e0.d;
        }
        return e0.copy-ubNVwUQ(z, v, resolvedTextDirection0, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(this.a != ((e)object0).a) {
            return false;
        }
        if(!i.equals-impl0(this.b, ((e)object0).b)) {
            return false;
        }
        return this.c == ((e)object0).c ? this.d == ((e)object0).d : false;
    }

    public final ResolvedTextDirection getDirection() {
        return this.c;
    }

    public final boolean getHandlesCrossed() {
        return this.d;
    }

    public final long getPosition-F1C5BW0() {
        return this.b;
    }

    public final boolean getVisible() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.d) + (this.c.hashCode() + (i.hashCode-impl(this.b) + Boolean.hashCode(this.a) * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TextFieldHandleState(visible=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", position=");
        stringBuilder0.append(i.toString-impl(this.b));
        stringBuilder0.append(", direction=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", handlesCrossed=");
        return B.e.s(stringBuilder0, this.d, ')');
    }
}

