package I2;

import android.content.Context;
import android.content.res.AssetFileDescriptor;

public final class m0 implements Y {
    public final Context a;

    public m0(Context context0) {
        super();
        this.a = context0;
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        X x0 = h00.build(Integer.class, AssetFileDescriptor.class);
        return new o0(this.a, x0);
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

