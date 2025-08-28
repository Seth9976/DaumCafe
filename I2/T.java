package I2;

import D2.r;
import V2.d;

public final class t implements X {
    public final p a;

    public t(p p0) {
        super();
        this.a = p0;
    }

    @Override  // I2.X
    public W buildLoadData(Object object0, int v, int v1, r r0) {
        return new W(new d(object0), new q(object0.toString(), this.a));
    }

    @Override  // I2.X
    public boolean handles(Object object0) {
        return object0.toString().startsWith("data:image");
    }
}

