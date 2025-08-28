package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Helper.Type extends Enum {
    private static final Helper.Type[] $VALUES;
    public static final enum Helper.Type BARRIER;
    public static final enum Helper.Type HORIZONTAL_CHAIN;
    public static final enum Helper.Type HORIZONTAL_GUIDELINE;
    public static final enum Helper.Type VERTICAL_CHAIN;
    public static final enum Helper.Type VERTICAL_GUIDELINE;

    private static Helper.Type[] $values() [...] // Inlined contents

    static {
        Helper.Type.VERTICAL_GUIDELINE = new Helper.Type("VERTICAL_GUIDELINE", 0);
        Helper.Type.HORIZONTAL_GUIDELINE = new Helper.Type("HORIZONTAL_GUIDELINE", 1);
        Helper.Type.VERTICAL_CHAIN = new Helper.Type("VERTICAL_CHAIN", 2);
        Helper.Type.HORIZONTAL_CHAIN = new Helper.Type("HORIZONTAL_CHAIN", 3);
        Helper.Type.BARRIER = new Helper.Type("BARRIER", 4);
        Helper.Type.$VALUES = new Helper.Type[]{Helper.Type.VERTICAL_GUIDELINE, Helper.Type.HORIZONTAL_GUIDELINE, Helper.Type.VERTICAL_CHAIN, Helper.Type.HORIZONTAL_CHAIN, Helper.Type.BARRIER};
    }

    private Helper.Type(String s, int v) {
        super(s, v);
    }

    public static Helper.Type valueOf(String s) {
        return (Helper.Type)Enum.valueOf(Helper.Type.class, s);
    }

    public static Helper.Type[] values() {
        return (Helper.Type[])Helper.Type.$VALUES.clone();
    }
}

