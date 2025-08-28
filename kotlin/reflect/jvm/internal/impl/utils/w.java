package kotlin.reflect.jvm.internal.impl.utils;

public abstract class w {
    public static final u a = null;
    public static volatile boolean throwWrappedProcessCanceledException = false;

    static {
        w.a = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 1 || v == 2 ? 2 : 3)];
        switch(v) {
            case 1: 
            case 2: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
                break;
            }
            case 3: {
                arr_object[0] = "throwable";
                break;
            }
            default: {
                arr_object[0] = "value";
            }
        }
        arr_object[1] = v == 1 || v == 2 ? "escapeNull" : "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        switch(v) {
            case 1: 
            case 2: {
                break;
            }
            case 3: {
                arr_object[2] = "escapeThrowable";
                break;
            }
            default: {
                arr_object[2] = v == 4 ? "unescapeExceptionOrNull" : "unescapeNull";
            }
        }
        String s = String.format((v == 1 || v == 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 1 || v == 2 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public static Object escapeNull(Object object0) {
        return object0 == null ? w.a : object0;
    }

    public static Object escapeThrowable(Throwable throwable0) {
        if(throwable0 != null) {
            return new v(throwable0);
        }
        w.a(3);
        throw null;
    }

    public static Object unescapeExceptionOrNull(Object object0) {
        if(object0 != null) {
            return w.unescapeNull(w.unescapeThrowable(object0));
        }
        w.a(4);
        throw null;
    }

    public static Object unescapeNull(Object object0) {
        if(object0 != null) {
            return object0 == w.a ? null : object0;
        }
        w.a(0);
        throw null;
    }

    public static Object unescapeThrowable(Object object0) {
        if(object0 instanceof v) {
            Throwable throwable0 = ((v)object0).getThrowable();
            if(!w.throwWrappedProcessCanceledException || !k.isProcessCanceledException(throwable0)) {
                throw k.rethrow(throwable0);
            }
            throw new WrappedValues.WrappedProcessCanceledException(throwable0);
        }
        return object0;
    }
}

