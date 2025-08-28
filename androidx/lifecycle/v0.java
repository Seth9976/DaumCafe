package androidx.lifecycle;

import a6.d;
import android.os.Bundle;
import androidx.savedstate.g;
import androidx.savedstate.k;
import com.bumptech.glide.f;
import kotlin.jvm.internal.A;
import n1.b;
import n1.c;

public abstract class v0 {
    public static final b DEFAULT_ARGS_KEY;
    public static final b SAVED_STATE_REGISTRY_OWNER_KEY;
    public static final b VIEW_MODEL_STORE_OWNER_KEY;

    static {
        v0.SAVED_STATE_REGISTRY_OWNER_KEY = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        v0.VIEW_MODEL_STORE_OWNER_KEY = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        v0.DEFAULT_ARGS_KEY = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final r0 createSavedStateHandle(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        k k0 = (k)c0.get(v0.SAVED_STATE_REGISTRY_OWNER_KEY);
        if(k0 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        P0 p00 = (P0)c0.get(v0.VIEW_MODEL_STORE_OWNER_KEY);
        if(p00 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle0 = (Bundle)c0.get(v0.DEFAULT_ARGS_KEY);
        String s = (String)c0.get(L0.VIEW_MODEL_KEY);
        if(s == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        SavedStateHandlesProvider savedStateHandlesProvider0 = v0.getSavedStateHandlesProvider(k0);
        w0 w00 = v0.getSavedStateHandlesVM(p00);
        r0 r00 = (r0)w00.getHandles().get(s);
        if(r00 == null) {
            Bundle bundle1 = savedStateHandlesProvider0.consumeRestoredStateForKey(s);
            r00 = r0.Companion.createHandle(bundle1, bundle0);
            w00.getHandles().put(s, r00);
        }
        return r00;
    }

    public static final void enableSavedStateHandles(k k0) {
        A.checkNotNullParameter(k0, "<this>");
        Lifecycle.State lifecycle$State0 = k0.getLifecycle().getCurrentState();
        if(lifecycle$State0 != Lifecycle.State.INITIALIZED && lifecycle$State0 != Lifecycle.State.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if(k0.getSavedStateRegistry().getSavedStateProvider("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            SavedStateHandlesProvider savedStateHandlesProvider0 = new SavedStateHandlesProvider(k0.getSavedStateRegistry(), ((P0)k0));
            k0.getSavedStateRegistry().registerSavedStateProvider("androidx.lifecycle.internal.SavedStateHandlesProvider", savedStateHandlesProvider0);
            k0.getLifecycle().addObserver(new s0(savedStateHandlesProvider0));
        }
    }

    public static final SavedStateHandlesProvider getSavedStateHandlesProvider(k k0) {
        A.checkNotNullParameter(k0, "<this>");
        g g0 = k0.getSavedStateRegistry().getSavedStateProvider("androidx.lifecycle.internal.SavedStateHandlesProvider");
        SavedStateHandlesProvider savedStateHandlesProvider0 = g0 instanceof SavedStateHandlesProvider ? ((SavedStateHandlesProvider)g0) : null;
        if(savedStateHandlesProvider0 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn\'t called prior to createSavedStateHandle() call");
        }
        return savedStateHandlesProvider0;
    }

    public static final w0 getSavedStateHandlesVM(P0 p00) {
        A.checkNotNullParameter(p00, "<this>");
        return (w0)new N0(p00, new u0()).get("androidx.lifecycle.internal.SavedStateHandlesVM", w0.class);  // 初始化器: Ljava/lang/Object;-><init>()V
    }
}

