package r2;

import java.util.Collections;
import java.util.List;
import o2.f;
import o2.r;
import x2.a;
import x2.d;

public final class g extends p {
    public g(List list0) {
        super(list0);
    }

    public g(d d0) {
        super(Collections.singletonList(new a(d0)));
    }

    @Override  // r2.p
    public f createAnimation() {
        return new r(this.a);
    }

    @Override  // r2.p
    public List getKeyframes() {
        return super.getKeyframes();
    }

    @Override  // r2.p
    public boolean isStatic() {
        return super.isStatic();
    }

    @Override  // r2.p
    public String toString() {
        return super.toString();
    }
}

