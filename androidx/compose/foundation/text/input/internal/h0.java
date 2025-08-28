package androidx.compose.foundation.text.input.internal;

public final class h0 {
    public static final int $stable;
    public final WedgeAffinity a;
    public final WedgeAffinity b;

    public h0(WedgeAffinity wedgeAffinity0) {
        this(wedgeAffinity0, wedgeAffinity0);
    }

    public h0(WedgeAffinity wedgeAffinity0, WedgeAffinity wedgeAffinity1) {
        super();
        this.a = wedgeAffinity0;
        this.b = wedgeAffinity1;
    }

    public final WedgeAffinity component1() {
        return this.a;
    }

    public final WedgeAffinity component2() {
        return this.b;
    }

    public final h0 copy(WedgeAffinity wedgeAffinity0, WedgeAffinity wedgeAffinity1) {
        return new h0(wedgeAffinity0, wedgeAffinity1);
    }

    public static h0 copy$default(h0 h00, WedgeAffinity wedgeAffinity0, WedgeAffinity wedgeAffinity1, int v, Object object0) {
        if((v & 1) != 0) {
            wedgeAffinity0 = h00.a;
        }
        if((v & 2) != 0) {
            wedgeAffinity1 = h00.b;
        }
        return h00.copy(wedgeAffinity0, wedgeAffinity1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h0)) {
            return false;
        }
        return this.a == ((h0)object0).a ? this.b == ((h0)object0).b : false;
    }

    public final WedgeAffinity getEndAffinity() {
        return this.b;
    }

    public final WedgeAffinity getStartAffinity() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "SelectionWedgeAffinity(startAffinity=" + this.a + ", endAffinity=" + this.b + ')';
    }
}

