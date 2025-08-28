package M5;

public abstract class q1 {
    public q1() {
        super();
    }

    public static p1 builder() {
        return new o0();  // 初始化器: LM5/p1;-><init>()V
    }

    public abstract Double getBatteryLevel();

    public abstract int getBatteryVelocity();

    public abstract long getDiskUsed();

    public abstract int getOrientation();

    public abstract long getRamUsed();

    public abstract boolean isProximityOn();
}

