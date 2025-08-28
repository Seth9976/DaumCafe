package androidx.compose.ui.text.input;

import androidx.compose.animation.j0;
import f0.g;
import kotlin.f;
import kotlin.jvm.internal.s;

public final class v {
    public static final int $stable;
    public static final u Companion;
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final Q f;
    public final g g;
    public static final v h;

    static {
        v.Companion = new u(null);
        v.h = new v(false, 0, false, 0, 0, null, null, 0x7F, null);
    }

    public v(boolean z, int v, boolean z1, int v1, int v2, int v3, s s0) {
        if((v3 & 1) != 0) {
            z = false;
        }
        if((v3 & 2) != 0) {
            v = A.Companion.getNone-IUNYP9k();
        }
        if((v3 & 4) != 0) {
            z1 = true;
        }
        if((v3 & 8) != 0) {
            v1 = C.Companion.getText-PjHm6EE();
        }
        if((v3 & 16) != 0) {
            v2 = t.Companion.getDefault-eUduSuo();
        }
        this(z, v, z1, v1, v2, null);
    }

    public v(boolean z, int v, boolean z1, int v1, int v2, Q q0, int v3, s s0) {
        int v4 = (v3 & 8) == 0 ? v1 : C.Companion.getText-PjHm6EE();
        int v5 = (v3 & 16) == 0 ? v2 : t.Companion.getDefault-eUduSuo();
        this(((v3 & 1) == 0 ? z : false), ((v3 & 2) == 0 ? v : A.Companion.getNone-IUNYP9k()), ((v3 & 4) == 0 ? z1 : true), v4, v5, ((v3 & 0x20) == 0 ? q0 : null), null);
    }

    public v(boolean z, int v, boolean z1, int v1, int v2, Q q0, g g0, int v3, s s0) {
        int v4 = (v3 & 8) == 0 ? v1 : C.Companion.getText-PjHm6EE();
        int v5 = (v3 & 16) == 0 ? v2 : t.Companion.getDefault-eUduSuo();
        this(((v3 & 1) == 0 ? z : false), ((v3 & 2) == 0 ? v : A.Companion.getNone-IUNYP9k()), ((v3 & 4) == 0 ? z1 : true), v4, v5, ((v3 & 0x20) == 0 ? q0 : null), ((v3 & 0x40) == 0 ? g0 : g.Companion.getEmpty()), null);
    }

    public v(boolean z, int v, boolean z1, int v1, int v2, Q q0, g g0, s s0) {
        super();
        this.a = z;
        this.b = v;
        this.c = z1;
        this.d = v1;
        this.e = v2;
        this.f = q0;
        this.g = g0;
    }

    @f
    public v(boolean z, int v, boolean z1, int v1, int v2, Q q0, s s0) {
        this(z, v, z1, v1, v2, q0, g.Companion.getEmpty(), null);
    }

    @f
    public v(boolean z, int v, boolean z1, int v1, int v2, s s0) {
        this(z, v, z1, v1, v2, null, null, 0x40, null);
    }

    public static final v access$getDefault$cp() {
        return v.h;
    }

    @f
    public final v copy-YTHSh70(boolean z, int v, boolean z1, int v1, int v2, Q q0) {
        return new v(z, v, z1, v1, v2, q0, this.g, null);
    }

    public static v copy-YTHSh70$default(v v0, boolean z, int v1, boolean z1, int v2, int v3, Q q0, int v4, Object object0) {
        if((v4 & 1) != 0) {
            z = v0.a;
        }
        if((v4 & 2) != 0) {
            v1 = v0.b;
        }
        if((v4 & 4) != 0) {
            z1 = v0.c;
        }
        if((v4 & 8) != 0) {
            v2 = v0.d;
        }
        if((v4 & 16) != 0) {
            v3 = v0.e;
        }
        if((v4 & 0x20) != 0) {
            q0 = v0.f;
        }
        return v0.copy-YTHSh70(z, v1, z1, v2, v3, q0);
    }

    @f
    public final v copy-uxg59PA(boolean z, int v, boolean z1, int v1, int v2) {
        return new v(z, v, z1, v1, v2, this.f, this.g, null);
    }

    public static v copy-uxg59PA$default(v v0, boolean z, int v1, boolean z1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            z = v0.a;
        }
        if((v4 & 2) != 0) {
            v1 = v0.b;
        }
        if((v4 & 4) != 0) {
            z1 = v0.c;
        }
        if((v4 & 8) != 0) {
            v2 = v0.d;
        }
        if((v4 & 16) != 0) {
            v3 = v0.e;
        }
        return v0.copy-uxg59PA(z, v1, z1, v2, v3);
    }

    public final v copy-wBHncE4(boolean z, int v, boolean z1, int v1, int v2, Q q0, g g0) {
        return new v(z, v, z1, v1, v2, q0, g0, null);
    }

    public static v copy-wBHncE4$default(v v0, boolean z, int v1, boolean z1, int v2, int v3, Q q0, g g0, int v4, Object object0) {
        if((v4 & 1) != 0) {
            z = v0.a;
        }
        if((v4 & 2) != 0) {
            v1 = v0.b;
        }
        if((v4 & 4) != 0) {
            z1 = v0.c;
        }
        if((v4 & 8) != 0) {
            v2 = v0.d;
        }
        if((v4 & 16) != 0) {
            v3 = v0.e;
        }
        if((v4 & 0x20) != 0) {
            q0 = v0.f;
        }
        if((v4 & 0x40) != 0) {
            g0 = v0.g;
        }
        return v0.copy-wBHncE4(z, v1, z1, v2, v3, q0, g0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v)) {
            return false;
        }
        if(this.a != ((v)object0).a) {
            return false;
        }
        if(!A.equals-impl0(this.b, ((v)object0).b)) {
            return false;
        }
        if(this.c != ((v)object0).c) {
            return false;
        }
        if(!C.equals-impl0(this.d, ((v)object0).d)) {
            return false;
        }
        if(!t.equals-impl0(this.e, ((v)object0).e)) {
            return false;
        }
        return kotlin.jvm.internal.A.areEqual(this.f, ((v)object0).f) ? kotlin.jvm.internal.A.areEqual(this.g, ((v)object0).g) : false;
    }

    public final boolean getAutoCorrect() {
        return this.c;
    }

    public final int getCapitalization-IUNYP9k() {
        return this.b;
    }

    public final g getHintLocales() {
        return this.g;
    }

    public final int getImeAction-eUduSuo() {
        return this.e;
    }

    public final int getKeyboardType-PjHm6EE() {
        return this.d;
    }

    public final Q getPlatformImeOptions() {
        return this.f;
    }

    public final boolean getSingleLine() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = j0.f((A.hashCode-impl(this.b) + Boolean.hashCode(this.a) * 0x1F) * 0x1F, 0x1F, this.c);
        int v1 = C.hashCode-impl(this.d);
        int v2 = t.hashCode-impl(this.e);
        return this.f == null ? this.g.hashCode() + (v2 + (v1 + v) * 0x1F) * 961 : this.g.hashCode() + ((v2 + (v1 + v) * 0x1F) * 0x1F + this.f.hashCode()) * 0x1F;
    }

    @Override
    public String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + A.toString-impl(this.b) + ", autoCorrect=" + this.c + ", keyboardType=" + C.toString-impl(this.d) + ", imeAction=" + t.toString-impl(this.e) + ", platformImeOptions=" + this.f + ", hintLocales=" + this.g + ')';
    }
}

