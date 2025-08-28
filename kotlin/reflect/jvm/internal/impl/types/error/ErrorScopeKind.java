package kotlin.reflect.jvm.internal.impl.types.error;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ErrorScopeKind extends Enum {
    private static final ErrorScopeKind[] $VALUES;
    public static final enum ErrorScopeKind CAPTURED_TYPE_SCOPE;
    public static final enum ErrorScopeKind ERASED_RECEIVER_TYPE_SCOPE;
    public static final enum ErrorScopeKind ERROR_TYPE_SCOPE;
    public static final enum ErrorScopeKind INTEGER_LITERAL_TYPE_SCOPE;
    public static final enum ErrorScopeKind NON_CLASSIFIER_SUPER_TYPE_SCOPE;
    public static final enum ErrorScopeKind SCOPE_FOR_ABBREVIATION_TYPE;
    public static final enum ErrorScopeKind SCOPE_FOR_ERROR_CLASS;
    public static final enum ErrorScopeKind SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE;
    public static final enum ErrorScopeKind STUB_TYPE_SCOPE;
    public static final enum ErrorScopeKind UNSUPPORTED_TYPE_SCOPE;
    private final String debugMessage;

    private static final ErrorScopeKind[] $values() [...] // Inlined contents

    static {
        ErrorScopeKind.CAPTURED_TYPE_SCOPE = new ErrorScopeKind("CAPTURED_TYPE_SCOPE", 0, "No member resolution should be done on captured type, it used only during constraint system resolution");
        ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE = new ErrorScopeKind("INTEGER_LITERAL_TYPE_SCOPE", 1, "Scope for integer literal type (%s)");
        ErrorScopeKind.ERASED_RECEIVER_TYPE_SCOPE = new ErrorScopeKind("ERASED_RECEIVER_TYPE_SCOPE", 2, "Error scope for erased receiver type");
        ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE = new ErrorScopeKind("SCOPE_FOR_ABBREVIATION_TYPE", 3, "Scope for abbreviation %s");
        ErrorScopeKind.STUB_TYPE_SCOPE = new ErrorScopeKind("STUB_TYPE_SCOPE", 4, "Scope for stub type %s");
        ErrorScopeKind.NON_CLASSIFIER_SUPER_TYPE_SCOPE = new ErrorScopeKind("NON_CLASSIFIER_SUPER_TYPE_SCOPE", 5, "A scope for common supertype which is not a normal classifier");
        ErrorScopeKind.ERROR_TYPE_SCOPE = new ErrorScopeKind("ERROR_TYPE_SCOPE", 6, "Scope for error type %s");
        ErrorScopeKind.UNSUPPORTED_TYPE_SCOPE = new ErrorScopeKind("UNSUPPORTED_TYPE_SCOPE", 7, "Scope for unsupported type %s");
        ErrorScopeKind.SCOPE_FOR_ERROR_CLASS = new ErrorScopeKind("SCOPE_FOR_ERROR_CLASS", 8, "Error scope for class %s with arguments: %s");
        ErrorScopeKind.SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE = new ErrorScopeKind("SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE", 9, "Error resolution candidate for call %s");
        ErrorScopeKind.$VALUES = new ErrorScopeKind[]{ErrorScopeKind.CAPTURED_TYPE_SCOPE, ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE, ErrorScopeKind.ERASED_RECEIVER_TYPE_SCOPE, ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE, ErrorScopeKind.STUB_TYPE_SCOPE, ErrorScopeKind.NON_CLASSIFIER_SUPER_TYPE_SCOPE, ErrorScopeKind.ERROR_TYPE_SCOPE, ErrorScopeKind.UNSUPPORTED_TYPE_SCOPE, ErrorScopeKind.SCOPE_FOR_ERROR_CLASS, ErrorScopeKind.SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE};
    }

    private ErrorScopeKind(String s, int v, String s1) {
        super(s, v);
        this.debugMessage = s1;
    }

    public final String getDebugMessage() {
        return this.debugMessage;
    }

    public static ErrorScopeKind valueOf(String s) {
        return (ErrorScopeKind)Enum.valueOf(ErrorScopeKind.class, s);
    }

    public static ErrorScopeKind[] values() {
        return (ErrorScopeKind[])ErrorScopeKind.$VALUES.clone();
    }
}

