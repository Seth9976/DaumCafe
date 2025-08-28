package ge;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.A;

public final class m extends s {
    public static final l Companion;
    public final Method c;
    public final Method d;
    public final Method e;
    public final Class f;
    public final Class g;

    static {
        m.Companion = new l(null);
    }

    public m(Method method0, Method method1, Method method2, Class class0, Class class1) {
        A.checkNotNullParameter(method0, "putMethod");
        A.checkNotNullParameter(method1, "getMethod");
        A.checkNotNullParameter(method2, "removeMethod");
        A.checkNotNullParameter(class0, "clientProviderClass");
        A.checkNotNullParameter(class1, "serverProviderClass");
        super();
        this.c = method0;
        this.d = method1;
        this.e = method2;
        this.f = class0;
        this.g = class1;
    }

    @Override  // ge.s
    public void afterHandshake(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        try {
            this.e.invoke(null, sSLSocket0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new AssertionError("failed to remove ALPN", illegalAccessException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw new AssertionError("failed to remove ALPN", invocationTargetException0);
        }
    }

    @Override  // ge.s
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        A.checkNotNullParameter(list0, "protocols");
        List list1 = s.Companion.alpnProtocolNames(list0);
        try {
            k k0 = new k(list1);
            Object[] arr_object = {sSLSocket0, Proxy.newProxyInstance(s.class.getClassLoader(), new Class[]{this.f, this.g}, k0)};
            this.c.invoke(null, arr_object);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw new AssertionError("failed to set ALPN", invocationTargetException0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new AssertionError("failed to set ALPN", illegalAccessException0);
        }
    }

    @Override  // ge.s
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        try {
            InvocationHandler invocationHandler0 = Proxy.getInvocationHandler(this.d.invoke(null, sSLSocket0));
            A.checkNotNull(invocationHandler0, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            if(!((k)invocationHandler0).getUnsupported() && ((k)invocationHandler0).getSelected() == null) {
                s.log$default(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            }
            return ((k)invocationHandler0).getUnsupported() ? null : ((k)invocationHandler0).getSelected();
        }
        catch(InvocationTargetException invocationTargetException0) {
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new AssertionError("failed to get ALPN selected protocol", illegalAccessException0);
        }
        throw new AssertionError("failed to get ALPN selected protocol", invocationTargetException0);
    }
}

