package k4;

import android.hardware.display.DisplayManager.DisplayListener;
import android.hardware.display.DisplayManager;

public final class n implements DisplayManager.DisplayListener {
    public final DisplayManager a;
    public final p b;

    public n(p p0, DisplayManager displayManager0) {
        this.b = p0;
        super();
        this.a = displayManager0;
    }

    @Override  // android.hardware.display.DisplayManager$DisplayListener
    public void onDisplayAdded(int v) {
    }

    @Override  // android.hardware.display.DisplayManager$DisplayListener
    public void onDisplayChanged(int v) {
        if(v == 0) {
            this.b.a();
        }
    }

    @Override  // android.hardware.display.DisplayManager$DisplayListener
    public void onDisplayRemoved(int v) {
    }

    public void register() {
        this.a.registerDisplayListener(this, null);
    }

    public void unregister() {
        this.a.unregisterDisplayListener(this);
    }
}

