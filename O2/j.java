package o2;

import java.util.List;
import w2.i;
import x2.a;
import x2.c;

public final class j extends m {
    public j(List list0) {
        super(list0);
    }

    public final float f(a a0, float f) {
        if(a0.startValue == null || a0.endValue == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        c c0 = this.e;
        if(c0 != null) {
            float f1 = (float)a0.endFrame;
            Float float0 = (Float)a0.endValue;
            float f2 = this.d();
            Float float1 = (Float)c0.getValueInternal(a0.startFrame, f1, ((Float)a0.startValue), float0, f, f2, this.getProgress());
            return float1 == null ? i.lerp(a0.getStartValueFloat(), a0.getEndValueFloat(), f) : ((float)float1);
        }
        return i.lerp(a0.getStartValueFloat(), a0.getEndValueFloat(), f);
    }

    public float getFloatValue() {
        return this.f(this.a(), this.c());
    }

    @Override  // o2.f
    public final Object getValue(a a0, float f) {
        return this.f(a0, f);
    }
}

