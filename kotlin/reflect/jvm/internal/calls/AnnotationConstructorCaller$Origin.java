package kotlin.reflect.jvm.internal.calls;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"kotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin", "", "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;", "<init>", "(Ljava/lang/String;I)V", "JAVA", "KOTLIN", "kotlin-reflection"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class AnnotationConstructorCaller.Origin extends Enum {
    private static final AnnotationConstructorCaller.Origin[] $VALUES;
    public static final enum AnnotationConstructorCaller.Origin JAVA;
    public static final enum AnnotationConstructorCaller.Origin KOTLIN;

    private static final AnnotationConstructorCaller.Origin[] $values() [...] // Inlined contents

    static {
        AnnotationConstructorCaller.Origin.JAVA = new AnnotationConstructorCaller.Origin("JAVA", 0);
        AnnotationConstructorCaller.Origin.KOTLIN = new AnnotationConstructorCaller.Origin("KOTLIN", 1);
        AnnotationConstructorCaller.Origin.$VALUES = new AnnotationConstructorCaller.Origin[]{AnnotationConstructorCaller.Origin.JAVA, AnnotationConstructorCaller.Origin.KOTLIN};
    }

    private AnnotationConstructorCaller.Origin(String s, int v) {
        super(s, v);
    }

    public static AnnotationConstructorCaller.Origin valueOf(String s) {
        return (AnnotationConstructorCaller.Origin)Enum.valueOf(AnnotationConstructorCaller.Origin.class, s);
    }

    public static AnnotationConstructorCaller.Origin[] values() {
        return (AnnotationConstructorCaller.Origin[])AnnotationConstructorCaller.Origin.$VALUES.clone();
    }
}

