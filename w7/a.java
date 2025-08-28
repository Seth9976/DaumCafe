package W7;

public final class a {
    public static final a INSTANCE;
    public static final double LN2;
    public static final double epsilon;
    public static final double taylor_2_bound;
    public static final double taylor_n_bound;
    public static final double upper_taylor_2_bound;
    public static final double upper_taylor_n_bound;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.LN2 = 0.693147;
        a.epsilon = 2.220446E-16;
        a.taylor_2_bound = 1.490116E-08;
        a.taylor_n_bound = 0.000122;
        a.upper_taylor_2_bound = 67108864.0;
        a.upper_taylor_n_bound = 8192.0;
    }
}

