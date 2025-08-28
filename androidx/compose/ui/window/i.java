package androidx.compose.ui.window;

import androidx.compose.animation.j0;
import kotlin.f;
import kotlin.jvm.internal.s;

public final class i {
    public static final int $stable;
    public final boolean a;
    public final boolean b;
    public final SecureFlagPolicy c;
    public final boolean d;
    public final boolean e;

    public i() {
        this(false, false, null, false, false, 0x1F, null);
    }

    @f
    public i(boolean z, boolean z1, SecureFlagPolicy secureFlagPolicy0) {
        this(z, z1, secureFlagPolicy0, true, true);
    }

    public i(boolean z, boolean z1, SecureFlagPolicy secureFlagPolicy0, int v, s s0) {
        if((v & 1) != 0) {
            z = true;
        }
        if((v & 2) != 0) {
            z1 = true;
        }
        if((v & 4) != 0) {
            secureFlagPolicy0 = SecureFlagPolicy.Inherit;
        }
        this(z, z1, secureFlagPolicy0);
    }

    public i(boolean z, boolean z1, SecureFlagPolicy secureFlagPolicy0, boolean z2, boolean z3) {
        super();
        this.a = z;
        this.b = z1;
        this.c = secureFlagPolicy0;
        this.d = z2;
        this.e = z3;
    }

    public i(boolean z, boolean z1, SecureFlagPolicy secureFlagPolicy0, boolean z2, boolean z3, int v, s s0) {
        if((v & 4) != 0) {
            secureFlagPolicy0 = SecureFlagPolicy.Inherit;
        }
        this(((v & 1) == 0 ? z : true), ((v & 2) == 0 ? z1 : true), secureFlagPolicy0, ((v & 8) == 0 ? z2 : true), ((v & 16) == 0 ? z3 : true));
    }

    public i(boolean z, boolean z1, boolean z2) {
        this(z, z1, SecureFlagPolicy.Inherit, z2, true);
    }

    public i(boolean z, boolean z1, boolean z2, int v, s s0) {
        if((v & 1) != 0) {
            z = true;
        }
        if((v & 2) != 0) {
            z1 = true;
        }
        if((v & 4) != 0) {
            z2 = true;
        }
        this(z, z1, z2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        if(this.a != ((i)object0).a) {
            return false;
        }
        if(this.b != ((i)object0).b) {
            return false;
        }
        if(this.c != ((i)object0).c) {
            return false;
        }
        return this.d == ((i)object0).d ? this.e == ((i)object0).e : false;
    }

    public final boolean getDecorFitsSystemWindows() {
        return this.e;
    }

    public final boolean getDismissOnBackPress() {
        return this.a;
    }

    public final boolean getDismissOnClickOutside() {
        return this.b;
    }

    public final SecureFlagPolicy getSecurePolicy() {
        return this.c;
    }

    public final boolean getUsePlatformDefaultWidth() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.e) + j0.f((this.c.hashCode() + j0.f(Boolean.hashCode(this.a) * 0x1F, 0x1F, this.b)) * 0x1F, 0x1F, this.d);
    }
}

