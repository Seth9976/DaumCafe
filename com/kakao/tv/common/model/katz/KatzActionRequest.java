package com.kakao.tv.common.model.katz;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzActionRequest;", "", "url", "", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KatzActionRequest {
    private final String url;

    public KatzActionRequest() {
        this(null, 1, null);
    }

    public KatzActionRequest(String s) {
        A.checkNotNullParameter(s, "url");
        super();
        this.url = s;
    }

    public KatzActionRequest(String s, int v, s s1) {
        if((v & 1) != 0) {
            s = "";
        }
        this(s);
    }

    public final String getUrl() {
        return this.url;
    }
}

