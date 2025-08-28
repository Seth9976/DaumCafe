package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.internal.s;
import y8.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class AnnotationUseSiteTarget extends Enum {
    private static final AnnotationUseSiteTarget[] $VALUES;
    public static final enum AnnotationUseSiteTarget CONSTRUCTOR_PARAMETER;
    public static final enum AnnotationUseSiteTarget FIELD;
    public static final enum AnnotationUseSiteTarget FILE;
    public static final enum AnnotationUseSiteTarget PROPERTY;
    public static final enum AnnotationUseSiteTarget PROPERTY_DELEGATE_FIELD;
    public static final enum AnnotationUseSiteTarget PROPERTY_GETTER;
    public static final enum AnnotationUseSiteTarget PROPERTY_SETTER;
    public static final enum AnnotationUseSiteTarget RECEIVER;
    public static final enum AnnotationUseSiteTarget SETTER_PARAMETER;
    private final String renderName;

    private static final AnnotationUseSiteTarget[] $values() [...] // Inlined contents

    static {
        AnnotationUseSiteTarget.FIELD = new AnnotationUseSiteTarget("FIELD", 0, null, 1, null);
        AnnotationUseSiteTarget.FILE = new AnnotationUseSiteTarget("FILE", 1, null, 1, null);
        AnnotationUseSiteTarget.PROPERTY = new AnnotationUseSiteTarget("PROPERTY", 2, null, 1, null);
        AnnotationUseSiteTarget.PROPERTY_GETTER = new AnnotationUseSiteTarget("PROPERTY_GETTER", 3, "get");
        AnnotationUseSiteTarget.PROPERTY_SETTER = new AnnotationUseSiteTarget("PROPERTY_SETTER", 4, "set");
        AnnotationUseSiteTarget.RECEIVER = new AnnotationUseSiteTarget("RECEIVER", 5, null, 1, null);
        AnnotationUseSiteTarget.CONSTRUCTOR_PARAMETER = new AnnotationUseSiteTarget("CONSTRUCTOR_PARAMETER", 6, "param");
        AnnotationUseSiteTarget.SETTER_PARAMETER = new AnnotationUseSiteTarget("SETTER_PARAMETER", 7, "setparam");
        AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD = new AnnotationUseSiteTarget("PROPERTY_DELEGATE_FIELD", 8, "delegate");
        AnnotationUseSiteTarget.$VALUES = new AnnotationUseSiteTarget[]{AnnotationUseSiteTarget.FIELD, AnnotationUseSiteTarget.FILE, AnnotationUseSiteTarget.PROPERTY, AnnotationUseSiteTarget.PROPERTY_GETTER, AnnotationUseSiteTarget.PROPERTY_SETTER, AnnotationUseSiteTarget.RECEIVER, AnnotationUseSiteTarget.CONSTRUCTOR_PARAMETER, AnnotationUseSiteTarget.SETTER_PARAMETER, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD};
    }

    private AnnotationUseSiteTarget(String s, int v, String s1) {
        super(s, v);
        if(s1 == null) {
            s1 = a.toLowerCaseAsciiOnly(this.name());
        }
        this.renderName = s1;
    }

    public AnnotationUseSiteTarget(String s, int v, String s1, int v1, s s2) {
        if((v1 & 1) != 0) {
            s1 = null;
        }
        this(s, v, s1);
    }

    public final String getRenderName() {
        return this.renderName;
    }

    public static AnnotationUseSiteTarget valueOf(String s) {
        return (AnnotationUseSiteTarget)Enum.valueOf(AnnotationUseSiteTarget.class, s);
    }

    public static AnnotationUseSiteTarget[] values() {
        return (AnnotationUseSiteTarget[])AnnotationUseSiteTarget.$VALUES.clone();
    }
}

