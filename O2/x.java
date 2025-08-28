package o2;

import java.util.Collections;
import x2.a;
import x2.c;

public final class x extends f {
    public final Object i;

    public x(c c0) {
        this(c0, null);
    }

    public x(c c0, Object object0) {
        super(Collections.emptyList());
        this.setValueCallback(c0);
        this.i = object0;
    }

    @Override  // o2.f
    public final float b() {
        return 1.0f;
    }

    @Override  // o2.f
    public Object getValue() {
        return this.e.getValueInternal(0.0f, 0.0f, this.i, this.i, this.getProgress(), this.getProgress(), this.getProgress());
    }

    @Override  // o2.f
    public final Object getValue(a a0, float f) {
        return this.getValue();
    }

    @Override  // o2.f
    public void notifyListeners() {
        if(this.e != null) {
            super.notifyListeners();
        }
    }

    @Override  // o2.f
    public void setProgress(float f) {
        this.d = f;
    }
}

