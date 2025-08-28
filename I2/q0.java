package I2;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;

public final class q0 implements Y {
    public q0() {
        super();
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        return new t0(h00.build(Uri.class, AssetFileDescriptor.class));
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

