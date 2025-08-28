package io.reactivex.annotations;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class BackpressureKind extends Enum {
    private static final BackpressureKind[] $VALUES;
    public static final enum BackpressureKind ERROR;
    public static final enum BackpressureKind FULL;
    public static final enum BackpressureKind NONE;
    public static final enum BackpressureKind PASS_THROUGH;
    public static final enum BackpressureKind SPECIAL;
    public static final enum BackpressureKind UNBOUNDED_IN;

    static {
        BackpressureKind.PASS_THROUGH = new BackpressureKind("PASS_THROUGH", 0);
        BackpressureKind.FULL = new BackpressureKind("FULL", 1);
        BackpressureKind.SPECIAL = new BackpressureKind("SPECIAL", 2);
        BackpressureKind.UNBOUNDED_IN = new BackpressureKind("UNBOUNDED_IN", 3);
        BackpressureKind.ERROR = new BackpressureKind("ERROR", 4);
        BackpressureKind.NONE = new BackpressureKind("NONE", 5);
        BackpressureKind.$VALUES = new BackpressureKind[]{BackpressureKind.PASS_THROUGH, BackpressureKind.FULL, BackpressureKind.SPECIAL, BackpressureKind.UNBOUNDED_IN, BackpressureKind.ERROR, BackpressureKind.NONE};
    }

    private BackpressureKind(String s, int v) {
        super(s, v);
    }

    public static BackpressureKind valueOf(String s) {
        return (BackpressureKind)Enum.valueOf(BackpressureKind.class, s);
    }

    public static BackpressureKind[] values() {
        return (BackpressureKind[])BackpressureKind.$VALUES.clone();
    }
}

