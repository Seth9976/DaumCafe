package C2;

import D2.r;
import I2.I;
import I2.W;
import I2.X;
import okhttp3.q;

public final class d implements X {
    public final q a;

    public d(q q0) {
        super();
        this.a = q0;
    }

    public W buildLoadData(I i0, int v, int v1, r r0) {
        return new W(i0, new b(this.a, i0));
    }

    @Override  // I2.X
    public W buildLoadData(Object object0, int v, int v1, r r0) {
        return this.buildLoadData(((I)object0), v, v1, r0);
    }

    public boolean handles(I i0) {
        return true;
    }

    @Override  // I2.X
    public boolean handles(Object object0) {
        return this.handles(((I)object0));
    }
}

