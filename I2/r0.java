package I2;

import android.net.Uri;
import android.os.ParcelFileDescriptor;

public final class r0 implements Y {
    public r0() {
        super();
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        return new t0(h00.build(Uri.class, ParcelFileDescriptor.class));
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

