package kotlin.reflect.jvm.internal.impl.load.java;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ReportLevel extends Enum {
    private static final ReportLevel[] $VALUES;
    public static final K Companion;
    public static final enum ReportLevel IGNORE;
    public static final enum ReportLevel STRICT;
    public static final enum ReportLevel WARN;
    private final String description;

    private static final ReportLevel[] $values() [...] // Inlined contents

    static {
        ReportLevel.IGNORE = new ReportLevel("IGNORE", 0, "ignore");
        ReportLevel.WARN = new ReportLevel("WARN", 1, "warn");
        ReportLevel.STRICT = new ReportLevel("STRICT", 2, "strict");
        ReportLevel.$VALUES = new ReportLevel[]{ReportLevel.IGNORE, ReportLevel.WARN, ReportLevel.STRICT};
        ReportLevel.Companion = new K(null);
    }

    private ReportLevel(String s, int v, String s1) {
        super(s, v);
        this.description = s1;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean isIgnore() {
        return this == ReportLevel.IGNORE;
    }

    public final boolean isWarning() {
        return this == ReportLevel.WARN;
    }

    public static ReportLevel valueOf(String s) {
        return (ReportLevel)Enum.valueOf(ReportLevel.class, s);
    }

    public static ReportLevel[] values() {
        return (ReportLevel[])ReportLevel.$VALUES.clone();
    }
}

