package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.A;
import okhttp3.E;

public final class b {
    public final List a;
    public int b;
    public boolean c;
    public boolean d;

    public b(List list0) {
        A.checkNotNullParameter(list0, "connectionSpecs");
        super();
        this.a = list0;
    }

    public final E configureSecureSocket(SSLSocket sSLSocket0) {
        boolean z;
        E e0;
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        int v = this.b;
        List list0 = this.a;
        int v1 = list0.size();
        while(true) {
            e0 = null;
            z = true;
            if(v >= v1) {
                break;
            }
            e0 = (E)list0.get(v);
            if(e0.isCompatible(sSLSocket0)) {
                this.b = v + 1;
                break;
            }
            ++v;
        }
        if(e0 != null) {
            int v2 = this.b;
            int v3 = list0.size();
            while(true) {
                if(v2 >= v3) {
                    z = false;
                    break;
                }
                if(((E)list0.get(v2)).isCompatible(sSLSocket0)) {
                    break;
                }
                ++v2;
            }
            this.c = z;
            e0.apply$okhttp(sSLSocket0, this.d);
            return e0;
        }
        String[] arr_s = sSLSocket0.getEnabledProtocols();
        A.checkNotNull(arr_s);
        String s = Arrays.toString(arr_s);
        A.checkNotNullExpressionValue(s, "toString(this)");
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.d + ", modes=" + list0 + ", supported protocols=" + s);
    }

    // 去混淆评级： 低(23)
    public final boolean connectionFailed(IOException iOException0) {
        A.checkNotNullParameter(iOException0, "e");
        this.d = true;
        return this.c ? !(iOException0 instanceof ProtocolException) && !(iOException0 instanceof InterruptedIOException) && (!(iOException0 instanceof SSLHandshakeException) || !(iOException0.getCause() instanceof CertificateException)) && !(iOException0 instanceof SSLPeerUnverifiedException) && iOException0 instanceof SSLException : false;
    }
}

