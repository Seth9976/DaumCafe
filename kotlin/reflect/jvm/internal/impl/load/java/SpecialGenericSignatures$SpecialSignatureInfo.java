package kotlin.reflect.jvm.internal.impl.load.java;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class SpecialGenericSignatures.SpecialSignatureInfo extends Enum {
    private static final SpecialGenericSignatures.SpecialSignatureInfo[] $VALUES;
    public static final enum SpecialGenericSignatures.SpecialSignatureInfo OBJECT_PARAMETER_GENERIC;
    public static final enum SpecialGenericSignatures.SpecialSignatureInfo OBJECT_PARAMETER_NON_GENERIC;
    public static final enum SpecialGenericSignatures.SpecialSignatureInfo ONE_COLLECTION_PARAMETER;
    private final boolean isObjectReplacedWithTypeParameter;
    private final String valueParametersSignature;

    private static final SpecialGenericSignatures.SpecialSignatureInfo[] $values() [...] // Inlined contents

    static {
        SpecialGenericSignatures.SpecialSignatureInfo.ONE_COLLECTION_PARAMETER = new SpecialGenericSignatures.SpecialSignatureInfo("ONE_COLLECTION_PARAMETER", 0, "Ljava/util/Collection<+Ljava/lang/Object;>;", false);
        SpecialGenericSignatures.SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC = new SpecialGenericSignatures.SpecialSignatureInfo("OBJECT_PARAMETER_NON_GENERIC", 1, null, true);
        SpecialGenericSignatures.SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC = new SpecialGenericSignatures.SpecialSignatureInfo("OBJECT_PARAMETER_GENERIC", 2, "Ljava/lang/Object;", true);
        SpecialGenericSignatures.SpecialSignatureInfo.$VALUES = new SpecialGenericSignatures.SpecialSignatureInfo[]{SpecialGenericSignatures.SpecialSignatureInfo.ONE_COLLECTION_PARAMETER, SpecialGenericSignatures.SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC, SpecialGenericSignatures.SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC};
    }

    private SpecialGenericSignatures.SpecialSignatureInfo(String s, int v, String s1, boolean z) {
        super(s, v);
        this.valueParametersSignature = s1;
        this.isObjectReplacedWithTypeParameter = z;
    }

    public static SpecialGenericSignatures.SpecialSignatureInfo valueOf(String s) {
        return (SpecialGenericSignatures.SpecialSignatureInfo)Enum.valueOf(SpecialGenericSignatures.SpecialSignatureInfo.class, s);
    }

    public static SpecialGenericSignatures.SpecialSignatureInfo[] values() {
        return (SpecialGenericSignatures.SpecialSignatureInfo[])SpecialGenericSignatures.SpecialSignatureInfo.$VALUES.clone();
    }
}

