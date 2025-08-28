package net.daum.android.cafe.v5.presentation.screen.otable.write;

import B.e;

public final class d extends f {
    public static final int $stable;
    public final float a;

    public d(float f) {
        super(null);
        this.a = f;
    }

    public final float component1() {
        return this.a;
    }

    public final d copy(float f) {
        return new d(f);
    }

    public static d copy$default(d d0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = d0.a;
        }
        return d0.copy(f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? Float.compare(this.a, ((d)object0).a) == 0 : false;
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
        StringBuilder stringBuilder0 = new StringBuilder("ShotExtracting(percentage=");
        return e.h(this.a, ")", stringBuilder0);
    }
}

