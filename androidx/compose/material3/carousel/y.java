package androidx.compose.material3.carousel;

import B.e;
import androidx.compose.animation.j0;

public final class y {
    public final int a;
    public final int b;
    public final float c;

    public y(int v, int v1, float f) {
        super();
        this.a = v;
        this.b = v1;
        this.c = f;
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final float component3() {
        return this.c;
    }

    public final y copy(int v, int v1, float f) {
        return new y(v, v1, f);
    }

    public static y copy$default(y y0, int v, int v1, float f, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = y0.a;
        }
        if((v2 & 2) != 0) {
            v1 = y0.b;
        }
        if((v2 & 4) != 0) {
            f = y0.c;
        }
        return y0.copy(v, v1, f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof y)) {
            return false;
        }
        if(this.a != ((y)object0).a) {
            return false;
        }
        return this.b == ((y)object0).b ? Float.compare(this.c, ((y)object0).c) == 0 : false;
    }

    public final int getFromStepIndex() {
        return this.a;
    }

    public final float getSteppedInterpolation() {
        return this.c;
    }

    public final int getToStepIndex() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.c) + j0.c(this.b, this.a * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ShiftPointRange(fromStepIndex=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", toStepIndex=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", steppedInterpolation=");
        return e.q(stringBuilder0, this.c, ')');
    }
}

