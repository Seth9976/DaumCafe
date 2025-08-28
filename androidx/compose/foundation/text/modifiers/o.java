package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.j0;
import androidx.compose.ui.text.i;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class o {
    public static final int $stable = 8;
    public final i a;
    public i b;
    public boolean c;
    public g d;

    public o(i i0, i i1, boolean z, g g0) {
        super();
        this.a = i0;
        this.b = i1;
        this.c = z;
        this.d = g0;
    }

    public o(i i0, i i1, boolean z, g g0, int v, s s0) {
        if((v & 4) != 0) {
            z = false;
        }
        if((v & 8) != 0) {
            g0 = null;
        }
        this(i0, i1, z, g0);
    }

    public final i component1() {
        return this.a;
    }

    public final i component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final g component4() {
        return this.d;
    }

    public final o copy(i i0, i i1, boolean z, g g0) {
        return new o(i0, i1, z, g0);
    }

    public static o copy$default(o o0, i i0, i i1, boolean z, g g0, int v, Object object0) {
        if((v & 1) != 0) {
            i0 = o0.a;
        }
        if((v & 2) != 0) {
            i1 = o0.b;
        }
        if((v & 4) != 0) {
            z = o0.c;
        }
        if((v & 8) != 0) {
            g0 = o0.d;
        }
        return o0.copy(i0, i1, z, g0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(!A.areEqual(this.a, ((o)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((o)object0).b)) {
            return false;
        }
        return this.c == ((o)object0).c ? A.areEqual(this.d, ((o)object0).d) : false;
    }

    public final g getLayoutCache() {
        return this.d;
    }

    public final i getOriginal() {
        return this.a;
    }

    public final i getSubstitution() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = j0.f((this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F, 0x1F, this.c);
        return this.d == null ? v : v + this.d.hashCode();
    }

    public final boolean isShowingSubstitution() {
        return this.c;
    }

    public final void setLayoutCache(g g0) {
        this.d = g0;
    }

    public final void setShowingSubstitution(boolean z) {
        this.c = z;
    }

    public final void setSubstitution(i i0) {
        this.b = i0;
    }

    @Override
    public String toString() {
        return "TextSubstitutionValue(original=" + this.a + ", substitution=" + this.b + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ')';
    }
}

