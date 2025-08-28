package androidx.constraintlayout.core.widgets.analyzer;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class WidgetRun.RunType extends Enum {
    private static final WidgetRun.RunType[] $VALUES;
    public static final enum WidgetRun.RunType CENTER;
    public static final enum WidgetRun.RunType END;
    public static final enum WidgetRun.RunType NONE;
    public static final enum WidgetRun.RunType START;

    private static WidgetRun.RunType[] $values() [...] // Inlined contents

    static {
        WidgetRun.RunType.NONE = new WidgetRun.RunType("NONE", 0);
        WidgetRun.RunType.START = new WidgetRun.RunType("START", 1);
        WidgetRun.RunType.END = new WidgetRun.RunType("END", 2);
        WidgetRun.RunType.CENTER = new WidgetRun.RunType("CENTER", 3);
        WidgetRun.RunType.$VALUES = new WidgetRun.RunType[]{WidgetRun.RunType.NONE, WidgetRun.RunType.START, WidgetRun.RunType.END, WidgetRun.RunType.CENTER};
    }

    private WidgetRun.RunType(String s, int v) {
        super(s, v);
    }

    public static WidgetRun.RunType valueOf(String s) {
        return (WidgetRun.RunType)Enum.valueOf(WidgetRun.RunType.class, s);
    }

    public static WidgetRun.RunType[] values() {
        return (WidgetRun.RunType[])WidgetRun.RunType.$VALUES.clone();
    }
}

