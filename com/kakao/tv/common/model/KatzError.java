package com.kakao.tv.common.model;

import androidx.annotation.Keep;
import com.google.common.base.z;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001A\u00020\n¢\u0006\u0002\u0010\u000BJ\u000B\u0010\u0019\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u001B\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u001C\u001A\u0004\u0018\u00010\u0007HÆ\u0003J\u000B\u0010\u001D\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001E\u001A\u00020\nHÆ\u0003JM\u0010\u001F\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001A\u00020\nHÆ\u0001J\u0013\u0010 \u001A\u00020\n2\b\u0010!\u001A\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001A\u00020$HÖ\u0001J\t\u0010%\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0013\u0010\u0010\u001A\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001A\u0004\b\u0011\u0010\u000FR\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000FR\u0013\u0010\b\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u000FR\u001A\u0010\t\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/kakao/tv/common/model/KatzError;", "Ljava/io/Serializable;", "code", "", "message", "checkUrl", "additionalInfo", "Lcom/kakao/tv/common/model/AdditionalInfo;", "metaUrl", "needCheck", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/AdditionalInfo;Ljava/lang/String;Z)V", "getAdditionalInfo", "()Lcom/kakao/tv/common/model/AdditionalInfo;", "getCheckUrl", "()Ljava/lang/String;", "checkUrlForPlayer", "getCheckUrlForPlayer", "getCode", "getMessage", "getMetaUrl", "getNeedCheck", "()Z", "setNeedCheck", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KatzError implements Serializable {
    private final AdditionalInfo additionalInfo;
    private final String checkUrl;
    private final String code;
    private final String message;
    private final String metaUrl;
    private boolean needCheck;

    public KatzError(String s, String s1, String s2, AdditionalInfo additionalInfo0, String s3, boolean z) {
        A.checkNotNullParameter(s1, "message");
        super();
        this.code = s;
        this.message = s1;
        this.checkUrl = s2;
        this.additionalInfo = additionalInfo0;
        this.metaUrl = s3;
        this.needCheck = z;
    }

    public KatzError(String s, String s1, String s2, AdditionalInfo additionalInfo0, String s3, boolean z, int v, s s4) {
        if((v & 0x20) != 0) {
            z = false;
        }
        this(s, s1, s2, additionalInfo0, s3, z);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final String component3() {
        return this.checkUrl;
    }

    public final AdditionalInfo component4() {
        return this.additionalInfo;
    }

    public final String component5() {
        return this.metaUrl;
    }

    public final boolean component6() {
        return this.needCheck;
    }

    public final KatzError copy(String s, String s1, String s2, AdditionalInfo additionalInfo0, String s3, boolean z) {
        A.checkNotNullParameter(s1, "message");
        return new KatzError(s, s1, s2, additionalInfo0, s3, z);
    }

    public static KatzError copy$default(KatzError katzError0, String s, String s1, String s2, AdditionalInfo additionalInfo0, String s3, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = katzError0.code;
        }
        if((v & 2) != 0) {
            s1 = katzError0.message;
        }
        if((v & 4) != 0) {
            s2 = katzError0.checkUrl;
        }
        if((v & 8) != 0) {
            additionalInfo0 = katzError0.additionalInfo;
        }
        if((v & 16) != 0) {
            s3 = katzError0.metaUrl;
        }
        if((v & 0x20) != 0) {
            z = katzError0.needCheck;
        }
        return katzError0.copy(s, s1, s2, additionalInfo0, s3, z);
    }

    // 去混淆评级： 中等(60)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof KatzError && A.areEqual(this.code, ((KatzError)object0).code) && A.areEqual(this.message, ((KatzError)object0).message) && A.areEqual(this.checkUrl, ((KatzError)object0).checkUrl) && A.areEqual(this.additionalInfo, ((KatzError)object0).additionalInfo) && A.areEqual(this.metaUrl, ((KatzError)object0).metaUrl) && this.needCheck == ((KatzError)object0).needCheck;
    }

    public final AdditionalInfo getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final String getCheckUrl() {
        return this.checkUrl;
    }

    public final String getCheckUrlForPlayer() {
        String s = this.checkUrl;
        if(s == null) {
            return this.additionalInfo == null ? null : this.additionalInfo.getUrl();
        }
        return s;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMetaUrl() {
        return this.metaUrl;
    }

    public final boolean getNeedCheck() {
        return this.needCheck;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.code == null ? 0 : this.code.hashCode();
        int v2 = this.message == null ? 0 : this.message.hashCode();
        int v3 = this.checkUrl == null ? 0 : this.checkUrl.hashCode();
        int v4 = this.additionalInfo == null ? 0 : this.additionalInfo.hashCode();
        String s = this.metaUrl;
        if(s != null) {
            v = s.hashCode();
        }
        int v5 = this.needCheck;
        if(v5) {
            v5 = 1;
        }
        return ((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v) * 0x1F + v5;
    }

    public final void setNeedCheck(boolean z) {
        this.needCheck = z;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("KatzError(code=");
        stringBuilder0.append(this.code);
        stringBuilder0.append(", message=");
        stringBuilder0.append(this.message);
        stringBuilder0.append(", checkUrl=");
        stringBuilder0.append(this.checkUrl);
        stringBuilder0.append(", additionalInfo=");
        stringBuilder0.append(this.additionalInfo);
        stringBuilder0.append(", metaUrl=");
        stringBuilder0.append(this.metaUrl);
        stringBuilder0.append(", needCheck=");
        return z.l(stringBuilder0, this.needCheck, ")");
    }
}

