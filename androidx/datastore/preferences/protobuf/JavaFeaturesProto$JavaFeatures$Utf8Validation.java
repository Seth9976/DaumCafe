package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class JavaFeaturesProto.JavaFeatures.Utf8Validation extends Enum implements c1 {
    private static final JavaFeaturesProto.JavaFeatures.Utf8Validation[] $VALUES = null;
    public static final enum JavaFeaturesProto.JavaFeatures.Utf8Validation DEFAULT = null;
    public static final int DEFAULT_VALUE = 1;
    public static final enum JavaFeaturesProto.JavaFeatures.Utf8Validation UTF8_VALIDATION_UNKNOWN = null;
    public static final int UTF8_VALIDATION_UNKNOWN_VALUE = 0;
    public static final enum JavaFeaturesProto.JavaFeatures.Utf8Validation VERIFY = null;
    public static final int VERIFY_VALUE = 2;
    private static final d1 internalValueMap;
    private final int value;

    static {
        JavaFeaturesProto.JavaFeatures.Utf8Validation.UTF8_VALIDATION_UNKNOWN = new JavaFeaturesProto.JavaFeatures.Utf8Validation("UTF8_VALIDATION_UNKNOWN", 0, 0);
        JavaFeaturesProto.JavaFeatures.Utf8Validation.DEFAULT = new JavaFeaturesProto.JavaFeatures.Utf8Validation("DEFAULT", 1, 1);
        JavaFeaturesProto.JavaFeatures.Utf8Validation.VERIFY = new JavaFeaturesProto.JavaFeatures.Utf8Validation("VERIFY", 2, 2);
        JavaFeaturesProto.JavaFeatures.Utf8Validation.$VALUES = new JavaFeaturesProto.JavaFeatures.Utf8Validation[]{JavaFeaturesProto.JavaFeatures.Utf8Validation.UTF8_VALIDATION_UNKNOWN, JavaFeaturesProto.JavaFeatures.Utf8Validation.DEFAULT, JavaFeaturesProto.JavaFeatures.Utf8Validation.VERIFY};
        JavaFeaturesProto.JavaFeatures.Utf8Validation.internalValueMap = new l1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private JavaFeaturesProto.JavaFeatures.Utf8Validation(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static JavaFeaturesProto.JavaFeatures.Utf8Validation forNumber(int v) {
        switch(v) {
            case 0: {
                return JavaFeaturesProto.JavaFeatures.Utf8Validation.UTF8_VALIDATION_UNKNOWN;
            }
            case 1: {
                return JavaFeaturesProto.JavaFeatures.Utf8Validation.DEFAULT;
            }
            case 2: {
                return JavaFeaturesProto.JavaFeatures.Utf8Validation.VERIFY;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.c1
    public final int getNumber() {
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return JavaFeaturesProto.JavaFeatures.Utf8Validation.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return m1.a;
    }

    @Deprecated
    public static JavaFeaturesProto.JavaFeatures.Utf8Validation valueOf(int v) {
        return JavaFeaturesProto.JavaFeatures.Utf8Validation.forNumber(v);
    }

    public static JavaFeaturesProto.JavaFeatures.Utf8Validation valueOf(String s) {
        return (JavaFeaturesProto.JavaFeatures.Utf8Validation)Enum.valueOf(JavaFeaturesProto.JavaFeatures.Utf8Validation.class, s);
    }

    public static JavaFeaturesProto.JavaFeatures.Utf8Validation[] values() {
        return (JavaFeaturesProto.JavaFeatures.Utf8Validation[])JavaFeaturesProto.JavaFeatures.Utf8Validation.$VALUES.clone();
    }
}

