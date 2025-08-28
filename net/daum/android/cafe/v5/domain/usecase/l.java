package net.daum.android.cafe.v5.domain.usecase;

import B.e;

public final class l extends m {
    public static final int $stable;
    public final float a;

    public l(float f) {
        super(null);
        this.a = f;
    }

    public final float component1() {
        return this.a;
    }

    public final l copy(float f) {
        return new l(f);
    }

    public static l copy$default(l l0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = l0.a;
        }
        return l0.copy(f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof l ? Float.compare(this.a, ((l)object0).a) == 0 : false;
    }

    public final float getPercentage() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.a);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("InProgress(percentage=");
        return e.h(this.a, ")", stringBuilder0);
    }
}

