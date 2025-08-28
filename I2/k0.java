package I2;

import android.content.res.Resources;

public final class k0 implements Y {
    public final Resources a;

    public k0(Resources resources0) {
        super();
        this.a = resources0;
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        w0 w00 = w0.getInstance();
        return new l0(this.a, w00);
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

