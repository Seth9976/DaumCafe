package o2;

import java.util.ArrayList;
import java.util.List;
import s2.h;

public final class n {
    public final ArrayList a;
    public final ArrayList b;
    public final List c;

    public n(List list0) {
        super();
        this.c = list0;
        this.a = new ArrayList(list0.size());
        this.b = new ArrayList(list0.size());
        for(int v = 0; v < list0.size(); ++v) {
            s s0 = ((h)list0.get(v)).getMaskPath().createAnimation();
            this.a.add(s0);
            f f0 = ((h)list0.get(v)).getOpacity().createAnimation();
            this.b.add(f0);
        }
    }

    public List getMaskAnimations() {
        return this.a;
    }

    public List getMasks() {
        return this.c;
    }

    public List getOpacityAnimations() {
        return this.b;
    }
}

