package androidx.window.core;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"androidx/window/core/SpecificationComputer$VerificationMode", "", "Landroidx/window/core/SpecificationComputer$VerificationMode;", "<init>", "(Ljava/lang/String;I)V", "STRICT", "LOG", "QUIET", "window_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class SpecificationComputer.VerificationMode extends Enum {
    private static final SpecificationComputer.VerificationMode[] $VALUES;
    public static final enum SpecificationComputer.VerificationMode LOG;
    public static final enum SpecificationComputer.VerificationMode QUIET;
    public static final enum SpecificationComputer.VerificationMode STRICT;

    private static final SpecificationComputer.VerificationMode[] $values() [...] // Inlined contents

    static {
        SpecificationComputer.VerificationMode.STRICT = new SpecificationComputer.VerificationMode("STRICT", 0);
        SpecificationComputer.VerificationMode.LOG = new SpecificationComputer.VerificationMode("LOG", 1);
        SpecificationComputer.VerificationMode.QUIET = new SpecificationComputer.VerificationMode("QUIET", 2);
        SpecificationComputer.VerificationMode.$VALUES = new SpecificationComputer.VerificationMode[]{SpecificationComputer.VerificationMode.STRICT, SpecificationComputer.VerificationMode.LOG, SpecificationComputer.VerificationMode.QUIET};
    }

    private SpecificationComputer.VerificationMode(String s, int v) {
        super(s, v);
    }

    public static SpecificationComputer.VerificationMode valueOf(String s) {
        return (SpecificationComputer.VerificationMode)Enum.valueOf(SpecificationComputer.VerificationMode.class, s);
    }

    public static SpecificationComputer.VerificationMode[] values() {
        return (SpecificationComputer.VerificationMode[])SpecificationComputer.VerificationMode.$VALUES.clone();
    }
}

