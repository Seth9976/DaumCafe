package he;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.A;
import kotlin.text.e;

public class j implements v {
    public static final i Companion;
    public final Class a;
    public final Method b;
    public final Method c;
    public final Method d;
    public final Method e;
    public static final s f;

    static {
        i i0 = new i(null);
        j.Companion = i0;
        j.f = i0.factory("com.google.android.gms.org.conscrypt");
    }

    public j(Class class0) {
        A.checkNotNullParameter(class0, "sslSocketClass");
        super();
        this.a = class0;
        Method method0 = class0.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        A.checkNotNullExpressionValue(method0, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.b = method0;
        this.c = class0.getMethod("setHostname", String.class);
        this.d = class0.getMethod("getAlpnSelectedProtocol", null);
        this.e = class0.getMethod("setAlpnProtocols", byte[].class);
    }

    public static final s access$getPlayProviderFactory$cp() {
        return j.f;
    }

    @Override  // he.v
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        A.checkNotNullParameter(list0, "protocols");
        if(this.matchesSocket(sSLSocket0)) {
            try {
                this.b.invoke(sSLSocket0, Boolean.TRUE);
                if(s != null) {
                    this.c.invoke(sSLSocket0, s);
                }
                Object[] arr_object = {ge.s.Companion.concatLengthPrefixed(list0)};
                this.e.invoke(sSLSocket0, arr_object);
                return;
            }
            catch(IllegalAccessException illegalAccessException0) {
            }
            catch(InvocationTargetException invocationTargetException0) {
                throw new AssertionError(invocationTargetException0);
            }
            throw new AssertionError(illegalAccessException0);
        }
    }

    @Override  // he.v
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        if(!this.matchesSocket(sSLSocket0)) {
            return null;
        }
        try {
            byte[] arr_b = (byte[])this.d.invoke(sSLSocket0, null);
            return arr_b == null ? null : new String(arr_b, e.UTF_8);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new AssertionError(illegalAccessException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            Throwable throwable0 = invocationTargetException0.getCause();
            if(!(throwable0 instanceof NullPointerException) || !A.areEqual(((NullPointerException)throwable0).getMessage(), "ssl == null")) {
                throw new AssertionError(invocationTargetException0);
            }
            return null;
        }
    }

    @Override  // he.v
    public boolean isSupported() {
        return ge.e.Companion.isSupported();
    }

    @Override  // he.v
    public boolean matchesSocket(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        return this.a.isInstance(sSLSocket0);
    }

    @Override  // he.v
    public boolean matchesSocketFactory(SSLSocketFactory sSLSocketFactory0) {
        return u.matchesSocketFactory(this, sSLSocketFactory0);
    }

    @Override  // he.v
    public X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
        return u.trustManager(this, sSLSocketFactory0);
    }
}

