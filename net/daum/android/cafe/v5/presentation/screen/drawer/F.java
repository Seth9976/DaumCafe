package net.daum.android.cafe.v5.presentation.screen.drawer;

import com.google.common.base.z;

public final class f implements n {
    public static final int $stable;
    public final boolean a;

    public f(boolean z) {
        super();
        this.a = z;
    }

    public final boolean component1() {
        return this.a;
    }

    public final f copy(boolean z) {
        return new f(z);
    }

    public static f copy$default(f f0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = f0.a;
        }
        return f0.copy(z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? this.a == ((f)object0).a : false;
    }

    public final boolean getFocused() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.a);
    }

    @Override
    public String toString() {
        return z.l(new StringBuilder("FocusChanged(focused="), this.a, ")");
    }
}

