package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.v0;

public final class y extends H {
    public final J a;

    public y(J j0) {
        super();
        this.a = j0;
    }

    @Override  // androidx.fragment.app.H
    public final void a() {
        this.a.mSavedStateRegistryController.performAttach();
        v0.enableSavedStateHandles(this.a);
        Bundle bundle0 = this.a.mSavedFragmentState;
        Bundle bundle1 = bundle0 == null ? null : bundle0.getBundle("registryState");
        this.a.mSavedStateRegistryController.performRestore(bundle1);
    }
}

