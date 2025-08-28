package net.daum.mf.login.model;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.mf.login.data.login.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0007\u001A\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001A\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001A+\u0010\n\u001A\u00020\u0000*\u00020\u00002\u0012\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000B\u001A+\u0010\f\u001A\u00020\u0000*\u00020\u00002\u0012\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000B\u001A+\u0010\r\u001A\u00020\u0000*\u00020\u00002\u0012\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000B\u001A%\u0010\u000F\u001A\u00020\u0000*\u00020\u00002\f\u0010\t\u001A\b\u0012\u0004\u0012\u00020\b0\u000EH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000F\u0010\u0010\u001A+\u0010\u0011\u001A\u00020\u0000*\u00020\u00002\u0012\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000B\u001A\u0011\u0010\u0013\u001A\u00020\u0012*\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001A\u0011\u0010\u0015\u001A\u00020\u0012*\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0014\u001A\u0011\u0010\u0016\u001A\u00020\u0012*\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0014\u001A\u0011\u0010\u0017\u001A\u00020\u0012*\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0014\u001A\u0011\u0010\u0018\u001A\u00020\u0012*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0014\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0019"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginState;", "Lnet/daum/mf/login/model/DaumLoginAccount;", "getLoginAccountOrNull", "(Lnet/daum/mf/login/model/DaumLoginState;)Lnet/daum/mf/login/model/DaumLoginAccount;", "Lnet/daum/mf/login/model/DaumLoginSdkException;", "getExceptionOrNull", "(Lnet/daum/mf/login/model/DaumLoginState;)Lnet/daum/mf/login/model/DaumLoginSdkException;", "Lkotlin/Function1;", "Lkotlin/L;", "block", "onInProgress", "(Lnet/daum/mf/login/model/DaumLoginState;LU7/l;)Lnet/daum/mf/login/model/DaumLoginState;", "onLogin", "onLogout", "Lkotlin/Function0;", "onLogoutCompletely", "(Lnet/daum/mf/login/model/DaumLoginState;LU7/a;)Lnet/daum/mf/login/model/DaumLoginState;", "onLogoutTemporary", "", "isInProgress", "(Lnet/daum/mf/login/model/DaumLoginState;)Z", "isLogin", "isLogout", "isLogoutCompletely", "isLogoutTemporary", "daum-login-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginStateKt {
    public static final DaumLoginSdkException getExceptionOrNull(DaumLoginState daumLoginState0) {
        A.checkNotNullParameter(daumLoginState0, "<this>");
        return daumLoginState0 instanceof Logout ? ((DaumLoginSdkException)a.INSTANCE.getExceptionStateFlow().getValue()) : null;
    }

    public static final DaumLoginAccount getLoginAccountOrNull(DaumLoginState daumLoginState0) {
        A.checkNotNullParameter(daumLoginState0, "<this>");
        if(daumLoginState0 instanceof InProgress) {
            return a.INSTANCE.getLoginAccount();
        }
        if(daumLoginState0 instanceof Login) {
            return ((Login)daumLoginState0).getAccount();
        }
        return daumLoginState0 instanceof Temporary ? a.INSTANCE.getLoginAccount() : null;
    }

    public static final boolean isInProgress(DaumLoginState daumLoginState0) {
        A.checkNotNullParameter(daumLoginState0, "<this>");
        return daumLoginState0 instanceof InProgress;
    }

    public static final boolean isLogin(DaumLoginState daumLoginState0) {
        A.checkNotNullParameter(daumLoginState0, "<this>");
        return daumLoginState0 instanceof Login;
    }

    public static final boolean isLogout(DaumLoginState daumLoginState0) {
        A.checkNotNullParameter(daumLoginState0, "<this>");
        return daumLoginState0 instanceof Logout;
    }

    public static final boolean isLogoutCompletely(DaumLoginState daumLoginState0) {
        A.checkNotNullParameter(daumLoginState0, "<this>");
        return daumLoginState0 instanceof Completely;
    }

    public static final boolean isLogoutTemporary(DaumLoginState daumLoginState0) {
        A.checkNotNullParameter(daumLoginState0, "<this>");
        return daumLoginState0 instanceof Temporary;
    }

    public static final DaumLoginState onInProgress(DaumLoginState daumLoginState0, l l0) {
        A.checkNotNullParameter(daumLoginState0, "<this>");
        A.checkNotNullParameter(l0, "block");
        if(daumLoginState0 instanceof InProgress) {
            l0.invoke(daumLoginState0);
        }
        return daumLoginState0;
    }

    public static final DaumLoginState onLogin(DaumLoginState daumLoginState0, l l0) {
        A.checkNotNullParameter(daumLoginState0, "<this>");
        A.checkNotNullParameter(l0, "block");
        if(daumLoginState0 instanceof Login) {
            DaumLoginAccount daumLoginAccount0 = DaumLoginStateKt.getLoginAccountOrNull(daumLoginState0);
            if(daumLoginAccount0 != null) {
                l0.invoke(daumLoginAccount0);
            }
        }
        return daumLoginState0;
    }

    public static final DaumLoginState onLogout(DaumLoginState daumLoginState0, l l0) {
        A.checkNotNullParameter(daumLoginState0, "<this>");
        A.checkNotNullParameter(l0, "block");
        if(daumLoginState0 instanceof Logout) {
            l0.invoke(daumLoginState0);
        }
        return daumLoginState0;
    }

    public static final DaumLoginState onLogoutCompletely(DaumLoginState daumLoginState0, U7.a a0) {
        A.checkNotNullParameter(daumLoginState0, "<this>");
        A.checkNotNullParameter(a0, "block");
        if(daumLoginState0 instanceof Completely) {
            a0.invoke();
        }
        return daumLoginState0;
    }

    public static final DaumLoginState onLogoutTemporary(DaumLoginState daumLoginState0, l l0) {
        A.checkNotNullParameter(daumLoginState0, "<this>");
        A.checkNotNullParameter(l0, "block");
        DaumLoginAccount daumLoginAccount0 = DaumLoginStateKt.getLoginAccountOrNull(daumLoginState0);
        if(daumLoginAccount0 == null) {
            return daumLoginState0;
        }
        if(daumLoginState0 instanceof Temporary) {
            l0.invoke(daumLoginAccount0);
        }
        return daumLoginState0;
    }
}

