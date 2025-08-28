package i5;

import P4.k;
import T4.c;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public final class x implements F {
    public final k a;
    public final FloatingActionButton b;

    public x(FloatingActionButton floatingActionButton0, k k0) {
        super();
        this.b = floatingActionButton0;
        this.a = k0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof x && ((x)object0).a.equals(this.a);
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // i5.F
    public void onScaleChanged() {
        ((c)this.a).onScaleChanged(this.b);
    }

    @Override  // i5.F
    public void onTranslationChanged() {
        ((c)this.a).onTranslationChanged(this.b);
    }
}

