package i5;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public final class u implements G {
    public final v a;
    public final FloatingActionButton b;

    public u(FloatingActionButton floatingActionButton0, v v0) {
        super();
        this.b = floatingActionButton0;
        this.a = v0;
    }

    @Override  // i5.G
    public void onHidden() {
        this.a.onHidden(this.b);
    }

    @Override  // i5.G
    public void onShown() {
        this.a.onShown(this.b);
    }
}

