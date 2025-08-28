package c3;

public abstract class e {
    public e() {
        super();
    }

    public abstract Integer getProductId();

    public static e withProductId(Integer integer0) {
        return new b(integer0);
    }
}

