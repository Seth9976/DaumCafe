package androidx.core.view;

import android.view.WindowInsetsAnimation.Bounds;
import x0.f;

public final class j1 {
    public final f a;
    public final f b;

    public j1(WindowInsetsAnimation.Bounds windowInsetsAnimation$Bounds0) {
        super();
        this.a = s1.getLowerBounds(windowInsetsAnimation$Bounds0);
        this.b = s1.getHigherBounds(windowInsetsAnimation$Bounds0);
    }

    public j1(f f0, f f1) {
        super();
        this.a = f0;
        this.b = f1;
    }

    public f getLowerBound() {
        return this.a;
    }

    public f getUpperBound() {
        return this.b;
    }

    public j1 inset(f f0) {
        return new j1(K1.a(this.a, f0.left, f0.top, f0.right, f0.bottom), K1.a(this.b, f0.left, f0.top, f0.right, f0.bottom));
    }

    public WindowInsetsAnimation.Bounds toBounds() {
        return s1.createPlatformBounds(this);
    }

    public static j1 toBoundsCompat(WindowInsetsAnimation.Bounds windowInsetsAnimation$Bounds0) {
        return new j1(windowInsetsAnimation$Bounds0);
    }

    @Override
    public String toString() {
        return "Bounds{lower=" + this.a + " upper=" + this.b + "}";
    }
}

