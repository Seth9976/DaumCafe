package M5;

public abstract class z1 {
    public z1() {
        super();
    }

    public static o1 builder() {
        return new W();  // 初始化器: LM5/o1;-><init>()V
    }

    public abstract n1 getApp();

    public abstract q1 getDevice();

    public abstract s1 getLog();

    public abstract y1 getRollouts();

    public abstract long getTimestamp();

    public abstract String getType();

    public abstract o1 toBuilder();
}

