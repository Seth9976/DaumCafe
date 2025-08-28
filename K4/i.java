package k4;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;

public final class i extends GLSurfaceView {
    public final l b;

    public i(Context context0) {
        this(context0, null);
    }

    public i(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        l l0 = new l(this);
        this.b = l0;
        this.setPreserveEGLContextOnPause(true);
        this.setEGLContextClientVersion(2);
        this.setRenderer(l0);
        this.setRenderMode(0);
    }

    public k getVideoDecoderOutputBufferRenderer() {
        return this.b;
    }
}

