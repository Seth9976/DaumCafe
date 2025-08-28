package H8;

public final class h extends j {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: LH8/j;-><init>()V
    }

    @Override  // H8.j
    public long nanoTime() {
        return System.nanoTime();
    }
}

