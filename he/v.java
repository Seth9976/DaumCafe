package he;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

public interface v {
    void configureTlsExtensions(SSLSocket arg1, String arg2, List arg3);

    String getSelectedProtocol(SSLSocket arg1);

    boolean isSupported();

    boolean matchesSocket(SSLSocket arg1);

    boolean matchesSocketFactory(SSLSocketFactory arg1);

    X509TrustManager trustManager(SSLSocketFactory arg1);
}

