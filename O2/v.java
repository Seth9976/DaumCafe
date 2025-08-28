package o2;

import java.util.List;
import q2.b;
import x2.a;
import x2.c;

public final class v extends m {
    public v(List list0) {
        super(list0);
    }

    @Override  // o2.f
    public final Object getValue(a a0, float f) {
        c c0 = this.e;
        if(c0 != null) {
            float f1 = a0.endFrame == null ? 3.402823E+38f : ((float)a0.endFrame);
            b b0 = (b)a0.startValue;
            return a0.endValue == null ? ((b)c0.getValueInternal(a0.startFrame, f1, b0, b0, f, this.c(), this.getProgress())) : ((b)c0.getValueInternal(a0.startFrame, f1, b0, ((b)a0.endValue), f, this.c(), this.getProgress()));
        }
        if(f == 1.0f) {
            return a0.endValue == null ? ((b)a0.startValue) : ((b)a0.endValue);
        }
        return (b)a0.startValue;
    }

    public void setStringValueCallback(c c0) {
        super.setValueCallback(new u(new x2.b(), c0, new b()));
    }
}

