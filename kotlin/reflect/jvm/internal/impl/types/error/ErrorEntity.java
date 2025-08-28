package kotlin.reflect.jvm.internal.impl.types.error;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ErrorEntity extends Enum {
    private static final ErrorEntity[] $VALUES;
    public static final enum ErrorEntity ERROR_CLASS;
    public static final enum ErrorEntity ERROR_FUNCTION;
    public static final enum ErrorEntity ERROR_MODULE;
    public static final enum ErrorEntity ERROR_PROPERTY;
    public static final enum ErrorEntity ERROR_SCOPE;
    public static final enum ErrorEntity ERROR_TYPE;
    public static final enum ErrorEntity PARENT_OF_ERROR_SCOPE;
    private final String debugText;

    private static final ErrorEntity[] $values() [...] // Inlined contents

    static {
        ErrorEntity.ERROR_CLASS = new ErrorEntity("ERROR_CLASS", 0, "<Error class: %s>");
        ErrorEntity.ERROR_FUNCTION = new ErrorEntity("ERROR_FUNCTION", 1, "<Error function>");
        ErrorEntity.ERROR_SCOPE = new ErrorEntity("ERROR_SCOPE", 2, "<Error scope>");
        ErrorEntity.ERROR_MODULE = new ErrorEntity("ERROR_MODULE", 3, "<Error module>");
        ErrorEntity.ERROR_PROPERTY = new ErrorEntity("ERROR_PROPERTY", 4, "<Error property>");
        ErrorEntity.ERROR_TYPE = new ErrorEntity("ERROR_TYPE", 5, "[Error type: %s]");
        ErrorEntity.PARENT_OF_ERROR_SCOPE = new ErrorEntity("PARENT_OF_ERROR_SCOPE", 6, "<Fake parent for error lexical scope>");
        ErrorEntity.$VALUES = new ErrorEntity[]{ErrorEntity.ERROR_CLASS, ErrorEntity.ERROR_FUNCTION, ErrorEntity.ERROR_SCOPE, ErrorEntity.ERROR_MODULE, ErrorEntity.ERROR_PROPERTY, ErrorEntity.ERROR_TYPE, ErrorEntity.PARENT_OF_ERROR_SCOPE};
    }

    private ErrorEntity(String s, int v, String s1) {
        super(s, v);
        this.debugText = s1;
    }

    public final String getDebugText() {
        return this.debugText;
    }

    public static ErrorEntity valueOf(String s) {
        return (ErrorEntity)Enum.valueOf(ErrorEntity.class, s);
    }

    public static ErrorEntity[] values() {
        return (ErrorEntity[])ErrorEntity.$VALUES.clone();
    }
}

