package ge;

import java.lang.reflect.Method;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l {
    public l(s s0) {
        super();
    }

    public final ge.s buildIfSupported() {
        Class class0 = SSLSocket.class;
        String s = System.getProperty("java.specification.version", "unknown");
        try {
            A.checkNotNullExpressionValue(s, "jvmVersion");
            if(Integer.parseInt(s) >= 9) {
                return null;
            }
        }
        catch(NumberFormatException unused_ex) {
        }
        try {
            Class class1 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
            Class class2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
            Class class3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
            Class class4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
            Method method0 = class1.getMethod("put", class0, class2);
            Method method1 = class1.getMethod("get", class0);
            Method method2 = class1.getMethod("remove", class0);
            A.checkNotNullExpressionValue(method0, "putMethod");
            A.checkNotNullExpressionValue(method1, "getMethod");
            A.checkNotNullExpressionValue(method2, "removeMethod");
            A.checkNotNullExpressionValue(class3, "clientProviderClass");
            A.checkNotNullExpressionValue(class4, "serverProviderClass");
            return new m(method0, method1, method2, class3, class4);
        }
        catch(ClassNotFoundException | NoSuchMethodException unused_ex) {
            return null;
        }
    }
}

