package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Picture;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.e;
import g0.A;

public final class u extends Picture {
    public final GraphicsLayer a;

    public u(GraphicsLayer graphicsLayer0) {
        super();
        this.a = graphicsLayer0;
    }

    @Override  // android.graphics.Picture
    public Canvas beginRecording(int v, int v1) {
        return new Canvas();
    }

    @Override  // android.graphics.Picture
    public void draw(Canvas canvas0) {
        T t0 = e.Canvas(canvas0);
        this.a.draw$ui_graphics_release(t0, null);
    }

    @Override  // android.graphics.Picture
    public void endRecording() {
    }

    public final GraphicsLayer getGraphicsLayer() {
        return this.a;
    }

    @Override  // android.graphics.Picture
    public int getHeight() {
        return A.getHeight-impl(this.a.getSize-YbymL2g());
    }

    @Override  // android.graphics.Picture
    public int getWidth() {
        return A.getWidth-impl(this.a.getSize-YbymL2g());
    }

    @Override  // android.graphics.Picture
    public boolean requiresHardwareAcceleration() {
        return true;
    }
}

