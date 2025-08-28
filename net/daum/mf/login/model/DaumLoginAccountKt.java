package net.daum.mf.login.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001A\f\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toLoginAccount", "Lnet/daum/mf/login/model/DaumLoginAccount;", "Lnet/daum/mf/login/model/DaumLoginResult;", "daum-login-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginAccountKt {
    public static final DaumLoginAccount toLoginAccount(DaumLoginResult daumLoginResult0) {
        A.checkNotNullParameter(daumLoginResult0, "<this>");
        return new DaumLoginAccount(daumLoginResult0.getLoginId(), daumLoginResult0.getUserId(), daumLoginResult0.getAssociatedDaumId(), daumLoginResult0.getKakaoAccountId(), daumLoginResult0.getKakaoEmailId(), daumLoginResult0.getTermOfLoginValidity());
    }
}

