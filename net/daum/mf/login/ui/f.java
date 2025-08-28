package net.daum.mf.login.ui;

import android.content.Intent;
import androidx.lifecycle.r0;
import kotlin.jvm.internal.A;
import u0.m;

public final class f {
    public static final f a;

    static {
        f.a = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final DaumLoginBridgeRequest parse(Intent intent0) {
        return intent0 == null ? null : ((DaumLoginBridgeRequest)m.getParcelableExtra(intent0, "bridge_request", DaumLoginBridgeRequest.class));
    }

    public final DaumLoginBridgeRequest parse(r0 r00) {
        A.checkNotNullParameter(r00, "savedStateHandle");
        return (DaumLoginBridgeRequest)r00.get("bridge_request");
    }
}

