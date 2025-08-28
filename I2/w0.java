package I2;

import D2.r;
import V2.d;

public final class w0 implements X {
    public static final w0 a;

    static {
        w0.a = new w0();
    }

    @Deprecated
    public w0() {
        super();
    }

    @Override  // I2.X
    public W buildLoadData(Object object0, int v, int v1, r r0) {
        return new W(new d(object0), new v0(object0));
    }

    public static w0 getInstance() {
        return w0.a;
    }

    @Override  // I2.X
    public boolean handles(Object object0) {
        return true;
    }
}

