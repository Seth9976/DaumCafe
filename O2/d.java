package o2;

import androidx.compose.animation.j0;
import java.util.List;
import x2.a;

public final class d implements c {
    public final List a;
    public a b;
    public a c;
    public float d;

    public d(List list0) {
        super();
        this.c = null;
        this.d = -1.0f;
        this.a = list0;
        this.b = this.a(0.0f);
    }

    public final a a(float f) {
        List list0 = this.a;
        a a0 = (a)j0.l(1, list0);
        if(f >= a0.getStartProgress()) {
            return a0;
        }
        for(int v = list0.size() - 2; v >= 1; --v) {
            a a1 = (a)list0.get(v);
            if(this.b != a1 && a1.containsProgress(f)) {
                return a1;
            }
        }
        return (a)list0.get(0);
    }

    @Override  // o2.c
    public a getCurrentKeyframe() {
        return this.b;
    }

    @Override  // o2.c
    public float getEndProgress() {
        return ((a)j0.l(1, this.a)).getEndProgress();
    }

    @Override  // o2.c
    public float getStartDelayProgress() {
        return ((a)this.a.get(0)).getStartProgress();
    }

    @Override  // o2.c
    public boolean isCachedValueEnabled(float f) {
        a a0 = this.b;
        if(this.c == a0 && this.d == f) {
            return true;
        }
        this.c = a0;
        this.d = f;
        return false;
    }

    @Override  // o2.c
    public boolean isEmpty() {
        return false;
    }

    @Override  // o2.c
    public boolean isValueChanged(float f) {
        if(this.b.containsProgress(f)) {
            return !this.b.isStatic();
        }
        this.b = this.a(f);
        return true;
    }
}

