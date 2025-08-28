package io.reactivex;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class BackpressureStrategy extends Enum {
    private static final BackpressureStrategy[] $VALUES;
    public static final enum BackpressureStrategy BUFFER;
    public static final enum BackpressureStrategy DROP;
    public static final enum BackpressureStrategy ERROR;
    public static final enum BackpressureStrategy LATEST;
    public static final enum BackpressureStrategy MISSING;

    static {
        BackpressureStrategy.MISSING = new BackpressureStrategy("MISSING", 0);
        BackpressureStrategy.ERROR = new BackpressureStrategy("ERROR", 1);
        BackpressureStrategy.BUFFER = new BackpressureStrategy("BUFFER", 2);
        BackpressureStrategy.DROP = new BackpressureStrategy("DROP", 3);
        BackpressureStrategy.LATEST = new BackpressureStrategy("LATEST", 4);
        BackpressureStrategy.$VALUES = new BackpressureStrategy[]{BackpressureStrategy.MISSING, BackpressureStrategy.ERROR, BackpressureStrategy.BUFFER, BackpressureStrategy.DROP, BackpressureStrategy.LATEST};
    }

    private BackpressureStrategy(String s, int v) {
        super(s, v);
    }

    public static BackpressureStrategy valueOf(String s) {
        return (BackpressureStrategy)Enum.valueOf(BackpressureStrategy.class, s);
    }

    public static BackpressureStrategy[] values() {
        return (BackpressureStrategy[])BackpressureStrategy.$VALUES.clone();
    }
}

