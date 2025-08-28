package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class GeneratedMessageLite.MethodToInvoke extends Enum {
    private static final GeneratedMessageLite.MethodToInvoke[] $VALUES;
    public static final enum GeneratedMessageLite.MethodToInvoke BUILD_MESSAGE_INFO;
    public static final enum GeneratedMessageLite.MethodToInvoke GET_DEFAULT_INSTANCE;
    public static final enum GeneratedMessageLite.MethodToInvoke GET_MEMOIZED_IS_INITIALIZED;
    public static final enum GeneratedMessageLite.MethodToInvoke GET_PARSER;
    public static final enum GeneratedMessageLite.MethodToInvoke NEW_BUILDER;
    public static final enum GeneratedMessageLite.MethodToInvoke NEW_MUTABLE_INSTANCE;
    public static final enum GeneratedMessageLite.MethodToInvoke SET_MEMOIZED_IS_INITIALIZED;

    static {
        GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED = new GeneratedMessageLite.MethodToInvoke("GET_MEMOIZED_IS_INITIALIZED", 0);
        GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED = new GeneratedMessageLite.MethodToInvoke("SET_MEMOIZED_IS_INITIALIZED", 1);
        GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO = new GeneratedMessageLite.MethodToInvoke("BUILD_MESSAGE_INFO", 2);
        GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE = new GeneratedMessageLite.MethodToInvoke("NEW_MUTABLE_INSTANCE", 3);
        GeneratedMessageLite.MethodToInvoke.NEW_BUILDER = new GeneratedMessageLite.MethodToInvoke("NEW_BUILDER", 4);
        GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE = new GeneratedMessageLite.MethodToInvoke("GET_DEFAULT_INSTANCE", 5);
        GeneratedMessageLite.MethodToInvoke.GET_PARSER = new GeneratedMessageLite.MethodToInvoke("GET_PARSER", 6);
        GeneratedMessageLite.MethodToInvoke.$VALUES = new GeneratedMessageLite.MethodToInvoke[]{GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED, GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO, GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE, GeneratedMessageLite.MethodToInvoke.NEW_BUILDER, GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE, GeneratedMessageLite.MethodToInvoke.GET_PARSER};
    }

    private GeneratedMessageLite.MethodToInvoke(String s, int v) {
        super(s, v);
    }

    public static GeneratedMessageLite.MethodToInvoke valueOf(String s) {
        return (GeneratedMessageLite.MethodToInvoke)Enum.valueOf(GeneratedMessageLite.MethodToInvoke.class, s);
    }

    public static GeneratedMessageLite.MethodToInvoke[] values() {
        return (GeneratedMessageLite.MethodToInvoke[])GeneratedMessageLite.MethodToInvoke.$VALUES.clone();
    }
}

