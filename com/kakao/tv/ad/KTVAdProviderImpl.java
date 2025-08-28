package com.kakao.tv.ad;

import U7.l;
import com.kakao.tv.ad.exception.KTVAdException;
import com.kakao.tv.ad.exception.KTVAdNetworkException;
import com.kakao.tv.ad.exception.KTVAdUnknownException;
import com.kakao.tv.ad.http.AdResponse;
import com.kakao.tv.ad.http.HttpClient.Callback;
import com.kakao.tv.ad.http.HttpClient.EmptyCallback;
import com.kakao.tv.ad.http.HttpClient;
import com.kakao.tv.ad.http.HttpParameter;
import com.kakao.tv.ad.model.VMapModel;
import com.kakao.tv.ad.model.VastModel;
import com.kakao.tv.ad.parser.VASTXmlParser;
import com.kakao.tv.ad.parser.VMapParser;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J[\u0010\u0011\u001A\u00020\r2\u0006\u0010\u0007\u001A\u00020\u00062\u0012\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\n\u001A\u00020\u00062\u0012\u0010\u000E\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000B2\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\r0\u000BH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JG\u0010\u0016\u001A\u00020\r2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0014\u001A\u00020\u00132\u0012\u0010\u000E\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u000B2\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\r0\u000BH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001F\u0010\u0019\u001A\u00020\r2\u0006\u0010\u0018\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001AR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001B¨\u0006\u001C"}, d2 = {"Lcom/kakao/tv/ad/KTVAdProviderImpl;", "Lcom/kakao/tv/ad/KTVAdProvider;", "Lcom/kakao/tv/ad/http/HttpClient;", "httpClient", "<init>", "(Lcom/kakao/tv/ad/http/HttpClient;)V", "", "url", "", "header", "body", "Lkotlin/Function1;", "Lcom/kakao/tv/ad/model/VMapModel;", "Lkotlin/L;", "onSuccess", "Lcom/kakao/tv/ad/exception/KTVAdException;", "onFail", "loadVmap", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;LU7/l;LU7/l;)V", "Lcom/kakao/tv/ad/http/HttpParameter;", "param", "Lcom/kakao/tv/ad/model/VastModel;", "loadVast", "(Ljava/lang/String;Lcom/kakao/tv/ad/http/HttpParameter;LU7/l;LU7/l;)V", "prefix", "sendTracking", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kakao/tv/ad/http/HttpClient;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class KTVAdProviderImpl implements KTVAdProvider {
    private final HttpClient httpClient;

    public KTVAdProviderImpl(HttpClient httpClient0) {
        A.checkNotNullParameter(httpClient0, "httpClient");
        super();
        this.httpClient = httpClient0;
    }

    @Override  // com.kakao.tv.ad.KTVAdProvider
    public void loadVast(String s, HttpParameter httpParameter0, l l0, l l1) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(httpParameter0, "param");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        com.kakao.tv.ad.KTVAdProviderImpl.loadVast.1 kTVAdProviderImpl$loadVast$10 = new Callback(l0) {
            final l $onFail;
            final l $onSuccess;

            {
                this.$onFail = l0;
                this.$onSuccess = l1;
                super();
            }

            @Override  // com.kakao.tv.ad.http.HttpClient$Callback
            public void onError(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "throwable");
                KTVAdNetworkException kTVAdNetworkException0 = new KTVAdNetworkException(throwable0);
                this.$onFail.invoke(kTVAdNetworkException0);
            }

            @Override  // com.kakao.tv.ad.http.HttpClient$Callback
            public void onResponse(AdResponse adResponse0) {
                A.checkNotNullParameter(adResponse0, "response");
                try {
                    VastModel vastModel0 = new VASTXmlParser(adResponse0.getBodyString()).parse();
                    this.$onSuccess.invoke(vastModel0);
                }
                catch(KTVAdException kTVAdException0) {
                    this.$onFail.invoke(kTVAdException0);
                }
                catch(Exception exception0) {
                    KTVAdUnknownException kTVAdUnknownException0 = new KTVAdUnknownException(exception0);
                    this.$onFail.invoke(kTVAdUnknownException0);
                }
            }
        };
        this.httpClient.get(s, httpParameter0, kTVAdProviderImpl$loadVast$10);
    }

    @Override  // com.kakao.tv.ad.KTVAdProvider
    public void loadVmap(String s, Map map0, String s1, l l0, l l1) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(map0, "header");
        A.checkNotNullParameter(s1, "body");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFail");
        HttpParameter httpParameter0 = HttpParameter.Companion.builder().headers(map0).build();
        com.kakao.tv.ad.KTVAdProviderImpl.loadVmap.1 kTVAdProviderImpl$loadVmap$10 = new Callback(l0) {
            final l $onFail;
            final l $onSuccess;

            {
                this.$onFail = l0;
                this.$onSuccess = l1;
                super();
            }

            @Override  // com.kakao.tv.ad.http.HttpClient$Callback
            public void onError(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "throwable");
                KTVAdNetworkException kTVAdNetworkException0 = new KTVAdNetworkException(throwable0);
                this.$onFail.invoke(kTVAdNetworkException0);
            }

            @Override  // com.kakao.tv.ad.http.HttpClient$Callback
            public void onResponse(AdResponse adResponse0) {
                A.checkNotNullParameter(adResponse0, "response");
                try {
                    VMapModel vMapModel0 = new VMapParser(adResponse0.getBodyString()).parse();
                    this.$onSuccess.invoke(vMapModel0);
                }
                catch(KTVAdException kTVAdException0) {
                    this.$onFail.invoke(kTVAdException0);
                }
                catch(Exception exception0) {
                    KTVAdUnknownException kTVAdUnknownException0 = new KTVAdUnknownException(exception0);
                    this.$onFail.invoke(kTVAdUnknownException0);
                }
            }
        };
        this.httpClient.post(s, httpParameter0, s1, kTVAdProviderImpl$loadVmap$10);
    }

    @Override  // com.kakao.tv.ad.KTVAdProvider
    public void sendTracking(String s, String s1) {
        A.checkNotNullParameter(s, "prefix");
        A.checkNotNullParameter(s1, "url");
        HashMap hashMap0 = new HashMap();
        hashMap0.put("Logger-Type", "kakaotv/ad");
        hashMap0.put("Logger-Prefix", s);
        HttpParameter httpParameter0 = HttpParameter.Companion.builder().headers(hashMap0).build();
        this.httpClient.get(s1, httpParameter0, EmptyCallback.INSTANCE);
    }
}

