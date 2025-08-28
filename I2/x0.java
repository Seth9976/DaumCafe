package I2;

import android.content.ContentResolver;
import android.net.Uri;
import com.bumptech.glide.load.data.a;
import com.bumptech.glide.load.data.e;

public final class x0 implements Y, z0 {
    public final ContentResolver a;

    public x0(ContentResolver contentResolver0) {
        super();
        this.a = contentResolver0;
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        return new B0(this);
    }

    @Override  // I2.z0
    public e build(Uri uri0) {
        return new a(this.a, uri0);
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

