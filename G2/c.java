package g2;

import android.net.Uri;
import coil.request.p;
import coil.util.q;
import kotlin.jvm.internal.A;

public final class c implements b {
    public c() {
        super();
    }

    // 去混淆评级： 低(20)
    public String key(Uri uri0, p p0) {
        return A.areEqual(uri0.getScheme(), "android.resource") ? uri0 + '-' + q.getNightMode(p0.getContext().getResources().getConfiguration()) : uri0.toString();
    }

    @Override  // g2.b
    public String key(Object object0, p p0) {
        return this.key(((Uri)object0), p0);
    }
}

