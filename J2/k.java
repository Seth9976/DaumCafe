package J2;

import D2.r;
import E2.b;
import I2.W;
import I2.X;
import V2.d;
import android.content.Context;
import android.net.Uri;
import android.os.Build.VERSION;

public final class k implements X {
    public final Context a;
    public final X b;
    public final X c;
    public final Class d;

    public k(Context context0, X x0, X x1, Class class0) {
        super();
        this.a = context0.getApplicationContext();
        this.b = x0;
        this.c = x1;
        this.d = class0;
    }

    public W buildLoadData(Uri uri0, int v, int v1, r r0) {
        return new W(new d(uri0), new j(this.a, this.b, this.c, uri0, v, v1, r0, this.d));
    }

    @Override  // I2.X
    public W buildLoadData(Object object0, int v, int v1, r r0) {
        return this.buildLoadData(((Uri)object0), v, v1, r0);
    }

    public boolean handles(Uri uri0) {
        return Build.VERSION.SDK_INT >= 29 && b.isMediaStoreUri(uri0);
    }

    @Override  // I2.X
    public boolean handles(Object object0) {
        return this.handles(((Uri)object0));
    }
}

