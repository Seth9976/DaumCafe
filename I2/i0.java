package I2;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;

public final class i0 implements Y {
    public final Resources a;

    public i0(Resources resources0) {
        super();
        this.a = resources0;
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        X x0 = h00.build(Uri.class, AssetFileDescriptor.class);
        return new l0(this.a, x0);
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

