package net.daum.mf.login.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000B\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0013\u0010\t\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\fR\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginResult;", "", "loginId", "", "userId", "associatedDaumId", "kakaoEmailId", "termOfLoginValidity", "", "kakaoAccountId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getAssociatedDaumId", "()Ljava/lang/String;", "getKakaoAccountId", "getKakaoEmailId", "getLoginId", "getTermOfLoginValidity", "()J", "getUserId", "daum-login-sdk-core_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginResult {
    private final String associatedDaumId;
    private final String kakaoAccountId;
    private final String kakaoEmailId;
    private final String loginId;
    private final long termOfLoginValidity;
    private final String userId;

    public DaumLoginResult(String s, String s1, String s2, String s3, long v, String s4) {
        A.checkNotNullParameter(s, "loginId");
        A.checkNotNullParameter(s1, "userId");
        super();
        this.loginId = s;
        this.userId = s1;
        this.associatedDaumId = s2;
        this.kakaoEmailId = s3;
        this.termOfLoginValidity = v;
        this.kakaoAccountId = s4;
    }

    public final String getAssociatedDaumId() {
        return this.associatedDaumId;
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

    public final long getTermOfLoginValidity() {
        return this.termOfLoginValidity;
    }

    public final String getUserId() {
        return this.userId;
    }
}

