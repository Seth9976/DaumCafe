package net.daum.mf.login.util;

import U7.a;
import android.view.View;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import kotlin.jvm.internal.A;

public final class e {
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void bindClick(View view0, F f0, a a0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(f0, "lifecycleOwner");
        A.checkNotNullParameter(a0, "callback");
        y y0 = f0.getLifecycle();
        if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        y0.addObserver(new d(view0, a0));
    }
}

