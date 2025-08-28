package a1;

public final class h implements a {
    public static final int $stable;
    public final String a;
    public final U7.a b;

    public h(String s, U7.a a0) {
        super();
        this.a = s;
        this.b = a0;
    }

    public final U7.a getBlock() {
        return this.b;
    }

    public final String getKey() {
        return this.a;
    }

    @Override
    public String toString() {
        return "LambdaAction(" + this.a + ", " + this.b.hashCode() + ')';
    }
}

