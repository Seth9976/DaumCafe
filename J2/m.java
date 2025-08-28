package J2;

import D2.r;
import I2.I;
import I2.W;
import I2.X;
import java.net.URL;

public final class m implements X {
    public final X a;

    public m(X x0) {
        super();
        this.a = x0;
    }

    @Override  // I2.X
    public W buildLoadData(Object object0, int v, int v1, r r0) {
        return this.buildLoadData(((URL)object0), v, v1, r0);
    }

    public W buildLoadData(URL uRL0, int v, int v1, r r0) {
        I i0 = new I(uRL0);
        return this.a.buildLoadData(i0, v, v1, r0);
    }

    @Override  // I2.X
    public boolean handles(Object object0) {
        return this.handles(((URL)object0));
    }

    public boolean handles(URL uRL0) {
        return true;
    }
}

