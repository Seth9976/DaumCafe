package G2;

public interface i {
    public static final i DEFAULT;
    public static final i IGNORE;
    public static final i LOG;
    public static final i THROW;

    static {
        i.IGNORE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        g g0 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        i.LOG = g0;
        i.THROW = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        i.DEFAULT = g0;
    }

    void handle(Throwable arg1);
}

