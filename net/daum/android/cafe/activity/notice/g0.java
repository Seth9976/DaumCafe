package net.daum.android.cafe.activity.notice;

public final class g0 {
    public static final int $stable;
    public final float a;
    public final float b;

    public g0(float f, float f1) {
        super();
        this.a = f;
        this.b = f1;
    }

    public final float component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    public final g0 copy(float f, float f1) {
        return new g0(f, f1);
    }

    public static g0 copy$default(g0 g00, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = g00.a;
        }
        if((v & 2) != 0) {
            f1 = g00.b;
        }
        return g00.copy(f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g0)) {
            return false;
        }
        return Float.compare(this.a, ((g0)object0).a) == 0 ? Float.compare(this.b, ((g0)object0).b) == 0 : false;
    }

    public final float getX() {
        return this.a;
    }

    public final float getY() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.b) + Float.hashCode(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        return "ObtainMotionEvent(x=" + this.a + ", y=" + this.b + ")";
    }
}

