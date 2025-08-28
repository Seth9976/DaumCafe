package J2;

import I2.X;
import I2.Y;
import I2.h0;
import android.content.Context;

public final class e implements Y {
    public final Context a;

    public e(Context context0) {
        super();
        this.a = context0;
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        return new f(this.a);
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

