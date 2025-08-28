package org.checkerframework.dataflow.qual;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Pure.Kind extends Enum {
    private static final Pure.Kind[] $VALUES;
    public static final enum Pure.Kind DETERMINISTIC;
    public static final enum Pure.Kind SIDE_EFFECT_FREE;

    static {
        Pure.Kind.SIDE_EFFECT_FREE = new Pure.Kind("SIDE_EFFECT_FREE", 0);
        Pure.Kind.DETERMINISTIC = new Pure.Kind("DETERMINISTIC", 1);
        Pure.Kind.$VALUES = new Pure.Kind[]{Pure.Kind.SIDE_EFFECT_FREE, Pure.Kind.DETERMINISTIC};
    }

    private Pure.Kind(String s, int v) {
        super(s, v);
    }

    public static Pure.Kind valueOf(String s) {
        return (Pure.Kind)Enum.valueOf(Pure.Kind.class, s);
    }

    public static Pure.Kind[] values() {
        return (Pure.Kind[])Pure.Kind.$VALUES.clone();
    }
}

