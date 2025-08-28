package net.daum.mf.login.ui;

import android.content.Intent;
import kotlin.jvm.internal.A;

public abstract class g {
    public static Intent put(DaumLoginBridgeRequest daumLoginBridgeRequest0, Intent intent0) {
        A.checkNotNullParameter(intent0, "intent");
        intent0.putExtra("bridge_request", daumLoginBridgeRequest0);
        return intent0;
    }
}

