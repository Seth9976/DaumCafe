package o2;

import java.util.List;
import w2.i;
import x2.a;
import x2.c;

public final class l extends m {
    public l(List list0) {
        super(list0);
    }

    public int getIntValue() {
        return this.getIntValue(this.a(), this.c());
    }

    public final int getIntValue(a a0, float f) {
        if(a0.startValue == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int v = a0.endValue == null ? a0.getStartValueInt() : a0.getEndValueInt();
        c c0 = this.e;
        if(c0 != null) {
            float f1 = (float)a0.endFrame;
            float f2 = this.d();
            Integer integer0 = (Integer)c0.getValueInternal(a0.startFrame, f1, ((Integer)a0.startValue), v, f, f2, this.getProgress());
            return integer0 == null ? i.lerp(a0.getStartValueInt(), v, f) : ((int)integer0);
        }
        return i.lerp(a0.getStartValueInt(), v, f);
    }

    @Override  // o2.f
    public final Object getValue(a a0, float f) {
        return this.getIntValue(a0, f);
    }
}

