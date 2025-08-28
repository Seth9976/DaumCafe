package androidx.compose.material3;

import androidx.compose.ui.window.SecureFlagPolicy;
import kotlin.f;
import kotlin.jvm.internal.s;

public final class i1 {
    public static final int $stable;
    public final SecureFlagPolicy a;
    public final boolean b;

    public i1() {
        this(null, false, 3, null);
    }

    public i1(SecureFlagPolicy secureFlagPolicy0, boolean z) {
        super();
        this.a = secureFlagPolicy0;
        this.b = z;
    }

    public i1(SecureFlagPolicy secureFlagPolicy0, boolean z, int v, s s0) {
        if((v & 1) != 0) {
            secureFlagPolicy0 = SecureFlagPolicy.Inherit;
        }
        if((v & 2) != 0) {
            z = true;
        }
        this(secureFlagPolicy0, z);
    }

    @f
    public i1(SecureFlagPolicy secureFlagPolicy0, boolean z, boolean z1) {
        this(secureFlagPolicy0, z1);
    }

    public i1(boolean z) {
        this(SecureFlagPolicy.Inherit, z);
    }

    public i1(boolean z, int v, s s0) {
        if((v & 1) != 0) {
            z = true;
        }
        this(z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof i1 ? this.a == ((i1)object0).a : false;
    }

    public final SecureFlagPolicy getSecurePolicy() {
        return this.a;
    }

    public final boolean getShouldDismissOnBackPress() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }
}

