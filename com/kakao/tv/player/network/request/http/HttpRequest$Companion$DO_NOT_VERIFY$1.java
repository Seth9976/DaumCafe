package com.kakao.tv.player.network.request.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u000E\u0010\u0002\u001A\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000E\u0010\u0005\u001A\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "hostname", "", "kotlin.jvm.PlatformType", "session", "Ljavax/net/ssl/SSLSession;", "verify"}, k = 3, mv = {1, 4, 1})
final class HttpRequest.Companion.DO_NOT_VERIFY.1 implements HostnameVerifier {
    public static final HttpRequest.Companion.DO_NOT_VERIFY.1 INSTANCE;

    static {
        HttpRequest.Companion.DO_NOT_VERIFY.1.INSTANCE = new HttpRequest.Companion.DO_NOT_VERIFY.1();
    }

    public HttpRequest.Companion.DO_NOT_VERIFY.1() {
        super();
    }

    @Override  // javax.net.ssl.HostnameVerifier
    public final boolean verify(String s, SSLSession sSLSession0) {
        return true;
    }
}

