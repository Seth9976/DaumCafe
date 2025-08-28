package J2;

import I2.I;
import I2.X;
import I2.Y;
import I2.h0;
import java.io.InputStream;

public final class l implements Y {
    public l() {
        super();
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        return new m(h00.build(I.class, InputStream.class));
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

