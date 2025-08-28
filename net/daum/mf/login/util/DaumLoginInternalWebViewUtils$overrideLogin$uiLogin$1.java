package net.daum.mf.login.util;

import U7.a;
import android.app.Activity;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import net.daum.mf.login.model.DaumLoginState;
import net.daum.mf.login.model.DaumLoginStateKt;
import net.daum.mf.login.model.DaumLoginWebCallback.DefaultImpls;
import net.daum.mf.login.model.DaumLoginWebCallback;
import net.daum.mf.login.ui.DaumLoginBridgeActivity;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class DaumLoginInternalWebViewUtils.overrideLogin.uiLogin.1 extends Lambda implements a {
    final Activity $activity;
    final DaumLoginWebCallback $callback;
    final p $result;

    public DaumLoginInternalWebViewUtils.overrideLogin.uiLogin.1(Activity activity0, DaumLoginWebCallback daumLoginWebCallback0, p p0) {
        this.$activity = activity0;
        this.$callback = daumLoginWebCallback0;
        this.$result = p0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        net.daum.mf.login.util.DaumLoginInternalWebViewUtils.overrideLogin.uiLogin.1.1 daumLoginInternalWebViewUtils$overrideLogin$uiLogin$1$10 = new a(this.$result) {
            final DaumLoginWebCallback $callback;
            final p $result;

            {
                this.$callback = daumLoginWebCallback0;
                this.$result = p0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                if(DaumLoginStateKt.isLogin(((DaumLoginState)net.daum.mf.login.data.login.a.INSTANCE.getLoginStateFlow().getValue()))) {
                    DefaultImpls.onLoginSuccess$default(this.$callback, this.$result.getRedirectUrl(), null, 2, null);
                    return;
                }
                this.$callback.onLoginUiCancel();
            }
        };
        net.daum.mf.login.util.DaumLoginInternalWebViewUtils.overrideLogin.uiLogin.1.2 daumLoginInternalWebViewUtils$overrideLogin$uiLogin$1$20 = new a() {
            final DaumLoginWebCallback $callback;

            {
                this.$callback = daumLoginWebCallback0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                this.$callback.onLoginUiCancel();
            }
        };
        DaumLoginBridgeActivity.Companion.login(this.$activity, daumLoginInternalWebViewUtils$overrideLogin$uiLogin$1$10, daumLoginInternalWebViewUtils$overrideLogin$uiLogin$1$20);
    }
}

