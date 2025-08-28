package o0;

import android.view.View;

public final class u extends G {
    public u() {
        super();
    }

    public void setPathRotate(View view0, float f, double f1, double f2) {
        view0.setRotation(this.get(f) + ((float)Math.toDegrees(Math.atan2(f2, f1))));
    }

    @Override  // o0.G
    public void setProperty(View view0, float f) {
    }
}

