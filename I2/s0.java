package I2;

import android.net.Uri;
import java.io.InputStream;

public final class s0 implements Y {
    public s0() {
        super();
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        return new t0(h00.build(Uri.class, InputStream.class));
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

