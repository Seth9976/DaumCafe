package I2;

import M2.e;
import android.content.Context;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

public final class v implements Y, y {
    public final Context a;

    public v(Context context0) {
        super();
        this.a = context0;
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        return new z(this.a, this);
    }

    public void close(Drawable drawable0) {
    }

    @Override  // I2.y
    public void close(Object object0) {
        this.close(((Drawable)object0));
    }

    @Override  // I2.y
    public Class getDataClass() {
        return Drawable.class;
    }

    public Drawable open(Resources.Theme resources$Theme0, Resources resources0, int v) {
        return e.getDrawable(this.a, v, resources$Theme0);
    }

    @Override  // I2.y
    public Object open(Resources.Theme resources$Theme0, Resources resources0, int v) {
        return this.open(resources$Theme0, resources0, v);
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

