package com.kakao.tv.ad.http;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0002\u000E\u000FJ\'\u0010\t\u001A\u00020\b2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ/\u0010\f\u001A\u00020\b2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\u00022\u0006\u0010\u0007\u001A\u00020\u0006H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/kakao/tv/ad/http/HttpClient;", "", "", "url", "Lcom/kakao/tv/ad/http/HttpParameter;", "param", "Lcom/kakao/tv/ad/http/HttpClient$Callback;", "callback", "Lkotlin/L;", "get", "(Ljava/lang/String;Lcom/kakao/tv/ad/http/HttpParameter;Lcom/kakao/tv/ad/http/HttpClient$Callback;)V", "body", "post", "(Ljava/lang/String;Lcom/kakao/tv/ad/http/HttpParameter;Ljava/lang/String;Lcom/kakao/tv/ad/http/HttpClient$Callback;)V", "Callback", "EmptyCallback", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public interface HttpClient {
    @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001A\u00020\u00042\u0006\u0010\b\u001A\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/ad/http/HttpClient$Callback;", "", "", "throwable", "Lkotlin/L;", "onError", "(Ljava/lang/Throwable;)V", "Lcom/kakao/tv/ad/http/AdResponse;", "response", "onResponse", "(Lcom/kakao/tv/ad/http/AdResponse;)V", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public interface Callback {
        void onError(Throwable arg1);

        void onResponse(AdResponse arg1);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000B\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\tH\u0016¢\u0006\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/tv/ad/http/HttpClient$EmptyCallback;", "Lcom/kakao/tv/ad/http/HttpClient$Callback;", "<init>", "()V", "", "throwable", "Lkotlin/L;", "onError", "(Ljava/lang/Throwable;)V", "Lcom/kakao/tv/ad/http/AdResponse;", "response", "onResponse", "(Lcom/kakao/tv/ad/http/AdResponse;)V", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class EmptyCallback implements Callback {
        public static final EmptyCallback INSTANCE;

        static {
            EmptyCallback.INSTANCE = new EmptyCallback();
        }

        private EmptyCallback() {
            super();
        }

        @Override  // com.kakao.tv.ad.http.HttpClient$Callback
        public void onError(Throwable throwable0) {
            A.checkNotNullParameter(throwable0, "throwable");
        }

        @Override  // com.kakao.tv.ad.http.HttpClient$Callback
        public void onResponse(AdResponse adResponse0) {
            A.checkNotNullParameter(adResponse0, "response");
        }
    }

    void get(String arg1, HttpParameter arg2, Callback arg3);

    void post(String arg1, HttpParameter arg2, String arg3, Callback arg4);
}

