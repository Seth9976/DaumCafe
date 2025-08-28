package com.kakao.tv.common.model.katz;

import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0003HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzPit;", "", "url", "", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KatzPit {
    private String url;

    public KatzPit(String s) {
        A.checkNotNullParameter(s, "url");
        super();
        this.url = s;
    }

    public final String component1() {
        return this.url;
    }

    public final KatzPit copy(String s) {
        A.checkNotNullParameter(s, "url");
        return new KatzPit(s);
    }

    public static KatzPit copy$default(KatzPit katzPit0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = katzPit0.url;
        }
        return katzPit0.copy(s);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof KatzPit && A.areEqual(this.url, ((KatzPit)object0).url);
    }

    public final String getUrl() {
        return this.url;
    }

    @Override
    public int hashCode() {
        return this.url == null ? 0 : this.url.hashCode();
    }

    public final void setUrl(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.url = s;
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("KatzPit(url="), this.url, ")");
    }
}

