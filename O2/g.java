package o2;

import java.util.List;
import w2.b;
import w2.i;
import x2.a;
import x2.c;

public final class g extends m {
    public g(List list0) {
        super(list0);
    }

    public int getIntValue() {
        return this.getIntValue(this.a(), this.c());
    }

    public int getIntValue(a a0, float f) {
        if(a0.startValue == null || a0.endValue == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        c c0 = this.e;
        if(c0 != null) {
            Float float0 = a0.endFrame;
            if(float0 != null) {
                Integer integer0 = (Integer)a0.endValue;
                float f1 = this.d();
                Integer integer1 = (Integer)c0.getValueInternal(a0.startFrame, ((float)float0), ((Integer)a0.startValue), integer0, f, f1, this.getProgress());
                return integer1 == null ? b.evaluate(i.clamp(f, 0.0f, 1.0f), ((int)(((Integer)a0.startValue))), ((int)(((Integer)a0.endValue)))) : ((int)integer1);
            }
        }
        return b.evaluate(i.clamp(f, 0.0f, 1.0f), ((int)(((Integer)a0.startValue))), ((int)(((Integer)a0.endValue))));
    }

    @Override  // o2.f
    public final Object getValue(a a0, float f) {
        return this.getIntValue(a0, f);
    }
}

