package androidx.compose.foundation;

import U7.l;
import U7.q;
import android.view.Surface;
import kotlin.coroutines.m;
import kotlinx.coroutines.V;

public final class j implements x0, y0, V {
    public final BaseAndroidExternalSurfaceState b;
    public final V c;

    public j(BaseAndroidExternalSurfaceState baseAndroidExternalSurfaceState0, V v0) {
        super();
        this.b = baseAndroidExternalSurfaceState0;
        this.c = v0;
    }

    @Override  // androidx.compose.foundation.x0, kotlinx.coroutines.V
    public m getCoroutineContext() {
        return this.c.getCoroutineContext();
    }

    @Override  // androidx.compose.foundation.x0, androidx.compose.foundation.y0
    public void onChanged(Surface surface0, q q0) {
        this.b.onChanged(surface0, q0);
    }

    @Override  // androidx.compose.foundation.x0, androidx.compose.foundation.y0
    public void onDestroyed(Surface surface0, l l0) {
        this.b.onDestroyed(surface0, l0);
    }
}

