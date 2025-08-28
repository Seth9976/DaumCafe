package r2;

import java.util.List;
import o2.f;
import o2.p;
import o2.q;
import x2.a;

public final class e implements o {
    public final List a;

    public e(List list0) {
        super();
        this.a = list0;
    }

    @Override  // r2.o
    public f createAnimation() {
        List list0 = this.a;
        return ((a)list0.get(0)).isStatic() ? new q(list0) : new p(list0);
    }

    @Override  // r2.o
    public List getKeyframes() {
        return this.a;
    }

    @Override  // r2.o
    public boolean isStatic() {
        return this.a.size() == 1 && ((a)this.a.get(0)).isStatic();
    }
}

