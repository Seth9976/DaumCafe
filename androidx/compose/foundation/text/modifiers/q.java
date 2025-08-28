package androidx.compose.foundation.text.modifiers;

import B.e;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class q {
    public static final int $stable = 8;
    public final String a;
    public String b;
    public boolean c;
    public h d;

    public q(String s, String s1, boolean z, h h0) {
        super();
        this.a = s;
        this.b = s1;
        this.c = z;
        this.d = h0;
    }

    public q(String s, String s1, boolean z, h h0, int v, s s2) {
        if((v & 4) != 0) {
            z = false;
        }
        if((v & 8) != 0) {
            h0 = null;
        }
        this(s, s1, z, h0);
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final h component4() {
        return this.d;
    }

    public final q copy(String s, String s1, boolean z, h h0) {
        return new q(s, s1, z, h0);
    }

    public static q copy$default(q q0, String s, String s1, boolean z, h h0, int v, Object object0) {
        if((v & 1) != 0) {
            s = q0.a;
        }
        if((v & 2) != 0) {
            s1 = q0.b;
        }
        if((v & 4) != 0) {
            z = q0.c;
        }
        if((v & 8) != 0) {
            h0 = q0.d;
        }
        return q0.copy(s, s1, z, h0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof q)) {
            return false;
        }
        if(!A.areEqual(this.a, ((q)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((q)object0).b)) {
            return false;
        }
        return this.c == ((q)object0).c ? A.areEqual(this.d, ((q)object0).d) : false;
    }

    public final h getLayoutCache() {
        return this.d;
    }

    public final String getOriginal() {
        return this.a;
    }

    public final String getSubstitution() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = j0.f(j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c);
        return this.d == null ? v : v + this.d.hashCode();
    }

    public final boolean isShowingSubstitution() {
        return this.c;
    }

    public final void setLayoutCache(h h0) {
        this.d = h0;
    }

    public final void setShowingSubstitution(boolean z) {
        this.c = z;
    }

    public final void setSubstitution(String s) {
        this.b = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TextSubstitution(layoutCache=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", isShowingSubstitution=");
        return e.s(stringBuilder0, this.c, ')');
    }
}

