package com.kakao.tv.player.player.upstream;

import android.annotation.SuppressLint;
import java.net.InetAddress;
import java.net.Socket;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class TLSSocketFactory extends SSLSocketFactory {
    private static final String TAG = "TLSSocketFactory";
    private SSLSocketFactory delegate;

    public TLSSocketFactory() {
        super();
        SSLContext sSLContext0 = SSLContext.getInstance("TLS");
        sSLContext0.init(null, new TrustManager[]{new X509TrustManager() {
            {
                TLSSocketFactory.this = tLSSocketFactory0;
                super();
            }

            @Override  // javax.net.ssl.X509TrustManager
            @SuppressLint({"TrustAllX509TrustManager"})
            public void checkClientTrusted(X509Certificate[] arr_x509Certificate, String s) {
            }

            @Override  // javax.net.ssl.X509TrustManager
            @SuppressLint({"TrustAllX509TrustManager"})
            public void checkServerTrusted(X509Certificate[] arr_x509Certificate, String s) {
            }

            @Override  // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        }}, new SecureRandom());
        this.delegate = sSLContext0.getSocketFactory();
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket() {
        return this.enableTLSOnSocket(this.delegate.createSocket());
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket(String s, int v) {
        return this.enableTLSOnSocket(this.delegate.createSocket(s, v));
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket(String s, int v, InetAddress inetAddress0, int v1) {
        return this.enableTLSOnSocket(this.delegate.createSocket(s, v, inetAddress0, v1));
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress0, int v) {
        return this.enableTLSOnSocket(this.delegate.createSocket(inetAddress0, v));
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress0, int v, InetAddress inetAddress1, int v1) {
        return this.enableTLSOnSocket(this.delegate.createSocket(inetAddress0, v, inetAddress1, v1));
    }

    @Override  // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket0, String s, int v, boolean z) {
        return this.enableTLSOnSocket(this.delegate.createSocket(socket0, s, v, z));
    }

    private Socket enableTLSOnSocket(Socket socket0) {
        if(socket0 instanceof SSLSocket) {
            ((SSLSocket)socket0).setEnabledProtocols(new String[]{"TLSv1.1", "TLSv1.2"});
        }
        return socket0;
    }

    @Override  // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.delegate.getDefaultCipherSuites();
    }

    @Override  // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.delegate.getSupportedCipherSuites();
    }
}

