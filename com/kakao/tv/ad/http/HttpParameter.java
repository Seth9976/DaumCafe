package com.kakao.tv.ad.http;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00172\u00020\u0001:\u0002\u0016\u0017B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001A\u0010\u0005\u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR6\u0010\u000B\u001A\u001E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fj\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`\u000EX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001A\u0010\u0013\u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/kakao/tv/ad/http/HttpParameter;", "", "builder", "Lcom/kakao/tv/ad/http/HttpParameter$Builder;", "(Lcom/kakao/tv/ad/http/HttpParameter$Builder;)V", "connectTimeout", "", "getConnectTimeout", "()I", "setConnectTimeout", "(I)V", "headers", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getHeaders", "()Ljava/util/HashMap;", "setHeaders", "(Ljava/util/HashMap;)V", "readTimeout", "getReadTimeout", "setReadTimeout", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class HttpParameter {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0014\u001A\u00020\u0015J\u000E\u0010\u0003\u001A\u00020\u00002\u0006\u0010\u0016\u001A\u00020\u0004J\u001A\u0010\t\u001A\u00020\u00002\u0012\u0010\u0016\u001A\u000E\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u000B0\u0017J\u000E\u0010\u0011\u001A\u00020\u00002\u0006\u0010\u0016\u001A\u00020\u0004R\u001A\u0010\u0003\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR6\u0010\t\u001A\u001E\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u000B0\nj\u000E\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u000B`\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001A\u0010\u0011\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\u0006\"\u0004\b\u0013\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/kakao/tv/ad/http/HttpParameter$Builder;", "", "()V", "connectTimeout", "", "getConnectTimeout", "()I", "setConnectTimeout", "(I)V", "headers", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getHeaders", "()Ljava/util/HashMap;", "setHeaders", "(Ljava/util/HashMap;)V", "readTimeout", "getReadTimeout", "setReadTimeout", "build", "Lcom/kakao/tv/ad/http/HttpParameter;", "value", "", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private int connectTimeout;
        private HashMap headers;
        private int readTimeout;

        public Builder() {
            super();
            this.readTimeout = 5000;
            this.connectTimeout = 5000;
            this.headers = new HashMap();
        }

        public final HttpParameter build() {
            return new HttpParameter(this);
        }

        public final Builder connectTimeout(int v) {
            this.connectTimeout = v;
            return this;
        }

        public final int getConnectTimeout() {
            return this.connectTimeout;
        }

        public final HashMap getHeaders() {
            return this.headers;
        }

        public final int getReadTimeout() {
            return this.readTimeout;
        }

        public final Builder headers(Map map0) {
            A.checkNotNullParameter(map0, "value");
            this.headers.clear();
            this.headers.putAll(map0);
            return this;
        }

        public final Builder readTimeout(int v) {
            this.readTimeout = v;
            return this;
        }

        public final void setConnectTimeout(int v) {
            this.connectTimeout = v;
        }

        public final void setHeaders(HashMap hashMap0) {
            A.checkNotNullParameter(hashMap0, "<set-?>");
            this.headers = hashMap0;
        }

        public final void setReadTimeout(int v) {
            this.readTimeout = v;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/http/HttpParameter$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/http/HttpParameter$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Builder builder() {
            return new Builder();
        }
    }

    public static final Companion Companion;
    private int connectTimeout;
    private HashMap headers;
    private int readTimeout;

    static {
        HttpParameter.Companion = new Companion(null);
    }

    public HttpParameter(Builder httpParameter$Builder0) {
        A.checkNotNullParameter(httpParameter$Builder0, "builder");
        super();
        this.connectTimeout = httpParameter$Builder0.getConnectTimeout();
        this.readTimeout = httpParameter$Builder0.getReadTimeout();
        this.headers = httpParameter$Builder0.getHeaders();
    }

    public static final Builder builder() {
        return HttpParameter.Companion.builder();
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public final HashMap getHeaders() {
        return this.headers;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    public final void setConnectTimeout(int v) {
        this.connectTimeout = v;
    }

    public final void setHeaders(HashMap hashMap0) {
        A.checkNotNullParameter(hashMap0, "<set-?>");
        this.headers = hashMap0;
    }

    public final void setReadTimeout(int v) {
        this.readTimeout = v;
    }
}

