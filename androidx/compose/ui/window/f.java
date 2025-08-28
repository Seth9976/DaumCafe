package androidx.compose.ui.window;

import U7.a;
import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

public final class f {
    public static final f INSTANCE;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final OnBackInvokedCallback createBackCallback(a a0) {
        return new e(a0);
    }

    public static final void maybeRegisterBackCallback(View view0, Object object0) {
        if(object0 instanceof OnBackInvokedCallback) {
            OnBackInvokedDispatcher onBackInvokedDispatcher0 = view0.findOnBackInvokedDispatcher();
            if(onBackInvokedDispatcher0 != null) {
                onBackInvokedDispatcher0.registerOnBackInvokedCallback(1000000, ((OnBackInvokedCallback)object0));
            }
        }
    }

    public static final void maybeUnregisterBackCallback(View view0, Object object0) {
        if(object0 instanceof OnBackInvokedCallback) {
            OnBackInvokedDispatcher onBackInvokedDispatcher0 = view0.findOnBackInvokedDispatcher();
            if(onBackInvokedDispatcher0 != null) {
                onBackInvokedDispatcher0.unregisterOnBackInvokedCallback(((OnBackInvokedCallback)object0));
            }
        }
    }
}

