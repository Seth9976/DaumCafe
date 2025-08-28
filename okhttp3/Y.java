package okhttp3;

import java.util.Comparator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

public final class y {
    public y(s s0) {
        super();
    }

    public static String a(String s) {
        if(N.startsWith$default(s, "TLS_", false, 2, null)) {
            String s1 = s.substring(4);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String).substring(startIndex)");
            return "SSL_" + s1;
        }
        if(N.startsWith$default(s, "SSL_", false, 2, null)) {
            String s2 = s.substring(4);
            A.checkNotNullExpressionValue(s2, "this as java.lang.String).substring(startIndex)");
            return "TLS_" + s2;
        }
        return s;
    }

    public static final z access$init(y y0, String s, int v) {
        y0.getClass();
        z z0 = new z(s, null);
        z.access$getINSTANCES$cp().put(s, z0);
        return z0;
    }

    public final z forJavaName(String s) {
        z z0;
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(s, "javaName");
            z0 = (z)z.access$getINSTANCES$cp().get(s);
            if(z0 == null) {
                z0 = (z)z.access$getINSTANCES$cp().get(y.a(s));
                if(z0 == null) {
                    z0 = new z(s, null);
                }
                z.access$getINSTANCES$cp().put(s, z0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return z0;
    }

    public final Comparator getORDER_BY_NAME$okhttp() {
        return z.access$getORDER_BY_NAME$cp();
    }
}

