package com.kakao.adfit.ads;

import com.kakao.adfit.a.n;
import com.kakao.adfit.common.volley.VolleyError;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0007\u001A\u00020\u0002\u0012\u0006\u0010\u0015\u001A\u00020\u0014\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001A\u0004\b\u0005\u0010\u0006R\u0019\u0010\r\u001A\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u000B\u0010\fR\u0017\u0010\u0013\u001A\u00020\u000E8\u0006¢\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/kakao/adfit/ads/AdParseError;", "Lcom/kakao/adfit/common/volley/VolleyError;", "Lcom/kakao/adfit/ads/AdError;", "c", "Lcom/kakao/adfit/ads/AdError;", "getError", "()Lcom/kakao/adfit/ads/AdError;", "error", "Lcom/kakao/adfit/a/n;", "d", "Lcom/kakao/adfit/a/n;", "b", "()Lcom/kakao/adfit/a/n;", "options", "", "e", "I", "a", "()I", "errorCode", "", "message", "<init>", "(Lcom/kakao/adfit/ads/AdError;Ljava/lang/String;Lcom/kakao/adfit/a/n;)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class AdParseError extends VolleyError {
    private final AdError c;
    private final n d;
    private final int e;

    public AdParseError(AdError adError0, String s, n n0) {
        A.checkNotNullParameter(adError0, "error");
        A.checkNotNullParameter(s, "message");
        super(s);
        this.c = adError0;
        this.d = n0;
        this.e = adError0.getErrorCode();
    }

    public AdParseError(AdError adError0, String s, n n0, int v, s s1) {
        if((v & 4) != 0) {
            n0 = null;
        }
        this(adError0, s, n0);
    }

    public final int a() {
        return this.e;
    }

    public final n b() {
        return this.d;
    }
}

