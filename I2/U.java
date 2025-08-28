package I2;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources.Theme;
import android.content.res.Resources;

public final class u implements Y, y {
    public final Context a;

    public u(Context context0) {
        super();
        this.a = context0;
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        return new z(this.a, this);
    }

    public void close(AssetFileDescriptor assetFileDescriptor0) {
        assetFileDescriptor0.close();
    }

    @Override  // I2.y
    public void close(Object object0) {
        this.close(((AssetFileDescriptor)object0));
    }

    @Override  // I2.y
    public Class getDataClass() {
        return AssetFileDescriptor.class;
    }

    public AssetFileDescriptor open(Resources.Theme resources$Theme0, Resources resources0, int v) {
        return resources0.openRawResourceFd(v);
    }

    @Override  // I2.y
    public Object open(Resources.Theme resources$Theme0, Resources resources0, int v) {
        return this.open(resources$Theme0, resources0, v);
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

