package com.kakao.tv.common.model;

import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000B\u0010\u0007\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001A\u00020\rHÖ\u0001J\t\u0010\u000E\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/common/model/AdditionalInfo;", "", "url", "", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class AdditionalInfo {
    private final String url;

    public AdditionalInfo() {
        this(null, 1, null);
    }

    public AdditionalInfo(String s) {
        super();
        this.url = s;
    }

    public AdditionalInfo(String s, int v, s s1) {
        if((v & 1) != 0) {
            s = null;
        }
        this(s);
    }

    public final String component1() {
        return this.url;
    }

    public final AdditionalInfo copy(String s) {
        return new AdditionalInfo(s);
    }

    public static AdditionalInfo copy$default(AdditionalInfo additionalInfo0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = additionalInfo0.url;
        }
        return additionalInfo0.copy(s);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof AdditionalInfo && A.areEqual(this.url, ((AdditionalInfo)object0).url);
    }

    public final String getUrl() {
        return this.url;
    }

    @Override
    public int hashCode() {
        return this.url == null ? 0 : this.url.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("AdditionalInfo(url="), this.url, ")");
    }
}

