package net.daum.mf.login.data.login;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.j;
import net.daum.mf.login.model.DaumLoginAccount;
import net.daum.mf.login.model.DaumLoginSdkException;
import net.daum.mf.login.model.DaumLoginSdkExceptionKt;
import net.daum.mf.login.model.DaumLoginState.InProgress;
import net.daum.mf.login.model.DaumLoginState.Init;
import net.daum.mf.login.model.DaumLoginState.Result.Login;
import net.daum.mf.login.model.DaumLoginState.Result.Logout.Completely;
import net.daum.mf.login.model.DaumLoginState.Result.Logout.Temporary;
import net.daum.mf.login.model.DaumLoginState;
import net.daum.mf.login.model.DaumLoginStateKt;

public final class a {
    public static final a INSTANCE;
    public static final P a;
    public static final P b;
    public static DaumLoginAccount c;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.a = f0.MutableStateFlow(Init.INSTANCE);
        a.b = f0.MutableStateFlow(null);
    }

    public final e0 getExceptionStateFlow() {
        return j.asStateFlow(a.b);
    }

    public final DaumLoginAccount getLoginAccount() {
        return a.c;
    }

    public final e0 getLoginStateFlow() {
        return a.a;
    }

    public final void setException(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "throwable");
        if(DaumLoginStateKt.isLogout(((DaumLoginState)((StateFlowImpl)a.a).getValue()))) {
            DaumLoginSdkException daumLoginSdkException0 = DaumLoginSdkExceptionKt.toDaumLoginSdkException(throwable0);
            ((StateFlowImpl)a.b).setValue(daumLoginSdkException0);
        }
    }

    public final void setInProgress(DaumLoginAccount daumLoginAccount0) {
        a.c = daumLoginAccount0;
        ((StateFlowImpl)a.b).setValue(null);
        ((StateFlowImpl)a.a).setValue(InProgress.INSTANCE);
    }

    public static void setInProgress$default(a a0, DaumLoginAccount daumLoginAccount0, int v, Object object0) {
        if((v & 1) != 0) {
            daumLoginAccount0 = null;
        }
        a0.setInProgress(daumLoginAccount0);
    }

    public final void setLogin(Login daumLoginState$Result$Login0) {
        A.checkNotNullParameter(daumLoginState$Result$Login0, "state");
        a.c = daumLoginState$Result$Login0.getAccount();
        ((StateFlowImpl)a.b).setValue(null);
        ((StateFlowImpl)a.a).setValue(daumLoginState$Result$Login0);
    }

    public final void setLogoutCompletely(DaumLoginSdkException daumLoginSdkException0) {
        a.c = null;
        ((StateFlowImpl)a.b).setValue(daumLoginSdkException0);
        ((StateFlowImpl)a.a).setValue(Completely.INSTANCE);
    }

    public static void setLogoutCompletely$default(a a0, DaumLoginSdkException daumLoginSdkException0, int v, Object object0) {
        if((v & 1) != 0) {
            daumLoginSdkException0 = null;
        }
        a0.setLogoutCompletely(daumLoginSdkException0);
    }

    public final void setLogoutTemporary(DaumLoginAccount daumLoginAccount0, DaumLoginSdkException daumLoginSdkException0) {
        A.checkNotNullParameter(daumLoginAccount0, "account");
        A.checkNotNullParameter(daumLoginSdkException0, "exception");
        a.c = daumLoginAccount0;
        ((StateFlowImpl)a.b).setValue(daumLoginSdkException0);
        ((StateFlowImpl)a.a).setValue(Temporary.INSTANCE);
    }
}

