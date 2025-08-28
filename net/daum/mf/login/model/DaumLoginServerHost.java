package net.daum.mf.login.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u000B\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\bR\u0011\u0010\u000B\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\bR\u0011\u0010\r\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\bR\u0011\u0010\u000F\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginServerHost;", "", "phase", "Lnet/daum/mf/login/model/DaumLoginPhase;", "(Lnet/daum/mf/login/model/DaumLoginPhase;)V", "daumAccount", "", "getDaumAccount", "()Ljava/lang/String;", "daumLogin", "getDaumLogin", "daumMember", "getDaumMember", "kakaoAccount", "getKakaoAccount", "kakaoAuth", "getKakaoAuth", "daum-login-sdk-core_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginServerHost {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[DaumLoginPhase.values().length];
            try {
                arr_v[DaumLoginPhase.DEV.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[DaumLoginPhase.OMEGA.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[DaumLoginPhase.SANDBOX.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[DaumLoginPhase.CBT.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private final String daumAccount;
    private final String daumLogin;
    private final String daumMember;
    private final String kakaoAccount;
    private final String kakaoAuth;

    public DaumLoginServerHost(DaumLoginPhase daumLoginPhase0) {
        A.checkNotNullParameter(daumLoginPhase0, "phase");
        String s4;
        String s3;
        String s2;
        String s1;
        String s;
        super();
        int[] arr_v = WhenMappings.$EnumSwitchMapping$0;
        switch(arr_v[daumLoginPhase0.ordinal()]) {
            case 1: 
            case 2: {
                s = "dev-logins.daum.net";
                break;
            }
            case 3: {
                s = "sandbox-logins.daum.net";
                break;
            }
            case 4: {
                s = "cbt-logins.daum.net";
                break;
            }
            default: {
                s = "logins.daum.net";
            }
        }
        this.daumLogin = s;
        switch(arr_v[daumLoginPhase0.ordinal()]) {
            case 1: 
            case 2: {
                s1 = "dev-member.daum.net";
                break;
            }
            case 3: {
                s1 = "sandbox-member.daum.net";
                break;
            }
            case 4: {
                s1 = "cbt-member.daum.net";
                break;
            }
            default: {
                s1 = "member.daum.net";
            }
        }
        this.daumMember = s1;
        switch(arr_v[daumLoginPhase0.ordinal()]) {
            case 1: 
            case 2: {
                s2 = "dev-accounts.daum.net";
                break;
            }
            case 3: {
                s2 = "sandbox-accounts.daum.net";
                break;
            }
            case 4: {
                s2 = "cbt-accounts.daum.net";
                break;
            }
            default: {
                s2 = "accounts.daum.net";
            }
        }
        this.daumAccount = s2;
        switch(arr_v[daumLoginPhase0.ordinal()]) {
            case 1: {
                s3 = "alpha-accounts.kakao.com";
                break;
            }
            case 2: {
                s3 = "omega-accounts.kakao.com";
                break;
            }
            case 3: {
                s3 = "sandbox-accounts.kakao.com";
                break;
            }
            case 4: {
                s3 = "beta-accounts.kakao.com";
                break;
            }
            default: {
                s3 = "accounts.kakao.com";
            }
        }
        this.kakaoAccount = s3;
        switch(arr_v[daumLoginPhase0.ordinal()]) {
            case 1: {
                s4 = "alpha-auth.kakao.com";
                break;
            }
            case 2: {
                s4 = "omega-auth.kakao.com";
                break;
            }
            case 3: {
                s4 = "sandbox-auth.kakao.com";
                break;
            }
            case 4: {
                s4 = "beta-auth.kakao.com";
                break;
            }
            default: {
                s4 = "auth.kakao.com";
            }
        }
        this.kakaoAuth = s4;
    }

    public final String getDaumAccount() {
        return this.daumAccount;
    }

    public final String getDaumLogin() {
        return this.daumLogin;
    }

    public final String getDaumMember() {
        return this.daumMember;
    }

    public final String getKakaoAccount() {
        return this.kakaoAccount;
    }

    public final String getKakaoAuth() {
        return this.kakaoAuth;
    }
}

