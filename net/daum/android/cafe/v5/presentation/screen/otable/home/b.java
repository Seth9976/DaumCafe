package net.daum.android.cafe.v5.presentation.screen.otable.home;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.s;

public final class b {
    public static final int $stable;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public b() {
        this(false, false, false, false, 15, null);
    }

    public b(boolean z, boolean z1, boolean z2, boolean z3) {
        super();
        this.a = z;
        this.b = z1;
        this.c = z2;
        this.d = z3;
    }

    public b(boolean z, boolean z1, boolean z2, boolean z3, int v, s s0) {
        if((v & 1) != 0) {
            z = true;
        }
        if((v & 2) != 0) {
            z1 = true;
        }
        if((v & 4) != 0) {
            z2 = true;
        }
        if((v & 8) != 0) {
            z3 = true;
        }
        this(z, z1, z2, z3);
    }

    public final boolean component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final b copy(boolean z, boolean z1, boolean z2, boolean z3) {
        return new b(z, z1, z2, z3);
    }

    public static b copy$default(b b0, boolean z, boolean z1, boolean z2, boolean z3, int v, Object object0) {
        if((v & 1) != 0) {
            z = b0.a;
        }
        if((v & 2) != 0) {
            z1 = b0.b;
        }
        if((v & 4) != 0) {
            z2 = b0.c;
        }
        if((v & 8) != 0) {
            z3 = b0.d;
        }
        return b0.copy(z, z1, z2, z3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        if(this.a != ((b)object0).a) {
            return false;
        }
        if(this.b != ((b)object0).b) {
            return false;
        }
        return this.c == ((b)object0).c ? this.d == ((b)object0).d : false;
    }

    public final boolean getMoreEnabled() {
        return this.d;
    }

    public final boolean getRefreshEnabled() {
        return this.c;
    }

    public final boolean getSearchEnabled() {
        return this.a;
    }

    public final boolean getWriteEnabled() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.d) + j0.f(j0.f(Boolean.hashCode(this.a) * 0x1F, 0x1F, this.b), 0x1F, this.c);
    }

    @Override
    public String toString() {
        return "OtableHomeBottomTabBarState(searchEnabled=" + this.a + ", writeEnabled=" + this.b + ", refreshEnabled=" + this.c + ", moreEnabled=" + this.d + ")";
    }
}

