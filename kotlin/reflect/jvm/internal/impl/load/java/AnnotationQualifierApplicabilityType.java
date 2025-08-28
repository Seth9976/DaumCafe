package kotlin.reflect.jvm.internal.impl.load.java;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class AnnotationQualifierApplicabilityType extends Enum {
    private static final AnnotationQualifierApplicabilityType[] $VALUES;
    public static final enum AnnotationQualifierApplicabilityType FIELD;
    public static final enum AnnotationQualifierApplicabilityType METHOD_RETURN_TYPE;
    public static final enum AnnotationQualifierApplicabilityType TYPE_PARAMETER;
    public static final enum AnnotationQualifierApplicabilityType TYPE_PARAMETER_BOUNDS;
    public static final enum AnnotationQualifierApplicabilityType TYPE_USE;
    public static final enum AnnotationQualifierApplicabilityType VALUE_PARAMETER;
    private final String javaTarget;

    private static final AnnotationQualifierApplicabilityType[] $values() [...] // Inlined contents

    static {
        AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE = new AnnotationQualifierApplicabilityType("METHOD_RETURN_TYPE", 0, "METHOD");
        AnnotationQualifierApplicabilityType.VALUE_PARAMETER = new AnnotationQualifierApplicabilityType("VALUE_PARAMETER", 1, "PARAMETER");
        AnnotationQualifierApplicabilityType.FIELD = new AnnotationQualifierApplicabilityType("FIELD", 2, "FIELD");
        AnnotationQualifierApplicabilityType.TYPE_USE = new AnnotationQualifierApplicabilityType("TYPE_USE", 3, "TYPE_USE");
        AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS = new AnnotationQualifierApplicabilityType("TYPE_PARAMETER_BOUNDS", 4, "TYPE_USE");
        AnnotationQualifierApplicabilityType.TYPE_PARAMETER = new AnnotationQualifierApplicabilityType("TYPE_PARAMETER", 5, "TYPE_PARAMETER");
        AnnotationQualifierApplicabilityType.$VALUES = new AnnotationQualifierApplicabilityType[]{AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, AnnotationQualifierApplicabilityType.FIELD, AnnotationQualifierApplicabilityType.TYPE_USE, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, AnnotationQualifierApplicabilityType.TYPE_PARAMETER};
    }

    private AnnotationQualifierApplicabilityType(String s, int v, String s1) {
        super(s, v);
        this.javaTarget = s1;
    }

    public final String getJavaTarget() {
        return this.javaTarget;
    }

    public static AnnotationQualifierApplicabilityType valueOf(String s) {
        return (AnnotationQualifierApplicabilityType)Enum.valueOf(AnnotationQualifierApplicabilityType.class, s);
    }

    public static AnnotationQualifierApplicabilityType[] values() {
        return (AnnotationQualifierApplicabilityType[])AnnotationQualifierApplicabilityType.$VALUES.clone();
    }
}

