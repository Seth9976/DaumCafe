package androidx.compose.ui.platform;

import Z.f;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

public final class a0 implements ComponentCallbacks2 {
    public final Configuration b;
    public final f c;

    public a0(Configuration configuration0, f f0) {
        super();
        this.b = configuration0;
        this.c = f0;
    }

    @Override  // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration0) {
        int v = this.b.updateFrom(configuration0);
        this.c.prune(v);
        this.b.setTo(configuration0);
    }

    @Override  // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.c.clear();
    }

    @Override  // android.content.ComponentCallbacks2
    public void onTrimMemory(int v) {
        this.c.clear();
    }
}

