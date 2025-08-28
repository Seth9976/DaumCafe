package I2;

import android.content.Context;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import java.io.InputStream;

public final class w implements Y, y {
    public final Context a;

    public w(Context context0) {
        super();
        this.a = context0;
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        return new z(this.a, this);
    }

    public void close(InputStream inputStream0) {
        inputStream0.close();
    }

    @Override  // I2.y
    public void close(Object object0) {
        this.close(((InputStream)object0));
    }

    @Override  // I2.y
    public Class getDataClass() {
        return InputStream.class;
    }

    public InputStream open(Resources.Theme resources$Theme0, Resources resources0, int v) {
        return resources0.openRawResource(v);
    }

    @Override  // I2.y
    public Object open(Resources.Theme resources$Theme0, Resources resources0, int v) {
        return this.open(resources$Theme0, resources0, v);
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

