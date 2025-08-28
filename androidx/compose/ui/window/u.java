package androidx.compose.ui.window;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.s;

public final class u {
    public static final int $stable;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public u(int v, boolean z, boolean z1, boolean z2, boolean z3, boolean z4) {
        super();
        this.a = v;
        this.b = z;
        this.c = z1;
        this.d = z2;
        this.e = z3;
        this.f = z4;
    }

    public u(int v, boolean z, boolean z1, boolean z2, boolean z3, boolean z4, int v1, s s0) {
        this(v, ((v1 & 2) == 0 ? z : true), ((v1 & 4) == 0 ? z1 : true), ((v1 & 8) == 0 ? z2 : true), ((v1 & 16) == 0 ? z3 : true), ((v1 & 0x20) == 0 ? z4 : false));
    }

    public u(boolean z, boolean z1, boolean z2, SecureFlagPolicy secureFlagPolicy0, boolean z3, boolean z4) {
        this(z, z1, z2, secureFlagPolicy0, z3, z4, false);
    }

    public u(boolean z, boolean z1, boolean z2, SecureFlagPolicy secureFlagPolicy0, boolean z3, boolean z4, int v, s s0) {
        if((v & 1) != 0) {
            z = false;
        }
        boolean z5 = true;
        if((v & 8) != 0) {
            secureFlagPolicy0 = SecureFlagPolicy.Inherit;
        }
        if((v & 0x20) == 0) {
            z5 = z4;
        }
        this(z, ((v & 2) == 0 ? z1 : true), ((v & 4) == 0 ? z2 : true), secureFlagPolicy0, ((v & 16) == 0 ? z3 : true), z5);
    }

    public u(boolean z, boolean z1, boolean z2, SecureFlagPolicy secureFlagPolicy0, boolean z3, boolean z4, boolean z5) {
        this(AndroidPopup_androidKt.access$createFlags(z, secureFlagPolicy0, z4), secureFlagPolicy0 == SecureFlagPolicy.Inherit, z1, z2, z3, z5);
    }

    public u(boolean z, boolean z1, boolean z2, SecureFlagPolicy secureFlagPolicy0, boolean z3, boolean z4, boolean z5, int v, s s0) {
        boolean z6 = true;
        if((v & 8) != 0) {
            secureFlagPolicy0 = SecureFlagPolicy.Inherit;
        }
        if((v & 0x20) == 0) {
            z6 = z4;
        }
        this(((v & 1) == 0 ? z : false), ((v & 2) == 0 ? z1 : true), ((v & 4) == 0 ? z2 : true), secureFlagPolicy0, ((v & 16) == 0 ? z3 : true), z6, ((v & 0x40) == 0 ? z5 : false));
    }

    public u(boolean z, boolean z1, boolean z2, boolean z3) {
        this(z, z1, z2, SecureFlagPolicy.Inherit, true, z3);
    }

    public u(boolean z, boolean z1, boolean z2, boolean z3, int v, s s0) {
        if((v & 1) != 0) {
            z = false;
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

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof u)) {
            return false;
        }
        if(this.a != ((u)object0).a) {
            return false;
        }
        if(this.b != ((u)object0).b) {
            return false;
        }
        if(this.c != ((u)object0).c) {
            return false;
        }
        if(this.d != ((u)object0).d) {
            return false;
        }
        return this.e == ((u)object0).e ? this.f == ((u)object0).f : false;
    }

    public final boolean getClippingEnabled() {
        return (this.a & 0x200) == 0;
    }

    public final boolean getDismissOnBackPress() {
        return this.c;
    }

    public final boolean getDismissOnClickOutside() {
        return this.d;
    }

    public final boolean getExcludeFromSystemGesture() {
        return this.e;
    }

    public final int getFlags$ui_release() {
        return this.a;
    }

    public final boolean getFocusable() {
        return (this.a & 8) == 0;
    }

    public final boolean getInheritSecurePolicy$ui_release() {
        return this.b;
    }

    public final SecureFlagPolicy getSecurePolicy() {
        if(this.b) {
            return SecureFlagPolicy.Inherit;
        }
        return (this.a & 0x2000) == 0 ? SecureFlagPolicy.SecureOff : SecureFlagPolicy.SecureOn;
    }

    public final boolean getUsePlatformDefaultWidth() {
        return this.f;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.f) + j0.f(j0.f(j0.f(j0.f(this.a * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F, this.e);
    }
}

