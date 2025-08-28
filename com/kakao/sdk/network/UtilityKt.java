package com.kakao.sdk.network;

import U7.p;
import ce.i;
import com.kakao.sdk.common.model.ApiError;
import com.kakao.sdk.common.model.ApiErrorCause;
import com.kakao.sdk.common.model.ApiErrorResponse;
import com.kakao.sdk.common.util.KakaoJson;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import okhttp3.C0;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.e0;
import okhttp3.j0;
import okhttp3.w0;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A;\u0010\u0007\u001A\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u001A\u0010\u0006\u001A\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00040\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001A9\u0010\u000B\u001A\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0018\u0010\n\u001A\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000B\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"Lokhttp3/e0;", "Lokhttp3/w0;", "request", "Lkotlin/Function2;", "Lokhttp3/D0;", "", "bodyHandler", "proceedBodyString", "(Lokhttp3/e0;Lokhttp3/w0;LU7/p;)Lokhttp3/D0;", "Lcom/kakao/sdk/common/model/ApiError;", "errorHandler", "proceedApiError", "network_release"}, k = 2, mv = {1, 6, 0}, xi = 0x30)
public final class UtilityKt {
    public static final D0 proceedApiError(e0 e00, w0 w00, p p0) {
        H0 h01;
        A.checkNotNullParameter(e00, "<this>");
        A.checkNotNullParameter(w00, "request");
        A.checkNotNullParameter(p0, "errorHandler");
        D0 d00 = ((i)e00).proceed(w00);
        H0 h00 = d00.body();
        ApiErrorCause apiErrorCause0 = null;
        String s = h00 == null ? null : h00.string();
        C0 c00 = d00.newBuilder();
        if(s == null) {
            h01 = null;
        }
        else {
            j0 j00 = h00.contentType();
            h01 = H0.Companion.create(s, j00);
        }
        D0 d01 = c00.body(h01).build();
        if(s != null) {
            j0 j01 = h00.contentType();
            H0.Companion.create(s, j01);
        }
        if(!d01.isSuccessful()) {
            ApiErrorResponse apiErrorResponse0 = s == null ? null : ((ApiErrorResponse)KakaoJson.INSTANCE.fromJson(s, ApiErrorResponse.class));
            if(apiErrorResponse0 != null) {
                apiErrorCause0 = (ApiErrorCause)KakaoJson.INSTANCE.fromJson(String.valueOf(apiErrorResponse0.getCode()), ApiErrorCause.class);
            }
            return apiErrorCause0 == null ? d01 : ((D0)p0.invoke(d01, new ApiError(d01.code(), apiErrorCause0, apiErrorResponse0)));
        }
        return d01;
    }

    public static final D0 proceedBodyString(e0 e00, w0 w00, p p0) {
        A.checkNotNullParameter(e00, "<this>");
        A.checkNotNullParameter(w00, "request");
        A.checkNotNullParameter(p0, "bodyHandler");
        D0 d00 = ((i)e00).proceed(w00);
        H0 h00 = d00.body();
        H0 h01 = null;
        String s = h00 == null ? null : h00.string();
        C0 c00 = d00.newBuilder();
        if(s != null) {
            j0 j00 = h00.contentType();
            h01 = H0.Companion.create(s, j00);
        }
        D0 d01 = c00.body(h01).build();
        if(s != null) {
            j0 j01 = h00.contentType();
            H0.Companion.create(s, j01);
        }
        return (D0)p0.invoke(d01, s);
    }
}

