package c7;

import android.view.animation.Animation;
import android.view.animation.Transformation;

public final class b extends Animation {
    public final e b;
    public final g c;

    public b(g g0, e e0) {
        this.c = g0;
        this.b = e0;
        super();
    }

    @Override  // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation0) {
        g g0 = this.c;
        e e0 = this.b;
        if(g0.c) {
            e0.setStartTrim((e0.getStartingEndTrim() - e0.getStartingStartTrim()) * f + e0.getStartingStartTrim());
            e0.setRotation((((float)(Math.floor(e0.getStartingRotation() / 0.8f) + 1.0)) - e0.getStartingRotation()) * f + e0.getStartingRotation());
            return;
        }
        float f1 = e0.getStartingRotation();
        float f2 = g.n.getInterpolation(f) * (0.8f - ((float)Math.toRadians(((double)e0.getStrokeWidth()) / (e0.getCenterRadius() * 6.283185)))) + e0.getStartingEndTrim();
        float f3 = g.m.getInterpolation(f) * 0.8f + e0.getStartingStartTrim();
        if(Math.abs(f2 - f3) >= 1.0f) {
            f2 = f3 + 0.5f;
        }
        e0.setEndTrim(f2);
        e0.setStartTrim(f3);
        e0.setRotation(0.25f * f + f1);
        g0.d = g0.h / 5.0f * 720.0f + f * 144.0f;
        g0.invalidateSelf();
        if(g0.f.getParent() == null) {
            g0.stop();
        }
    }
}

