package com.kakao.tv.common.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\f\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J)\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/common/model/DrmInfo;", "", "token", "", "licenseUrl", "provider", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLicenseUrl", "()Ljava/lang/String;", "getProvider", "getToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class DrmInfo {
    private final String licenseUrl;
    private final String provider;
    private final String token;

    public DrmInfo(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "token");
        A.checkNotNullParameter(s2, "provider");
        super();
        this.token = s;
        this.licenseUrl = s1;
        this.provider = s2;
    }

    public DrmInfo(String s, String s1, String s2, int v, s s3) {
        if((v & 4) != 0) {
            s2 = "kakaotv";
        }
        this(s, s1, s2);
    }

    public final String component1() {
        return this.token;
    }

    public final String component2() {
        return this.licenseUrl;
    }

    public final String component3() {
        return this.provider;
    }

    public final DrmInfo copy(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "token");
        A.checkNotNullParameter(s2, "provider");
        return new DrmInfo(s, s1, s2);
    }

    public static DrmInfo copy$default(DrmInfo drmInfo0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = drmInfo0.token;
        }
        if((v & 2) != 0) {
            s1 = drmInfo0.licenseUrl;
        }
        if((v & 4) != 0) {
            s2 = drmInfo0.provider;
        }
        return drmInfo0.copy(s, s1, s2);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof DrmInfo && A.areEqual(this.token, ((DrmInfo)object0).token) && A.areEqual(this.licenseUrl, ((DrmInfo)object0).licenseUrl) && A.areEqual(this.provider, ((DrmInfo)object0).provider);
    }

    public final String getLicenseUrl() {
        return this.licenseUrl;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getToken() {
        return this.token;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.token == null ? 0 : this.token.hashCode();
        int v2 = this.licenseUrl == null ? 0 : this.licenseUrl.hashCode();
        String s = this.provider;
        if(s != null) {
            v = s.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("DrmInfo(token=");
        stringBuilder0.append(this.token);
        stringBuilder0.append(", licenseUrl=");
        stringBuilder0.append(this.licenseUrl);
        stringBuilder0.append(", provider=");
        return j0.r(stringBuilder0, this.provider, ")");
    }
}

