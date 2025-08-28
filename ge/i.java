package ge;

import java.security.cert.X509Certificate;
import javax.net.ssl.SSLSession;
import org.conscrypt.ConscryptHostnameVerifier;

public final class i implements ConscryptHostnameVerifier {
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean verify(String s, SSLSession sSLSession0) {
        return true;
    }

    public boolean verify(X509Certificate[] arr_x509Certificate, String s, SSLSession sSLSession0) {
        return true;
    }
}

