package net.daum.mf.login.util;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import net.daum.mf.login.model.DaumLoginWebCallback;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class DaumLoginInternalWebViewUtils.overrideAccountIntegration.2 extends FunctionReferenceImpl implements a {
    public DaumLoginInternalWebViewUtils.overrideAccountIntegration.2(Object object0) {
        super(0, object0, DaumLoginWebCallback.class, "onLoginUiCancel", "onLoginUiCancel()V", 0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        ((DaumLoginWebCallback)this.receiver).onLoginUiCancel();
    }
}

