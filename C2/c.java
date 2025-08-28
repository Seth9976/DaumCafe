package C2;

import I2.X;
import I2.Y;
import I2.h0;
import okhttp3.q;
import okhttp3.t0;

public final class c implements Y {
    public final q a;
    public static volatile t0 b;

    public c() {
        if(c.b == null) {
            Class class0 = c.class;
            __monitor_enter(class0);
            try {
                if(c.b == null) {
                    c.b = new t0();
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        this(c.b);
    }

    public c(q q0) {
        super();
        this.a = q0;
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        return new d(this.a);
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

