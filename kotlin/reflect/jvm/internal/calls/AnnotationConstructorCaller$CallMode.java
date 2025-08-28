package kotlin.reflect.jvm.internal.calls;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode", "", "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "<init>", "(Ljava/lang/String;I)V", "CALL_BY_NAME", "POSITIONAL_CALL", "kotlin-reflection"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class AnnotationConstructorCaller.CallMode extends Enum {
    private static final AnnotationConstructorCaller.CallMode[] $VALUES;
    public static final enum AnnotationConstructorCaller.CallMode CALL_BY_NAME;
    public static final enum AnnotationConstructorCaller.CallMode POSITIONAL_CALL;

    private static final AnnotationConstructorCaller.CallMode[] $values() [...] // Inlined contents

    static {
        AnnotationConstructorCaller.CallMode.CALL_BY_NAME = new AnnotationConstructorCaller.CallMode("CALL_BY_NAME", 0);
        AnnotationConstructorCaller.CallMode.POSITIONAL_CALL = new AnnotationConstructorCaller.CallMode("POSITIONAL_CALL", 1);
        AnnotationConstructorCaller.CallMode.$VALUES = new AnnotationConstructorCaller.CallMode[]{AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL};
    }

    private AnnotationConstructorCaller.CallMode(String s, int v) {
        super(s, v);
    }

    public static AnnotationConstructorCaller.CallMode valueOf(String s) {
        return (AnnotationConstructorCaller.CallMode)Enum.valueOf(AnnotationConstructorCaller.CallMode.class, s);
    }

    public static AnnotationConstructorCaller.CallMode[] values() {
        return (AnnotationConstructorCaller.CallMode[])AnnotationConstructorCaller.CallMode.$VALUES.clone();
    }
}

