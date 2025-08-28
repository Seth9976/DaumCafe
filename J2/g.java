package J2;

import I2.X;
import I2.Y;
import I2.h0;
import android.content.Context;
import android.net.Uri;
import java.io.File;

public abstract class g implements Y {
    public final Context a;
    public final Class b;

    public g(Context context0, Class class0) {
        super();
        this.a = context0;
        this.b = class0;
    }

    @Override  // I2.Y
    public final X build(h0 h00) {
        X x0 = h00.build(File.class, this.b);
        X x1 = h00.build(Uri.class, this.b);
        return new k(this.a, x0, x1, this.b);
    }

    @Override  // I2.Y
    public final void teardown() {
    }
}

