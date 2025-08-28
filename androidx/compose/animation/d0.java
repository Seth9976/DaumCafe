package androidx.compose.animation;

import androidx.compose.runtime.Y;

public final class d0 implements Y {
    public final SharedTransitionScopeImpl a;

    public d0(SharedTransitionScopeImpl sharedTransitionScopeImpl0) {
        this.a = sharedTransitionScopeImpl0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        SharedTransitionScopeKt.getSharedTransitionObserver().clear(this.a);
    }
}

