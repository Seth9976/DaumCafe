package net.daum.mf.login;

import android.app.Application;
import kotlin.jvm.internal.A;
import net.daum.mf.login.model.DaumLoginPhase;

public final class b {
    public final Application a;
    public final DaumLoginPhase b;
    public final boolean c;

    public b(Application application0, DaumLoginPhase daumLoginPhase0, boolean z) {
        A.checkNotNullParameter(application0, "application");
        A.checkNotNullParameter(daumLoginPhase0, "phase");
        super();
        this.a = application0;
        this.b = daumLoginPhase0;
        this.c = z;
    }

    public final Application getApplication() {
        return this.a;
    }

    public final DaumLoginPhase getPhase() {
        return this.b;
    }

    public final boolean getUseWebViewTimer() {
        return this.c;
    }
}

