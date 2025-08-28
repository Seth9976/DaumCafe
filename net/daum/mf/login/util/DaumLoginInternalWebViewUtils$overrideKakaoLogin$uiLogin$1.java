package net.daum.mf.login.util;

import U7.a;
import android.app.Activity;
import android.net.Uri;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.Lambda;
import kotlin.t;
import net.daum.mf.login.model.DaumLoginWebCallback;
import net.daum.mf.login.ui.DaumLoginBridgeActivity;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class DaumLoginInternalWebViewUtils.overrideKakaoLogin.uiLogin.1 extends Lambda implements a {
    final Activity $activity;
    final DaumLoginWebCallback $callback;
    final q $result;
    final String $url;

    public DaumLoginInternalWebViewUtils.overrideKakaoLogin.uiLogin.1(Activity activity0, DaumLoginWebCallback daumLoginWebCallback0, q q0, String s) {
        this.$activity = activity0;
        this.$callback = daumLoginWebCallback0;
        this.$result = q0;
        this.$url = s;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        net.daum.mf.login.util.DaumLoginInternalWebViewUtils.overrideKakaoLogin.uiLogin.1.1 daumLoginInternalWebViewUtils$overrideKakaoLogin$uiLogin$1$10 = new a(this.$result, this.$url) {
            final DaumLoginWebCallback $callback;
            final q $result;
            final String $url;

            {
                this.$callback = daumLoginWebCallback0;
                this.$result = q0;
                this.$url = s;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                Uri uri0 = Uri.parse(this.$url);
                Map map0 = G0.mutableMapOf(new Pair[]{t.to("Referer", uri0.getScheme() + "://" + uri0.getHost())});
                this.$callback.onLoginSuccess(this.$result.getRedirectUrl(), map0);
            }
        };
        net.daum.mf.login.util.DaumLoginInternalWebViewUtils.overrideKakaoLogin.uiLogin.1.2 daumLoginInternalWebViewUtils$overrideKakaoLogin$uiLogin$1$20 = new a() {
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
                f.access$getKakaoLoginSuccessMap$p().clear();
                this.$callback.onLoginUiCancel();
            }
        };
        DaumLoginBridgeActivity.Companion.login(this.$activity, daumLoginInternalWebViewUtils$overrideKakaoLogin$uiLogin$1$10, daumLoginInternalWebViewUtils$overrideKakaoLogin$uiLogin$1$20);
    }
}

