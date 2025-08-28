package androidx.glance.text;

import f1.a;
import g0.E;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class m {
    public static final int $stable;
    public final a a;
    public final E b;
    public final g c;
    public final e d;
    public final i e;
    public final k f;
    public final c g;

    public m(a a0, E e0, g g0, e e1, i i0, k k0, c c0, int v, s s0) {
        this(((v & 1) == 0 ? a0 : l.INSTANCE.getDefaultTextColor()), ((v & 2) == 0 ? e0 : null), ((v & 4) == 0 ? g0 : null), ((v & 8) == 0 ? e1 : null), ((v & 16) == 0 ? i0 : null), ((v & 0x20) == 0 ? k0 : null), ((v & 0x40) == 0 ? c0 : null), null);
    }

    public m(a a0, E e0, g g0, e e1, i i0, k k0, c c0, s s0) {
        super();
        this.a = a0;
        this.b = e0;
        this.c = g0;
        this.d = e1;
        this.e = i0;
        this.f = k0;
        this.g = c0;
    }

    public final m copy-KmPxOYk(a a0, E e0, g g0, e e1, i i0, k k0, c c0) {
        return new m(a0, e0, g0, e1, i0, k0, c0, null);
    }

    public static m copy-KmPxOYk$default(m m0, a a0, E e0, g g0, e e1, i i0, k k0, c c0, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = m0.a;
        }
        if((v & 2) != 0) {
            e0 = m0.b;
        }
        if((v & 4) != 0) {
            g0 = m0.c;
        }
        if((v & 8) != 0) {
            e1 = m0.d;
        }
        if((v & 16) != 0) {
            i0 = m0.e;
        }
        if((v & 0x20) != 0) {
            k0 = m0.f;
        }
        if((v & 0x40) != 0) {
            c0 = m0.g;
        }
        return m0.copy-KmPxOYk(a0, e0, g0, e1, i0, k0, c0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof m)) {
            return false;
        }
        if(!A.areEqual(this.a, ((m)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((m)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((m)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((m)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.f, ((m)object0).f)) {
            return false;
        }
        return A.areEqual(this.e, ((m)object0).e) ? A.areEqual(this.g, ((m)object0).g) : false;
    }

    public final a getColor() {
        return this.a;
    }

    public final c getFontFamily() {
        return this.g;
    }

    public final E getFontSize-U3a4LBI() {
        return this.b;
    }

    public final e getFontStyle-xuO1esU() {
        return this.d;
    }

    public final g getFontWeight-pJbD0qI() {
        return this.c;
    }

    public final i getTextAlign-B6tg0O8() {
        return this.e;
    }

    public final k getTextDecoration-W4vNVHs() {
        return this.f;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = 0;
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        int v4 = this.d == null ? 0 : this.d.hashCode();
        int v5 = this.f == null ? 0 : this.f.hashCode();
        int v6 = this.e == null ? 0 : this.e.hashCode();
        c c0 = this.g;
        if(c0 != null) {
            v1 = c0.hashCode();
        }
        return (((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "TextStyle(color=" + this.a + ", fontSize=" + this.b + ", fontWeight=" + this.c + ", fontStyle=" + this.d + ", textDecoration=" + this.f + ", textAlign=" + this.e + ", fontFamily=" + this.g + ')';
    }
}

