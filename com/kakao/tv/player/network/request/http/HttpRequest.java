package com.kakao.tv.player.network.request.http;

import com.google.common.base.z;
import com.kakao.tv.player.develop.ExternalLoggerManager;
import com.kakao.tv.player.network.request.base.Response;
import com.kakao.tv.player.player.upstream.TLSSocketFactory;
import com.kakao.tv.player.utils.LocaleUtilsKt;
import java.io.DataOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.TrustManager;
import kotlin.Metadata;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010%\n\u0002\b\u000F\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0005\u0018\u0000 P2\u00020\u0001:\u0002QPB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000B\u001A\u00020\n2\u0012\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001A\u00020\u0007H\u0002\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001A\u00020\u000F2\u0006\u0010\u0013\u001A\u00020\u0012H\u0002\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0018\u001A\u00020\u000F2\u0006\u0010\u0017\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u001B\u001A\u00020\r2\u0006\u0010\u001A\u001A\u00020\u0019H\u0002\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\r\u0010\u001D\u001A\u00020\u0012\u00A2\u0006\u0004\b\u001D\u0010\u001EJ#\u0010 \u001A\u00020\u000F2\u0014\u0010\u001F\u001A\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00A2\u0006\u0004\b \u0010!J\u001F\u0010#\u001A\u00020\u000F2\u0006\u0010\"\u001A\u00020\u00072\b\u0010\u001F\u001A\u0004\u0018\u00010\u0007\u00A2\u0006\u0004\b#\u0010$R\"\u0010\u001A\u001A\u00020\u00078\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u001A\u0010%\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R#\u0010+\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070*8\u0006\u00A2\u0006\f\n\u0004\b+\u0010,\u001A\u0004\b-\u0010.R\"\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070*8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\b\u0010,R\"\u0010/\u001A\u00020\u00078\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b/\u0010%\u001A\u0004\b0\u0010\'\"\u0004\b1\u0010)R(\u00102\u001A\u00020\u00078\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0018\n\u0004\b2\u0010%\u0012\u0004\b5\u00106\u001A\u0004\b3\u0010\'\"\u0004\b4\u0010)R\"\u00107\u001A\u00020\u00078\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b7\u0010%\u001A\u0004\b8\u0010\'\"\u0004\b9\u0010)R\"\u0010;\u001A\u00020:8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b;\u0010<\u001A\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010A\u001A\u00020:8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bA\u0010<\u001A\u0004\bB\u0010>\"\u0004\bC\u0010@R\u0018\u0010F\u001A\u00060Dj\u0002`E8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010J\u001A\u00020\n8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bH\u0010IR\u0014\u0010L\u001A\u00020\u00078BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bK\u0010\'R\u0011\u0010N\u001A\u00020M8F\u00A2\u0006\u0006\u001A\u0004\bN\u0010O\u00A8\u0006R"}, d2 = {"Lcom/kakao/tv/player/network/request/http/HttpRequest;", "", "Lcom/kakao/tv/player/network/request/http/HttpRequest$Builder;", "builder", "<init>", "(Lcom/kakao/tv/player/network/request/http/HttpRequest$Builder;)V", "", "", "params", "paramsEncoding", "", "encodeParameters", "(Ljava/util/Map;Ljava/lang/String;)[B", "Ljava/net/HttpURLConnection;", "httpURLConnection", "Lkotlin/L;", "buildRequest", "(Ljava/net/HttpURLConnection;)V", "Lcom/kakao/tv/player/network/request/base/Response;", "response", "buildResponse", "(Lcom/kakao/tv/player/network/request/base/Response;)V", "setConnectionParametersForRequest", "connection", "addBody", "Ljava/net/URL;", "url", "openConnections", "(Ljava/net/URL;)Ljava/net/HttpURLConnection;", "request", "()Lcom/kakao/tv/player/network/request/base/Response;", "value", "addHeaders", "(Ljava/util/Map;)V", "key", "addHeader", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "", "headers", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "bodyString", "getBodyString", "setBodyString", "method", "getMethod", "setMethod", "getMethod$annotations", "()V", "tag", "getTag", "setTag", "", "readTimeout", "I", "getReadTimeout", "()I", "setReadTimeout", "(I)V", "connectTimeout", "getConnectTimeout", "setConnectTimeout", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "logging", "Ljava/lang/StringBuilder;", "getBody", "()[B", "body", "getBodyContentType", "bodyContentType", "", "isXml", "()Z", "Companion", "Builder", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class HttpRequest {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\u0002\u0010\u0004J\u0018\u0010$\u001A\u00020\u00002\u0006\u0010%\u001A\u00020\u00032\b\u0010&\u001A\u0004\u0018\u00010\u0003J\u000E\u0010\u0005\u001A\u00020\u00002\u0006\u0010&\u001A\u00020\u0003J\u0006\u0010\'\u001A\u00020(J\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010&\u001A\u00020\nJ\u0006\u0010)\u001A\u00020\u0000J\u001C\u0010\u000F\u001A\u00020\u00002\u0014\u0010&\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010*J\u000E\u0010\u0015\u001A\u00020\u00002\u0006\u0010&\u001A\u00020\u0003J\u001C\u0010\u001A\u001A\u00020\u00002\u0014\u0010&\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010*J\u0006\u0010+\u001A\u00020\u0000J\u000E\u0010\u001D\u001A\u00020\u00002\u0006\u0010&\u001A\u00020\nJ\u000E\u0010 \u001A\u00020\u00002\u0006\u0010&\u001A\u00020\u0003R\u001A\u0010\u0005\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004R\u001A\u0010\t\u001A\u00020\nX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER&\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u0014\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\u0004R&\u0010\u001A\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001B\u0010\u0012\"\u0004\b\u001C\u0010\u0014R\u001A\u0010\u001D\u001A\u00020\nX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001E\u0010\f\"\u0004\b\u001F\u0010\u000ER\u001A\u0010 \u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u0007\u00A8\u0006,"}, d2 = {"Lcom/kakao/tv/player/network/request/http/HttpRequest$Builder;", "", "url", "", "(Ljava/lang/String;)V", "bodyString", "getBodyString", "()Ljava/lang/String;", "setBodyString", "connectTimeout", "", "getConnectTimeout", "()I", "setConnectTimeout", "(I)V", "headers", "", "getHeaders", "()Ljava/util/Map;", "setHeaders", "(Ljava/util/Map;)V", "method", "getMethod$annotations", "()V", "getMethod", "setMethod", "params", "getParams", "setParams", "readTimeout", "getReadTimeout", "setReadTimeout", "tag", "getTag", "setTag", "getUrl", "addHeader", "key", "value", "build", "Lcom/kakao/tv/player/network/request/http/HttpRequest;", "delete", "", "post", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private String bodyString;
        private int connectTimeout;
        private Map headers;
        private String method;
        private Map params;
        private int readTimeout;
        private String tag;
        private final String url;

        public Builder(String s) {
            A.checkNotNullParameter(s, "url");
            super();
            this.url = s;
            this.connectTimeout = 5000;
            this.readTimeout = 5000;
            this.headers = new HashMap();
            this.params = new HashMap();
            this.bodyString = "";
            this.method = "GET";
            this.tag = "";
        }

        public final Builder addHeader(String s, String s1) {
            A.checkNotNullParameter(s, "key");
            if(s.length() > 0 && s1 != null && s1.length() != 0) {
                this.headers.put(s, s1);
            }
            return this;
        }

        public final Builder bodyString(String s) {
            A.checkNotNullParameter(s, "value");
            this.bodyString = s;
            return this;
        }

        public final HttpRequest build() {
            return new HttpRequest(this, null);
        }

        public final Builder connectTimeout(int v) {
            this.connectTimeout = v;
            return this;
        }

        public final Builder delete() {
            this.method = "DELETE";
            return this;
        }

        public final String getBodyString() {
            return this.bodyString;
        }

        public final int getConnectTimeout() {
            return this.connectTimeout;
        }

        public final Map getHeaders() {
            return this.headers;
        }

        public final String getMethod() {
            return this.method;
        }

        public static void getMethod$annotations() {
        }

        public final Map getParams() {
            return this.params;
        }

        public final int getReadTimeout() {
            return this.readTimeout;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getUrl() {
            return this.url;
        }

        public final Builder headers(Map map0) {
            if(map0 != null) {
                this.headers.putAll(map0);
            }
            return this;
        }

        public final Builder method(String s) {
            A.checkNotNullParameter(s, "value");
            this.method = s;
            return this;
        }

        public final Builder params(Map map0) {
            if(map0 != null) {
                this.params.putAll(map0);
            }
            return this;
        }

        public final Builder post() {
            this.method = "POST";
            return this;
        }

        public final Builder readTimeout(int v) {
            this.readTimeout = v;
            return this;
        }

        public final void setBodyString(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.bodyString = s;
        }

        public final void setConnectTimeout(int v) {
            this.connectTimeout = v;
        }

        public final void setHeaders(Map map0) {
            A.checkNotNullParameter(map0, "<set-?>");
            this.headers = map0;
        }

        public final void setMethod(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.method = s;
        }

        public final void setParams(Map map0) {
            A.checkNotNullParameter(map0, "<set-?>");
            this.params = map0;
        }

        public final void setReadTimeout(int v) {
            this.readTimeout = v;
        }

        public final void setTag(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.tag = s;
        }

        public final Builder tag(String s) {
            A.checkNotNullParameter(s, "value");
            this.tag = s;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\fH\u0007R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\r"}, d2 = {"Lcom/kakao/tv/player/network/request/http/HttpRequest$Companion;", "", "()V", "DO_NOT_VERIFY", "Ljavax/net/ssl/HostnameVerifier;", "trustAllCerts", "", "Ljavax/net/ssl/TrustManager;", "[Ljavax/net/ssl/TrustManager;", "builder", "Lcom/kakao/tv/player/network/request/http/HttpRequest$Builder;", "url", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Builder builder(String s) {
            A.checkNotNullParameter(s, "url");
            return new Builder(s);
        }
    }

    public static final Companion Companion;
    private static final HostnameVerifier DO_NOT_VERIFY;
    private String bodyString;
    private int connectTimeout;
    private final Map headers;
    private final StringBuilder logging;
    private String method;
    private Map params;
    private int readTimeout;
    private String tag;
    private static final TrustManager[] trustAllCerts;
    private String url;

    static {
        HttpRequest.Companion = new Companion(null);
        HttpRequest.trustAllCerts = new TrustManager[]{new HttpRequest.Companion.trustAllCerts.1()};
        HttpRequest.DO_NOT_VERIFY = HttpRequest.Companion.DO_NOT_VERIFY.1.INSTANCE;
    }

    private HttpRequest(Builder httpRequest$Builder0) {
        super();
        this.url = httpRequest$Builder0.getUrl();
        this.headers = httpRequest$Builder0.getHeaders();
        this.params = httpRequest$Builder0.getParams();
        this.bodyString = httpRequest$Builder0.getBodyString();
        this.method = httpRequest$Builder0.getMethod();
        this.tag = httpRequest$Builder0.getTag();
        this.readTimeout = httpRequest$Builder0.getReadTimeout();
        this.connectTimeout = httpRequest$Builder0.getConnectTimeout();
        this.logging = new StringBuilder();
    }

    public HttpRequest(Builder httpRequest$Builder0, s s0) {
        this(httpRequest$Builder0);
    }

    private final void addBody(HttpURLConnection httpURLConnection0) {
        if(this.getBody().length != 0) {
            httpURLConnection0.setDoOutput(true);
            httpURLConnection0.addRequestProperty("Content-Type", "application/json;charset=utf-8");
            DataOutputStream dataOutputStream0 = new DataOutputStream(httpURLConnection0.getOutputStream());
            try {
                dataOutputStream0.write(this.getBody());
            }
            catch(Throwable throwable0) {
                c.closeFinally(dataOutputStream0, throwable0);
                throw throwable0;
            }
            c.closeFinally(dataOutputStream0, null);
        }
    }

    public final void addHeader(String s, String s1) {
        A.checkNotNullParameter(s, "key");
        if(s.length() > 0 && s1 != null && s1.length() != 0) {
            this.headers.put(s, s1);
        }
    }

    public final void addHeaders(Map map0) {
        if(map0 != null) {
            this.headers.putAll(map0);
        }
    }

    private final void buildRequest(HttpURLConnection httpURLConnection0) {
        if(ExternalLoggerManager.Companion.hasDebugLogger()) {
            String s = (String)this.headers.get("Logger-Prefix");
            if(s == null) {
                s = "";
            }
            if(s.length() > 0) {
                this.logging.append(s);
                this.logging.append(" [");
                URL uRL0 = httpURLConnection0.getURL();
                A.checkNotNullExpressionValue(uRL0, "httpURLConnection.url");
                String s1 = uRL0.getPath();
                this.logging.append(s1);
                this.logging.append("]");
                this.logging.append("[:split:]");
                this.logging.append("\n");
                this.logging.append("/* URL */\n");
                String s2 = httpURLConnection0.getRequestMethod();
                this.logging.append(s2);
                this.logging.append(", ");
                URL uRL1 = httpURLConnection0.getURL();
                A.checkNotNullExpressionValue(uRL1, "httpURLConnection.url");
                int v = uRL1.getDefaultPort();
                this.logging.append(v);
                this.logging.append(", ");
                URL uRL2 = httpURLConnection0.getURL();
                A.checkNotNullExpressionValue(uRL2, "httpURLConnection.url");
                String s3 = uRL2.getProtocol();
                this.logging.append(s3);
                this.logging.append("://");
                URL uRL3 = httpURLConnection0.getURL();
                A.checkNotNullExpressionValue(uRL3, "httpURLConnection.url");
                String s4 = uRL3.getHost();
                this.logging.append(s4);
                URL uRL4 = httpURLConnection0.getURL();
                A.checkNotNullExpressionValue(uRL4, "httpURLConnection.url");
                String s5 = uRL4.getPath();
                this.logging.append(s5);
                this.logging.append("\n");
            }
            else {
                String s6 = httpURLConnection0.getRequestMethod();
                this.logging.append(s6);
                this.logging.append(", ");
                URL uRL5 = httpURLConnection0.getURL();
                A.checkNotNullExpressionValue(uRL5, "httpURLConnection.url");
                int v1 = uRL5.getDefaultPort();
                this.logging.append(v1);
                this.logging.append(", ");
                URL uRL6 = httpURLConnection0.getURL();
                A.checkNotNullExpressionValue(uRL6, "httpURLConnection.url");
                String s7 = uRL6.getProtocol();
                this.logging.append(s7);
                this.logging.append("://");
                URL uRL7 = httpURLConnection0.getURL();
                A.checkNotNullExpressionValue(uRL7, "httpURLConnection.url");
                String s8 = uRL7.getHost();
                this.logging.append(s8);
                URL uRL8 = httpURLConnection0.getURL();
                A.checkNotNullExpressionValue(uRL8, "httpURLConnection.url");
                String s9 = uRL8.getPath();
                this.logging.append(s9);
                this.logging.append("[:split:]");
            }
            URL uRL9 = httpURLConnection0.getURL();
            A.checkNotNullExpressionValue(uRL9, "httpURLConnection.url");
            String s10 = uRL9.getQuery();
            if(s10 != null && s10.length() != 0) {
                this.logging.append("\n");
                this.logging.append("/* QUERY */\n");
                for(Object object0: T.split$default(s10, new char[]{'&'}, false, 0, 6, null)) {
                    List list0 = T.split$default(((String)object0), new char[]{'='}, false, 0, 6, null);
                    String s11 = URLDecoder.decode(((String)list0.get(0)), "UTF-8");
                    if(!A.areEqual(s11, "fields")) {
                        this.logging.append("key: ");
                        this.logging.append(s11);
                        if(list0.size() > 1) {
                            String s12 = URLDecoder.decode(((String)list0.get(1)), "UTF-8");
                            this.logging.append(", value: ");
                            if(s12.length() > 50) {
                                A.checkNotNullExpressionValue(s12, "value");
                                String s13 = s12.substring(0, 50);
                                A.checkNotNullExpressionValue(s13, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                this.logging.append(s13);
                                this.logging.append("...");
                            }
                            else {
                                this.logging.append(s12);
                            }
                        }
                        this.logging.append("\n");
                    }
                }
            }
            if(!this.headers.isEmpty()) {
                this.logging.append("\n");
                this.logging.append("/* REQUEST HEADER */\n");
                for(Object object1: this.headers.entrySet()) {
                    String s14 = (String)((Map.Entry)object1).getKey();
                    String s15 = (String)((Map.Entry)object1).getValue();
                    z.z(this.logging, "key: ", s14, ", value: ", s15);
                    this.logging.append("\n");
                }
            }
        }
    }

    private final void buildResponse(Response response0) {
        if(ExternalLoggerManager.Companion.hasDebugLogger()) {
            this.logging.append("\n/* RESPONSE HEADER */\n");
            for(Object object0: response0.getHeader().entrySet()) {
                String s = (String)((Map.Entry)object0).getKey();
                String s1 = (String)((Map.Entry)object0).getValue();
                z.z(this.logging, "key: ", s, ", value: ", s1);
                this.logging.append("\n");
            }
            String s2 = (String)this.headers.get("Logger-Type");
            if(s2 == null) {
                s2 = "";
            }
            String s3 = this.logging.toString();
            A.checkNotNullExpressionValue(s3, "logging.toString()");
            com.kakao.tv.player.develop.ExternalLoggerManager.Companion.logging$default(ExternalLoggerManager.Companion, s2, s3, null, 4, null);
        }
    }

    public static final Builder builder(String s) {
        return HttpRequest.Companion.builder(s);
    }

    private final byte[] encodeParameters(Map map0, String s) {
        try {
            StringBuilder stringBuilder0 = new StringBuilder();
            for(Object object0: map0.entrySet()) {
                String s1 = (String)((Map.Entry)object0).getKey();
                String s2 = (String)((Map.Entry)object0).getValue();
                stringBuilder0.append(URLEncoder.encode(s1, s));
                stringBuilder0.append('=');
                stringBuilder0.append(URLEncoder.encode(s2, s));
                stringBuilder0.append('&');
            }
            String s3 = stringBuilder0.toString();
            A.checkNotNullExpressionValue(s3, "encodedParams.toString()");
            Charset charset0 = Charset.forName(s);
            A.checkNotNullExpressionValue(charset0, "Charset.forName(charsetName)");
            if(s3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] arr_b = s3.getBytes(charset0);
            A.checkNotNullExpressionValue(arr_b, "(this as java.lang.String).getBytes(charset)");
            return arr_b;
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
        }
        throw new RuntimeException("Encoding not supported: " + s, unsupportedEncodingException0);
    }

    private final byte[] getBody() {
        if(!this.params.isEmpty()) {
            return this.encodeParameters(this.params, "UTF-8");
        }
        String s = this.bodyString;
        Charset charset0 = Charset.forName("UTF-8");
        A.checkNotNullExpressionValue(charset0, "Charset.forName(charsetName)");
        if(s == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] arr_b = s.getBytes(charset0);
        A.checkNotNullExpressionValue(arr_b, "(this as java.lang.String).getBytes(charset)");
        return arr_b;
    }

    private final String getBodyContentType() [...] // Inlined contents

    public final String getBodyString() {
        return this.bodyString;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public final Map getHeaders() {
        return this.headers;
    }

    public final String getMethod() {
        return this.method;
    }

    public static void getMethod$annotations() {
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean isXml() {
        Map map0 = this.headers;
        if(!map0.isEmpty()) {
            for(Object object0: map0.entrySet()) {
                if(A.areEqual(((String)((Map.Entry)object0).getKey()), "Accept") && A.areEqual(((String)((Map.Entry)object0).getValue()), "application/xml")) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    private final HttpURLConnection openConnections(URL uRL0) {
        URLConnection uRLConnection0 = uRL0.openConnection();
        if(uRLConnection0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }
        ((HttpURLConnection)uRLConnection0).setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        ((HttpURLConnection)uRLConnection0).setConnectTimeout(this.connectTimeout);
        ((HttpURLConnection)uRLConnection0).setReadTimeout(this.readTimeout);
        ((HttpURLConnection)uRLConnection0).setUseCaches(false);
        ((HttpURLConnection)uRLConnection0).setDoInput(true);
        ((HttpURLConnection)uRLConnection0).setDefaultUseCaches(false);
        if(A.areEqual("https", uRL0.getProtocol())) {
            ((HttpsURLConnection)(((HttpURLConnection)uRLConnection0))).setSSLSocketFactory(new TLSSocketFactory());
            ((HttpsURLConnection)(((HttpURLConnection)uRLConnection0))).setHostnameVerifier(HttpRequest.DO_NOT_VERIFY);
        }
        return (HttpURLConnection)uRLConnection0;
    }

    public final Response request() {
        String s;
        HttpURLConnection httpURLConnection0 = this.openConnections(new URL(this.url));
        this.addHeader("User-Agent", UserAgent.INSTANCE.getData());
        Locale locale0 = Locale.getDefault();
        A.checkNotNullExpressionValue(locale0, "currentLocale");
        if(LocaleUtilsKt.isSupportedLanguage(locale0)) {
            s = LocaleUtilsKt.getBcp47Language(locale0);
        }
        else {
            Locale locale1 = Locale.US;
            A.checkNotNullExpressionValue(locale1, "Locale.US");
            s = LocaleUtilsKt.getBcp47Language(locale1);
        }
        this.addHeader("Accept-Language", s);
        this.addHeader("accept-encoding", "gzip");
        for(Object object0: this.headers.entrySet()) {
            httpURLConnection0.addRequestProperty(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue()));
        }
        this.setConnectionParametersForRequest(httpURLConnection0);
        this.buildRequest(httpURLConnection0);
        httpURLConnection0.connect();
        Response response0 = Response.Companion.createResponse(this, httpURLConnection0);
        this.buildResponse(response0);
        return response0;
    }

    public final void setBodyString(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.bodyString = s;
    }

    public final void setConnectTimeout(int v) {
        this.connectTimeout = v;
    }

    private final void setConnectionParametersForRequest(HttpURLConnection httpURLConnection0) {
        httpURLConnection0.setRequestMethod(this.method);
        switch(this.method) {
            case "PATCH": 
            case "POST": 
            case "PUT": {
                this.addBody(httpURLConnection0);
            }
        }
    }

    public final void setMethod(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.method = s;
    }

    public final void setReadTimeout(int v) {
        this.readTimeout = v;
    }

    public final void setTag(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.tag = s;
    }

    public final void setUrl(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.url = s;
    }
}

