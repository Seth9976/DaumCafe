package androidx.navigation;

import U7.a;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.N0;
import androidx.lifecycle.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/r0;", "invoke", "()Landroidx/lifecycle/r0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NavBackStackEntry.savedStateHandle.2 extends Lambda implements a {
    public NavBackStackEntry.savedStateHandle.2(s s0) {
        s.this = s0;
        super(0);
    }

    public final r0 invoke() {
        if(!s.access$getSavedStateRegistryAttached$p(s.this)) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry\'s SavedStateHandle until it is added to the NavController\'s back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if(s.this.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry\'s SavedStateHandle after the NavBackStackEntry is destroyed.");
        }
        q q0 = new q(s.this);
        return ((r)new N0(s.this, q0).get(r.class)).getHandle();
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

