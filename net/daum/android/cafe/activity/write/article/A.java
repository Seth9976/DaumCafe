package net.daum.android.cafe.activity.write.article;

import com.google.common.base.z;

public final class a extends c {
    public static final int $stable;
    public final boolean a;

    public a(boolean z) {
        super(null);
        this.a = z;
    }

    public final boolean component1() {
        return this.a;
    }

    public final a copy(boolean z) {
        return new a(z);
    }

    public static a copy$default(a a0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = a0.a;
        }
        return a0.copy(z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? this.a == ((a)object0).a : false;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final boolean isFinish() {
        return this.a;
    }

    @Override
    public String toString() {
        return z.l(new StringBuilder("Draft(isFinish="), this.a, ")");
    }
}

