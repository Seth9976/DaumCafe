package I2;

import android.content.Context;
import java.io.InputStream;

public final class n0 implements Y {
    public final Context a;

    public n0(Context context0) {
        super();
        this.a = context0;
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        X x0 = h00.build(Integer.class, InputStream.class);
        return new o0(this.a, x0);
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

