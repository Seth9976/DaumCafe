package androidx.work;

public abstract class w {
    public static w failure() {
        return new t();
    }

    public static w failure(m m0) {
        return new t(m0);
    }

    public abstract m getOutputData();

    public static w retry() {
        return new u();
    }

    public static w success() {
        return new v();
    }

    public static w success(m m0) {
        return new v(m0);
    }
}

