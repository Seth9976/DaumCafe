package androidx.work;

import kotlin.jvm.internal.A;

public abstract class r {
    public static final String a;

    static {
        String s = z.tagWithPrefix("InputMerger");
        A.checkNotNullExpressionValue(s, "tagWithPrefix(\"InputMerger\")");
        r.a = s;
    }

    public static final p fromClassName(String s) {
        A.checkNotNullParameter(s, "className");
        try {
            Object object0 = Class.forName(s).getDeclaredConstructor(null).newInstance(null);
            A.checkNotNull(object0, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (p)object0;
        }
        catch(Exception exception0) {
            z.get().error(r.a, "Trouble instantiating " + s, exception0);
            return null;
        }
    }
}

