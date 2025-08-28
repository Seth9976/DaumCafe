package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.h;
import kotlin.jvm.internal.A;

public final class u {
    public static final u INSTANCE = null;
    public static final String TAG_SAVED_STATE_HANDLE_CONTROLLER = "androidx.lifecycle.savedstate.vm.tag";

    static {
        u.INSTANCE = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static void a(h h0, y y0) {
        Lifecycle.State lifecycle$State0 = y0.getCurrentState();
        if(lifecycle$State0 != Lifecycle.State.INITIALIZED && !lifecycle$State0.isAtLeast(Lifecycle.State.STARTED)) {
            y0.addObserver(new t(h0, y0));
            return;
        }
        h0.runOnNextRecreation(s.class);
    }

    public static final void attachHandleIfNeeded(D0 d00, h h0, y y0) {
        A.checkNotNullParameter(d00, "viewModel");
        A.checkNotNullParameter(h0, "registry");
        A.checkNotNullParameter(y0, "lifecycle");
        t0 t00 = (t0)d00.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if(t00 != null && !t00.isAttached()) {
            t00.attachToLifecycle(h0, y0);
            u.INSTANCE.getClass();
            u.a(h0, y0);
        }
    }

    public static final t0 create(h h0, y y0, String s, Bundle bundle0) {
        A.checkNotNullParameter(h0, "registry");
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNull(s);
        Bundle bundle1 = h0.consumeRestoredStateForKey(s);
        t0 t00 = new t0(s, r0.Companion.createHandle(bundle1, bundle0));
        t00.attachToLifecycle(h0, y0);
        u.INSTANCE.getClass();
        u.a(h0, y0);
        return t00;
    }
}

