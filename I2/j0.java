package I2;

import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;

public final class j0 implements Y {
    public final Resources a;

    public j0(Resources resources0) {
        super();
        this.a = resources0;
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        X x0 = h00.build(Uri.class, InputStream.class);
        return new l0(this.a, x0);
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

