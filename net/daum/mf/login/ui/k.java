package net.daum.mf.login.ui;

import androidx.lifecycle.r0;
import kotlin.jvm.internal.A;

public final class k {
    public static final k a;

    static {
        k.a = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final DaumLoginBridgeUiMode parse(r0 r00) {
        A.checkNotNullParameter(r00, "savedStateHandle");
        return (DaumLoginBridgeUiMode)r00.get("bridge_ui_mode");
    }
}

