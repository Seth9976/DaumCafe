package androidx.annotation.experimental;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/annotation/experimental/Experimental$Level", "", "Landroidx/annotation/experimental/Experimental$Level;", "<init>", "(Ljava/lang/String;I)V", "WARNING", "ERROR", "annotation-experimental_release"}, k = 1, mv = {1, 7, 0}, xi = 0x30)
public final class Experimental.Level extends Enum {
    private static final Experimental.Level[] $VALUES;
    public static final enum Experimental.Level ERROR;
    public static final enum Experimental.Level WARNING;

    private static final Experimental.Level[] $values() [...] // Inlined contents

    static {
        Experimental.Level.WARNING = new Experimental.Level("WARNING", 0);
        Experimental.Level.ERROR = new Experimental.Level("ERROR", 1);
        Experimental.Level.$VALUES = new Experimental.Level[]{Experimental.Level.WARNING, Experimental.Level.ERROR};
    }

    private Experimental.Level(String s, int v) {
        super(s, v);
    }

    public static Experimental.Level valueOf(String s) {
        return (Experimental.Level)Enum.valueOf(Experimental.Level.class, s);
    }

    public static Experimental.Level[] values() {
        return (Experimental.Level[])Experimental.Level.$VALUES.clone();
    }
}

