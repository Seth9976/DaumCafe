package o2;

import java.util.List;
import x2.a;

public final class e implements c {
    public final a a;
    public float b;

    public e(List list0) {
        super();
        this.b = -1.0f;
        this.a = (a)list0.get(0);
    }

    @Override  // o2.c
    public a getCurrentKeyframe() {
        return this.a;
    }

    @Override  // o2.c
    public float getEndProgress() {
        return this.a.getEndProgress();
    }

    @Override  // o2.c
    public float getStartDelayProgress() {
        return this.a.getStartProgress();
    }

    @Override  // o2.c
    public boolean isCachedValueEnabled(float f) {
        if(this.b == f) {
            return true;
        }
        this.b = f;
        return false;
    }

    @Override  // o2.c
    public boolean isEmpty() {
        return false;
    }

    @Override  // o2.c
    public boolean isValueChanged(float f) {
        return !this.a.isStatic();
    }
}

