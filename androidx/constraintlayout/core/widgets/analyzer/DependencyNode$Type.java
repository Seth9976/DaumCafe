package androidx.constraintlayout.core.widgets.analyzer;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class DependencyNode.Type extends Enum {
    private static final DependencyNode.Type[] $VALUES;
    public static final enum DependencyNode.Type BASELINE;
    public static final enum DependencyNode.Type BOTTOM;
    public static final enum DependencyNode.Type HORIZONTAL_DIMENSION;
    public static final enum DependencyNode.Type LEFT;
    public static final enum DependencyNode.Type RIGHT;
    public static final enum DependencyNode.Type TOP;
    public static final enum DependencyNode.Type UNKNOWN;
    public static final enum DependencyNode.Type VERTICAL_DIMENSION;

    private static DependencyNode.Type[] $values() [...] // Inlined contents

    static {
        DependencyNode.Type.UNKNOWN = new DependencyNode.Type("UNKNOWN", 0);
        DependencyNode.Type.HORIZONTAL_DIMENSION = new DependencyNode.Type("HORIZONTAL_DIMENSION", 1);
        DependencyNode.Type.VERTICAL_DIMENSION = new DependencyNode.Type("VERTICAL_DIMENSION", 2);
        DependencyNode.Type.LEFT = new DependencyNode.Type("LEFT", 3);
        DependencyNode.Type.RIGHT = new DependencyNode.Type("RIGHT", 4);
        DependencyNode.Type.TOP = new DependencyNode.Type("TOP", 5);
        DependencyNode.Type.BOTTOM = new DependencyNode.Type("BOTTOM", 6);
        DependencyNode.Type.BASELINE = new DependencyNode.Type("BASELINE", 7);
        DependencyNode.Type.$VALUES = new DependencyNode.Type[]{DependencyNode.Type.UNKNOWN, DependencyNode.Type.HORIZONTAL_DIMENSION, DependencyNode.Type.VERTICAL_DIMENSION, DependencyNode.Type.LEFT, DependencyNode.Type.RIGHT, DependencyNode.Type.TOP, DependencyNode.Type.BOTTOM, DependencyNode.Type.BASELINE};
    }

    private DependencyNode.Type(String s, int v) {
        super(s, v);
    }

    public static DependencyNode.Type valueOf(String s) {
        return (DependencyNode.Type)Enum.valueOf(DependencyNode.Type.class, s);
    }

    public static DependencyNode.Type[] values() {
        return (DependencyNode.Type[])DependencyNode.Type.$VALUES.clone();
    }
}

