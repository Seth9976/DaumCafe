package net.daum.mf.login.util;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import net.daum.mf.login.model.DaumLoginWebCallback.DefaultImpls;
import net.daum.mf.login.model.DaumLoginWebCallback;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class DaumLoginInternalWebViewUtils.overrideLogout.1 extends Lambda implements a {
    final DaumLoginWebCallback $callback;
    final s $result;

    public DaumLoginInternalWebViewUtils.overrideLogout.1(DaumLoginWebCallback daumLoginWebCallback0, s s0) {
        this.$callback = daumLoginWebCallback0;
        this.$result = s0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        f.access$getKakaoLoginSuccessMap$p().clear();
        String s = this.$result.getRedirectUrl();
        DefaultImpls.onLoginSuccess$default(this.$callback, s, null, 2, null);
    }
}

