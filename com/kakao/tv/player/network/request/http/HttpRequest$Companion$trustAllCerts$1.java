package com.kakao.tv.player.network.request.http;

import android.annotation.SuppressLint;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001A\u00020\t2\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\b\u001A\u00020\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000BJ%\u0010\f\u001A\u00020\t2\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\b\u001A\u00020\u0007H\u0017¢\u0006\u0004\b\f\u0010\u000B¨\u0006\r"}, d2 = {"com/kakao/tv/player/network/request/http/HttpRequest$Companion$trustAllCerts$1", "Ljavax/net/ssl/X509TrustManager;", "", "Ljava/security/cert/X509Certificate;", "getAcceptedIssuers", "()[Ljava/security/cert/X509Certificate;", "chain", "", "authType", "Lkotlin/L;", "checkClientTrusted", "([Ljava/security/cert/X509Certificate;Ljava/lang/String;)V", "checkServerTrusted", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class HttpRequest.Companion.trustAllCerts.1 implements X509TrustManager {
    public HttpRequest.Companion.trustAllCerts.1() {
        super();
    }

    @Override  // javax.net.ssl.X509TrustManager
    @SuppressLint({"TrustAllX509TrustManager"})
    public void checkClientTrusted(X509Certificate[] arr_x509Certificate, String s) {
        A.checkNotNullParameter(arr_x509Certificate, "chain");
        A.checkNotNullParameter(s, "authType");
    }

    @Override  // javax.net.ssl.X509TrustManager
    @SuppressLint({"TrustAllX509TrustManager"})
    public void checkServerTrusted(X509Certificate[] arr_x509Certificate, String s) {
        A.checkNotNullParameter(arr_x509Certificate, "chain");
        A.checkNotNullParameter(s, "authType");
    }

    @Override  // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}

