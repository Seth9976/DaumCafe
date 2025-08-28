package ud;

import kotlin.jvm.internal.A;

public final class j {
    public static final int $stable;
    public final b a;
    public final d b;

    public j(b b0, d d0) {
        A.checkNotNullParameter(b0, "colors");
        A.checkNotNullParameter(d0, "typography");
        super();
        this.a = b0;
        this.b = d0;
    }

    public final b component1() {
        return this.a;
    }

    public final d component2() {
        return this.b;
    }

    public final j copy(b b0, d d0) {
        A.checkNotNullParameter(b0, "colors");
        A.checkNotNullParameter(d0, "typography");
        return new j(b0, d0);
    }

    public static j copy$default(j j0, b b0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            b0 = j0.a;
        }
        if((v & 2) != 0) {
            d0 = j0.b;
        }
        return j0.copy(b0, d0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        return A.areEqual(this.a, ((j)object0).a) ? A.areEqual(this.b, ((j)object0).b) : false;
    }

    public final b getColors() {
        return this.a;
    }

    public final d getTypography() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ThemeParameters(colors=" + this.a + ", typography=" + this.b + ")";
    }
}

