package net.daum.android.cafe.activity.articleview.article;

import com.google.common.base.z;

public final class e0 implements g0 {
    public static final int $stable;
    public final boolean a;

    public e0(boolean z) {
        super();
        this.a = z;
    }

    public final boolean component1() {
        return this.a;
    }

    public final e0 copy(boolean z) {
        return new e0(z);
    }

    public static e0 copy$default(e0 e00, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = e00.a;
        }
        return e00.copy(z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e0 ? this.a == ((e0)object0).a : false;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final boolean isNightMode() {
        return this.a;
    }

    @Override
    public String toString() {
        return z.l(new StringBuilder("UpdateViewMode(isNightMode="), this.a, ")");
    }
}

