package androidx.compose.ui.platform;

import Z.i;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

public final class c0 implements ComponentCallbacks2 {
    public final i b;

    public c0(i i0) {
        super();
        this.b = i0;
    }

    @Override  // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration0) {
        this.b.clear();
    }

    @Override  // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.b.clear();
    }

    @Override  // android.content.ComponentCallbacks2
    public void onTrimMemory(int v) {
        this.b.clear();
    }
}

