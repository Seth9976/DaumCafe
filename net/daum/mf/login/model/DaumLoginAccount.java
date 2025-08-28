package net.daum.mf.login.model;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u0014\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u0015\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u0016\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u0017\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000E\u0010\u0018\u001A\u00020\tHÀ\u0003¢\u0006\u0002\b\u0019JM\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001E\u001A\u00020\u001FHÖ\u0001J\t\u0010 \u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\fR\u0014\u0010\b\u001A\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginAccount;", "", "loginId", "", "userId", "daumId", "kakaoAccountId", "kakaoEmailId", "termOfLoginValidity", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getDaumId", "()Ljava/lang/String;", "getKakaoAccountId", "getKakaoEmailId", "getLoginId", "getTermOfLoginValidity$daum_login_sdk_release", "()J", "getUserId", "component1", "component2", "component3", "component4", "component5", "component6", "component6$daum_login_sdk_release", "copy", "equals", "", "other", "hashCode", "", "toString", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginAccount {
    private final String daumId;
    private final String kakaoAccountId;
    private final String kakaoEmailId;
    private final String loginId;
    private final long termOfLoginValidity;
    private final String userId;

    public DaumLoginAccount(String s, String s1, String s2, String s3, String s4, long v) {
        A.checkNotNullParameter(s, "loginId");
        super();
        this.loginId = s;
        this.userId = s1;
        this.daumId = s2;
        this.kakaoAccountId = s3;
        this.kakaoEmailId = s4;
        this.termOfLoginValidity = v;
    }

    public final String component1() {
        return this.loginId;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.daumId;
    }

    public final String component4() {
        return this.kakaoAccountId;
    }

    public final String component5() {
        return this.kakaoEmailId;
    }

    public final long component6$daum_login_sdk_release() {
        return this.termOfLoginValidity;
    }

    public final DaumLoginAccount copy(String s, String s1, String s2, String s3, String s4, long v) {
        A.checkNotNullParameter(s, "loginId");
        return new DaumLoginAccount(s, s1, s2, s3, s4, v);
    }

    public static DaumLoginAccount copy$default(DaumLoginAccount daumLoginAccount0, String s, String s1, String s2, String s3, String s4, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = daumLoginAccount0.loginId;
        }
        if((v1 & 2) != 0) {
            s1 = daumLoginAccount0.userId;
        }
        if((v1 & 4) != 0) {
            s2 = daumLoginAccount0.daumId;
        }
        if((v1 & 8) != 0) {
            s3 = daumLoginAccount0.kakaoAccountId;
        }
        if((v1 & 16) != 0) {
            s4 = daumLoginAccount0.kakaoEmailId;
        }
        if((v1 & 0x20) != 0) {
            v = daumLoginAccount0.termOfLoginValidity;
        }
        return daumLoginAccount0.copy(s, s1, s2, s3, s4, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof DaumLoginAccount)) {
            return false;
        }
        if(!A.areEqual(this.loginId, ((DaumLoginAccount)object0).loginId)) {
            return false;
        }
        if(!A.areEqual(this.userId, ((DaumLoginAccount)object0).userId)) {
            return false;
        }
        if(!A.areEqual(this.daumId, ((DaumLoginAccount)object0).daumId)) {
            return false;
        }
        if(!A.areEqual(this.kakaoAccountId, ((DaumLoginAccount)object0).kakaoAccountId)) {
            return false;
        }
        return A.areEqual(this.kakaoEmailId, ((DaumLoginAccount)object0).kakaoEmailId) ? this.termOfLoginValidity == ((DaumLoginAccount)object0).termOfLoginValidity : false;
    }

    public final String getDaumId() {
        return this.daumId;
    }

    public final String getKakaoAccountId() {
        return this.kakaoAccountId;
    }

    public final String getKakaoEmailId() {
        return this.kakaoEmailId;
    }

    public final String getLoginId() {
        return this.loginId;
    }

    public final long getTermOfLoginValidity$daum_login_sdk_release() {
        return this.termOfLoginValidity;
    }

    public final String getUserId() {
        return this.userId;
    }

    @Override
    public int hashCode() {
        int v = this.loginId.hashCode();
        int v1 = 0;
        int v2 = this.userId == null ? 0 : this.userId.hashCode();
        int v3 = this.daumId == null ? 0 : this.daumId.hashCode();
        int v4 = this.kakaoAccountId == null ? 0 : this.kakaoAccountId.hashCode();
        String s = this.kakaoEmailId;
        if(s != null) {
            v1 = s.hashCode();
        }
        return Long.hashCode(this.termOfLoginValidity) + ((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("DaumLoginAccount(loginId=", this.loginId, ", userId=", this.userId, ", daumId=");
        z.z(stringBuilder0, this.daumId, ", kakaoAccountId=", this.kakaoAccountId, ", kakaoEmailId=");
        stringBuilder0.append(this.kakaoEmailId);
        stringBuilder0.append(", termOfLoginValidity=");
        stringBuilder0.append(this.termOfLoginValidity);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

