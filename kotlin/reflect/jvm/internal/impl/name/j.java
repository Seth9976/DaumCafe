package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.A;
import kotlin.text.Regex;

public final class j {
    public static final j INSTANCE;
    public static final Regex a;

    static {
        j.INSTANCE = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j.a = new Regex("[^\\p{L}\\p{Digit}]");
    }

    public static final i contextReceiverName(int v) {
        i i0 = i.identifier(("_context_receiver_" + v));
        A.checkNotNullExpressionValue(i0, "identifier(\"_context_receiver_$index\")");
        return i0;
    }

    public static final String sanitizeAsJavaIdentifier(String s) {
        A.checkNotNullParameter(s, "name");
        return j.a.replace(s, "_");
    }
}

