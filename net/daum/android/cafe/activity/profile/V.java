package net.daum.android.cafe.activity.profile;

import com.google.common.base.z;

public final class v extends x {
    public static final int $stable;
    public final boolean a;

    public v(boolean z) {
        super(null);
        this.a = z;
    }

    public final boolean component1() {
        return this.a;
    }

    public final v copy(boolean z) {
        return new v(z);
    }

    public static v copy$default(v v0, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            z = v0.a;
        }
        return v0.copy(z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof v ? this.a == ((v)object0).a : false;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final boolean isShow() {
        return this.a;
    }

    @Override
    public String toString() {
        return z.l(new StringBuilder("ShowProgressDialog(isShow="), this.a, ")");
    }
}

