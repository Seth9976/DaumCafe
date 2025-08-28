package com.kakao.tv.player.models.klimt;

import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import com.kakao.tv.common.model.AdditionalInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000B\u0010\u000F\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u0010\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u0011\u001A\u0004\u0018\u00010\u0006HÆ\u0003J\u000B\u0010\u0012\u001A\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0013\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\f¨\u0006\u001A"}, d2 = {"Lcom/kakao/tv/player/models/klimt/ErrorResult;", "", "code", "", "message", "additionalInfo", "Lcom/kakao/tv/common/model/AdditionalInfo;", "reference", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/AdditionalInfo;Ljava/lang/String;)V", "getAdditionalInfo", "()Lcom/kakao/tv/common/model/AdditionalInfo;", "getCode", "()Ljava/lang/String;", "getMessage", "getReference", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ErrorResult {
    private final AdditionalInfo additionalInfo;
    private final String code;
    private final String message;
    private final String reference;

    public ErrorResult() {
        this(null, null, null, null, 15, null);
    }

    public ErrorResult(String s, String s1, AdditionalInfo additionalInfo0, String s2) {
        super();
        this.code = s;
        this.message = s1;
        this.additionalInfo = additionalInfo0;
        this.reference = s2;
    }

    public ErrorResult(String s, String s1, AdditionalInfo additionalInfo0, String s2, int v, s s3) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            additionalInfo0 = null;
        }
        if((v & 8) != 0) {
            s2 = null;
        }
        this(s, s1, additionalInfo0, s2);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final AdditionalInfo component3() {
        return this.additionalInfo;
    }

    public final String component4() {
        return this.reference;
    }

    public final ErrorResult copy(String s, String s1, AdditionalInfo additionalInfo0, String s2) {
        return new ErrorResult(s, s1, additionalInfo0, s2);
    }

    public static ErrorResult copy$default(ErrorResult errorResult0, String s, String s1, AdditionalInfo additionalInfo0, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = errorResult0.code;
        }
        if((v & 2) != 0) {
            s1 = errorResult0.message;
        }
        if((v & 4) != 0) {
            additionalInfo0 = errorResult0.additionalInfo;
        }
        if((v & 8) != 0) {
            s2 = errorResult0.reference;
        }
        return errorResult0.copy(s, s1, additionalInfo0, s2);
    }

    // 去混淆评级： 中等(50)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof ErrorResult && A.areEqual(this.code, ((ErrorResult)object0).code) && A.areEqual(this.message, ((ErrorResult)object0).message) && A.areEqual(this.additionalInfo, ((ErrorResult)object0).additionalInfo) && A.areEqual(this.reference, ((ErrorResult)object0).reference);
    }

    public final AdditionalInfo getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getReference() {
        return this.reference;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.code == null ? 0 : this.code.hashCode();
        int v2 = this.message == null ? 0 : this.message.hashCode();
        int v3 = this.additionalInfo == null ? 0 : this.additionalInfo.hashCode();
        String s = this.reference;
        if(s != null) {
            v = s.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ErrorResult(code=");
        stringBuilder0.append(this.code);
        stringBuilder0.append(", message=");
        stringBuilder0.append(this.message);
        stringBuilder0.append(", additionalInfo=");
        stringBuilder0.append(this.additionalInfo);
        stringBuilder0.append(", reference=");
        return j0.r(stringBuilder0, this.reference, ")");
    }
}

