package I2;

import D2.r;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;

public final class t0 implements X {
    public final X a;

    public t0(X x0) {
        super();
        this.a = x0;
    }

    @Override  // I2.X
    public W buildLoadData(Object object0, int v, int v1, r r0) {
        return this.buildLoadData(((String)object0), v, v1, r0);
    }

    public W buildLoadData(String s, int v, int v1, r r0) {
        Uri uri0;
        if(TextUtils.isEmpty(s)) {
            uri0 = null;
        }
        else if(s.charAt(0) == 0x2F) {
            uri0 = Uri.fromFile(new File(s));
        }
        else {
            Uri uri1 = Uri.parse(s);
            uri0 = uri1.getScheme() == null ? Uri.fromFile(new File(s)) : uri1;
        }
        if(uri0 != null) {
            return this.a.handles(uri0) ? this.a.buildLoadData(uri0, v, v1, r0) : null;
        }
        return null;
    }

    @Override  // I2.X
    public boolean handles(Object object0) {
        return this.handles(((String)object0));
    }

    public boolean handles(String s) {
        return true;
    }
}

