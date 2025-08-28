package com.kakao.tv.ad.http;

import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0002\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0004¢\u0006\u0002\u0010\bJ\u0015\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0004HÆ\u0003J3\u0010\u0012\u001A\u00020\u00002\u0014\b\u0002\u0010\u0002\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0004HÖ\u0001R\u0011\u0010\u0007\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u001D\u0010\u0002\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u0018"}, d2 = {"Lcom/kakao/tv/ad/http/AdResponse;", "", "headers", "", "", "statusCode", "", "bodyString", "(Ljava/util/Map;ILjava/lang/String;)V", "getBodyString", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "getStatusCode", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class AdResponse {
    private final String bodyString;
    private final Map headers;
    private final int statusCode;

    public AdResponse(Map map0, int v, String s) {
        A.checkNotNullParameter(map0, "headers");
        A.checkNotNullParameter(s, "bodyString");
        super();
        this.headers = map0;
        this.statusCode = v;
        this.bodyString = s;
    }

    public final Map component1() {
        return this.headers;
    }

    public final int component2() {
        return this.statusCode;
    }

    public final String component3() {
        return this.bodyString;
    }

    public final AdResponse copy(Map map0, int v, String s) {
        A.checkNotNullParameter(map0, "headers");
        A.checkNotNullParameter(s, "bodyString");
        return new AdResponse(map0, v, s);
    }

    public static AdResponse copy$default(AdResponse adResponse0, Map map0, int v, String s, int v1, Object object0) {
        if((v1 & 1) != 0) {
            map0 = adResponse0.headers;
        }
        if((v1 & 2) != 0) {
            v = adResponse0.statusCode;
        }
        if((v1 & 4) != 0) {
            s = adResponse0.bodyString;
        }
        return adResponse0.copy(map0, v, s);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof AdResponse && A.areEqual(this.headers, ((AdResponse)object0).headers) && this.statusCode == ((AdResponse)object0).statusCode && A.areEqual(this.bodyString, ((AdResponse)object0).bodyString);
    }

    public final String getBodyString() {
        return this.bodyString;
    }

    public final Map getHeaders() {
        return this.headers;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.c(this.statusCode, (this.headers == null ? 0 : this.headers.hashCode()) * 0x1F, 0x1F);
        String s = this.bodyString;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AdResponse(headers=");
        stringBuilder0.append(this.headers);
        stringBuilder0.append(", statusCode=");
        stringBuilder0.append(this.statusCode);
        stringBuilder0.append(", bodyString=");
        return j0.r(stringBuilder0, this.bodyString, ")");
    }
}

