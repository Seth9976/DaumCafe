package he;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class w {
    public w(s s0) {
        super();
    }

    public final v buildIfSupported(String s) {
        A.checkNotNullParameter(s, "packageName");
        try {
            Class class0 = Class.forName((s + ".OpenSSLSocketImpl"));
            A.checkNotNull(class0, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocket>");
            Class class1 = Class.forName((s + ".OpenSSLSocketFactoryImpl"));
            A.checkNotNull(class1, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocketFactory>");
            Class class2 = Class.forName((s + ".SSLParametersImpl"));
            A.checkNotNullExpressionValue(class2, "paramsClass");
            return new x(class0, class1, class2);
        }
        catch(Exception exception0) {
            ge.s.Companion.get().log("unable to load android socket classes", 5, exception0);
            return null;
        }
    }

    public static v buildIfSupported$default(w w0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = "com.android.org.conscrypt";
        }
        return w0.buildIfSupported(s);
    }
}

