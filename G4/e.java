package g4;

import android.graphics.SurfaceTexture.OnFrameAvailableListener;
import android.graphics.SurfaceTexture;

public final class e implements SurfaceTexture.OnFrameAvailableListener {
    public final f b;

    public e(f f0) {
        super();
        this.b = f0;
    }

    @Override  // android.graphics.SurfaceTexture$OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture0) {
        this.b.b.set(true);
    }
}

