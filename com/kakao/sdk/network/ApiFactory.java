package com.kakao.sdk.network;

import com.kakao.sdk.common.util.KakaoJson;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import me.d;
import okhttp3.r0;
import qe.a;
import retrofit2.f0;
import retrofit2.g0;
import retrofit2.i;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\u000B\u0010\fR\u001B\u0010\u0012\u001A\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\u0010\u0010\u0011R\u001B\u0010\u0017\u001A\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000F\u001A\u0004\b\u0015\u0010\u0016R\u001B\u0010\u001C\u001A\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000F\u001A\u0004\b\u001A\u0010\u001BR\u001B\u0010 \u001A\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001D\u0010\u000F\u001A\u0004\b\u001E\u0010\u001FR\u001B\u0010#\u001A\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u000F\u001A\u0004\b\"\u0010\u001F¨\u0006$"}, d2 = {"Lcom/kakao/sdk/network/ApiFactory;", "", "<init>", "()V", "", "url", "Lokhttp3/r0;", "clientBuilder", "Lretrofit2/i;", "factory", "Lretrofit2/g0;", "withClientAndAdapter", "(Ljava/lang/String;Lokhttp3/r0;Lretrofit2/i;)Lretrofit2/g0;", "Lcom/kakao/sdk/network/KakaoAgentInterceptor;", "kakaoAgentInterceptor$delegate", "Lkotlin/l;", "getKakaoAgentInterceptor", "()Lcom/kakao/sdk/network/KakaoAgentInterceptor;", "kakaoAgentInterceptor", "Lcom/kakao/sdk/network/AppKeyInterceptor;", "appKeyInterceptor$delegate", "getAppKeyInterceptor", "()Lcom/kakao/sdk/network/AppKeyInterceptor;", "appKeyInterceptor", "Lme/d;", "loggingInterceptor$delegate", "getLoggingInterceptor", "()Lme/d;", "loggingInterceptor", "kapi$delegate", "getKapi", "()Lretrofit2/g0;", "kapi", "kapiNoLog$delegate", "getKapiNoLog", "kapiNoLog", "network_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ApiFactory {
    public static final ApiFactory INSTANCE;
    private static final l appKeyInterceptor$delegate;
    private static final l kakaoAgentInterceptor$delegate;
    private static final l kapi$delegate;
    private static final l kapiNoLog$delegate;
    private static final l loggingInterceptor$delegate;

    static {
        ApiFactory.INSTANCE = new ApiFactory();
        ApiFactory.kakaoAgentInterceptor$delegate = n.lazy(ApiFactory.kakaoAgentInterceptor.2.INSTANCE);
        ApiFactory.appKeyInterceptor$delegate = n.lazy(ApiFactory.appKeyInterceptor.2.INSTANCE);
        ApiFactory.loggingInterceptor$delegate = n.lazy(ApiFactory.loggingInterceptor.2.INSTANCE);
        ApiFactory.kapi$delegate = n.lazy(ApiFactory.kapi.2.INSTANCE);
        ApiFactory.kapiNoLog$delegate = n.lazy(ApiFactory.kapiNoLog.2.INSTANCE);
    }

    private ApiFactory() {
        super();
    }

    public final AppKeyInterceptor getAppKeyInterceptor() {
        return (AppKeyInterceptor)ApiFactory.appKeyInterceptor$delegate.getValue();
    }

    public final KakaoAgentInterceptor getKakaoAgentInterceptor() {
        return (KakaoAgentInterceptor)ApiFactory.kakaoAgentInterceptor$delegate.getValue();
    }

    public final g0 getKapi() {
        return (g0)ApiFactory.kapi$delegate.getValue();
    }

    public final g0 getKapiNoLog() {
        return (g0)ApiFactory.kapiNoLog$delegate.getValue();
    }

    public final d getLoggingInterceptor() {
        return (d)ApiFactory.loggingInterceptor$delegate.getValue();
    }

    public final g0 withClientAndAdapter(String s, r0 r00, i i0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(r00, "clientBuilder");
        f0 f00 = new f0().baseUrl(s).addConverterFactory(new KakaoRetrofitConverterFactory()).addConverterFactory(a.create(KakaoJson.INSTANCE.getBase())).client(r00.build());
        if(i0 != null) {
            f00.addCallAdapterFactory(i0);
        }
        g0 g00 = f00.build();
        A.checkNotNullExpressionValue(g00, "builder.build()");
        return g00;
    }

    public static g0 withClientAndAdapter$default(ApiFactory apiFactory0, String s, r0 r00, i i0, int v, Object object0) {
        if((v & 4) != 0) {
            i0 = null;
        }
        return apiFactory0.withClientAndAdapter(s, r00, i0);
    }
}

