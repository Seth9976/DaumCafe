package a2;

public final class f extends q {
    public static final f a;

    static {
        f.a = new f();
    }

    public f() {
        super(0);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof f;
    }

    @Override
    public final int hashCode() {
        return 0x9BA14EDB;
    }

    @Override
    public final String toString() {
        return "Finish";
    }
}

