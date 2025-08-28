package androidx.fragment.app;

import android.view.View;

public final class u extends S {
    public final S b;
    public final v c;

    public u(v v0, S s0) {
        this.c = v0;
        this.b = s0;
        super();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.fragment.app.S
    public View onFindViewById(int v) {
        return this.b.onHasView() ? this.b.onFindViewById(v) : this.c.onFindViewById(v);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.fragment.app.S
    public boolean onHasView() {
        return this.b.onHasView() || this.c.onHasView();
    }
}

