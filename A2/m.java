package a2;

public final class m extends q {
    public final int a;

    public m(int v) {
        super(0);
        this.a = v;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof m ? this.a == ((m)object0).a : false;
    }

    @Override
    public final int hashCode() {
        return this.a;
    }

    @Override
    public final String toString() {
        return "SelectPhoto(index=" + this.a + ")";
    }
}

