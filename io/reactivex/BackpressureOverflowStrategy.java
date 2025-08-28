package io.reactivex;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class BackpressureOverflowStrategy extends Enum {
    private static final BackpressureOverflowStrategy[] $VALUES;
    public static final enum BackpressureOverflowStrategy DROP_LATEST;
    public static final enum BackpressureOverflowStrategy DROP_OLDEST;
    public static final enum BackpressureOverflowStrategy ERROR;

    static {
        BackpressureOverflowStrategy.ERROR = new BackpressureOverflowStrategy("ERROR", 0);
        BackpressureOverflowStrategy.DROP_OLDEST = new BackpressureOverflowStrategy("DROP_OLDEST", 1);
        BackpressureOverflowStrategy.DROP_LATEST = new BackpressureOverflowStrategy("DROP_LATEST", 2);
        BackpressureOverflowStrategy.$VALUES = new BackpressureOverflowStrategy[]{BackpressureOverflowStrategy.ERROR, BackpressureOverflowStrategy.DROP_OLDEST, BackpressureOverflowStrategy.DROP_LATEST};
    }

    private BackpressureOverflowStrategy(String s, int v) {
        super(s, v);
    }

    public static BackpressureOverflowStrategy valueOf(String s) {
        return (BackpressureOverflowStrategy)Enum.valueOf(BackpressureOverflowStrategy.class, s);
    }

    public static BackpressureOverflowStrategy[] values() {
        return (BackpressureOverflowStrategy[])BackpressureOverflowStrategy.$VALUES.clone();
    }
}

