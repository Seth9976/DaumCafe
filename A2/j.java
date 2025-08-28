package a2;

public final class j extends q {
    public static final j a;

    static {
        j.a = new j();
    }

    public j() {
        super(0);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof j;
    }

    @Override
    public final int hashCode() {
        return 0xE57387E0;
    }

    @Override
    public final String toString() {
        return "ResetCurrentPhoto";
    }
}

