package androidx.lifecycle;

import androidx.savedstate.e;
import androidx.savedstate.h;
import androidx.savedstate.k;
import kotlin.jvm.internal.A;

public final class s implements e {
    public s() {
        super();
    }

    @Override  // androidx.savedstate.e
    public void onRecreated(k k0) {
        A.checkNotNullParameter(k0, "owner");
        if(!(k0 instanceof P0)) {
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
        }
        O0 o00 = ((P0)k0).getViewModelStore();
        h h0 = k0.getSavedStateRegistry();
        for(Object object0: o00.keys()) {
            D0 d00 = o00.get(((String)object0));
            A.checkNotNull(d00);
            u.attachHandleIfNeeded(d00, h0, k0.getLifecycle());
        }
        if(!o00.keys().isEmpty()) {
            h0.runOnNextRecreation(s.class);
        }
    }
}

