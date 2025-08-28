package q;

import androidx.core.view.d;

public final class s implements d {
    public final t a;

    public s(t t0) {
        super();
        this.a = t0;
    }

    @Override  // androidx.core.view.d
    public void onActionProviderVisibilityChanged(boolean z) {
        this.a.n.h = true;
        this.a.n.onItemsChanged(true);
    }
}

