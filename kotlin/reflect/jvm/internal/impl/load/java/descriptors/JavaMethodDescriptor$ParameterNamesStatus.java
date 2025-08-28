package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class JavaMethodDescriptor.ParameterNamesStatus extends Enum {
    private static final JavaMethodDescriptor.ParameterNamesStatus[] $VALUES;
    public static final enum JavaMethodDescriptor.ParameterNamesStatus NON_STABLE_DECLARED;
    public static final enum JavaMethodDescriptor.ParameterNamesStatus NON_STABLE_SYNTHESIZED;
    public static final enum JavaMethodDescriptor.ParameterNamesStatus STABLE_DECLARED;
    public static final enum JavaMethodDescriptor.ParameterNamesStatus STABLE_SYNTHESIZED;
    public final boolean isStable;
    public final boolean isSynthesized;

    private static void $$$reportNull$$$0(int v) {
        throw new IllegalStateException("@NotNull method kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus.get must not return null");
    }

    static {
        JavaMethodDescriptor.ParameterNamesStatus.NON_STABLE_DECLARED = new JavaMethodDescriptor.ParameterNamesStatus("NON_STABLE_DECLARED", 0, false, false);
        JavaMethodDescriptor.ParameterNamesStatus.STABLE_DECLARED = new JavaMethodDescriptor.ParameterNamesStatus("STABLE_DECLARED", 1, true, false);
        JavaMethodDescriptor.ParameterNamesStatus.NON_STABLE_SYNTHESIZED = new JavaMethodDescriptor.ParameterNamesStatus("NON_STABLE_SYNTHESIZED", 2, false, true);
        JavaMethodDescriptor.ParameterNamesStatus.STABLE_SYNTHESIZED = new JavaMethodDescriptor.ParameterNamesStatus("STABLE_SYNTHESIZED", 3, true, true);
        JavaMethodDescriptor.ParameterNamesStatus.$VALUES = new JavaMethodDescriptor.ParameterNamesStatus[]{JavaMethodDescriptor.ParameterNamesStatus.NON_STABLE_DECLARED, JavaMethodDescriptor.ParameterNamesStatus.STABLE_DECLARED, JavaMethodDescriptor.ParameterNamesStatus.NON_STABLE_SYNTHESIZED, JavaMethodDescriptor.ParameterNamesStatus.STABLE_SYNTHESIZED};
    }

    private JavaMethodDescriptor.ParameterNamesStatus(String s, int v, boolean z, boolean z1) {
        super(s, v);
        this.isStable = z;
        this.isSynthesized = z1;
    }

    public static JavaMethodDescriptor.ParameterNamesStatus get(boolean z, boolean z1) {
        JavaMethodDescriptor.ParameterNamesStatus javaMethodDescriptor$ParameterNamesStatus0;
        if(!z) {
            javaMethodDescriptor$ParameterNamesStatus0 = z1 ? JavaMethodDescriptor.ParameterNamesStatus.NON_STABLE_SYNTHESIZED : JavaMethodDescriptor.ParameterNamesStatus.NON_STABLE_DECLARED;
        }
        else if(z1) {
            javaMethodDescriptor$ParameterNamesStatus0 = JavaMethodDescriptor.ParameterNamesStatus.STABLE_SYNTHESIZED;
        }
        else {
            javaMethodDescriptor$ParameterNamesStatus0 = JavaMethodDescriptor.ParameterNamesStatus.STABLE_DECLARED;
        }
        if(javaMethodDescriptor$ParameterNamesStatus0 == null) {
            JavaMethodDescriptor.ParameterNamesStatus.$$$reportNull$$$0(0);
        }
        return javaMethodDescriptor$ParameterNamesStatus0;
    }

    public static JavaMethodDescriptor.ParameterNamesStatus valueOf(String s) {
        return (JavaMethodDescriptor.ParameterNamesStatus)Enum.valueOf(JavaMethodDescriptor.ParameterNamesStatus.class, s);
    }

    public static JavaMethodDescriptor.ParameterNamesStatus[] values() {
        return (JavaMethodDescriptor.ParameterNamesStatus[])JavaMethodDescriptor.ParameterNamesStatus.$VALUES.clone();
    }
}

