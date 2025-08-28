package androidx.constraintlayout.core.state;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Dimension.Type extends Enum {
    private static final Dimension.Type[] $VALUES;
    public static final enum Dimension.Type FIXED;
    public static final enum Dimension.Type MATCH_CONSTRAINT;
    public static final enum Dimension.Type MATCH_PARENT;
    public static final enum Dimension.Type WRAP;

    private static Dimension.Type[] $values() [...] // Inlined contents

    static {
        Dimension.Type.FIXED = new Dimension.Type("FIXED", 0);
        Dimension.Type.WRAP = new Dimension.Type("WRAP", 1);
        Dimension.Type.MATCH_PARENT = new Dimension.Type("MATCH_PARENT", 2);
        Dimension.Type.MATCH_CONSTRAINT = new Dimension.Type("MATCH_CONSTRAINT", 3);
        Dimension.Type.$VALUES = new Dimension.Type[]{Dimension.Type.FIXED, Dimension.Type.WRAP, Dimension.Type.MATCH_PARENT, Dimension.Type.MATCH_CONSTRAINT};
    }

    private Dimension.Type(String s, int v) {
        super(s, v);
    }

    public static Dimension.Type valueOf(String s) {
        return (Dimension.Type)Enum.valueOf(Dimension.Type.class, s);
    }

    public static Dimension.Type[] values() {
        return (Dimension.Type[])Dimension.Type.$VALUES.clone();
    }
}

