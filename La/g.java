package La;

import B.e;

public final class g extends j {
    public static final int $stable;
    public final int a;

    public g(int v) {
        super(null);
        this.a = v;
    }

    public final int component1() {
        return this.a;
    }

    public final g copy(int v) {
        return new g(v);
    }

    public static g copy$default(g g0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = g0.a;
        }
        return g0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof g ? this.a == ((g)object0).a : false;
    }

    public final int getTabCount() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("UpdateArticleTabCount(tabCount=");
        return e.l(this.a, ")", stringBuilder0);
    }
}

