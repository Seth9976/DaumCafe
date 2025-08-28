package coil.size;

public abstract class a {
    public static final c Dimension(int v) {
        return new c(v);
    }

    // 去混淆评级： 低(20)
    public static final int pxOrElse(e e0, U7.a a0) {
        return e0 instanceof c ? ((c)e0).px : ((Number)a0.invoke()).intValue();
    }
}

