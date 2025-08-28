package J2;

import D2.r;
import E2.b;
import E2.e;
import I2.W;
import I2.X;
import V2.d;
import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.h0;

public final class f implements X {
    public final Context a;

    public f(Context context0) {
        super();
        this.a = context0.getApplicationContext();
    }

    public W buildLoadData(Uri uri0, int v, int v1, r r0) {
        if(b.isThumbnailSize(v, v1)) {
            Long long0 = (Long)r0.get(h0.TARGET_FRAME);
            return long0 == null || ((long)long0) != -1L ? null : new W(new d(uri0), e.buildVideoFetcher(this.a, uri0));
        }
        return null;
    }

    @Override  // I2.X
    public W buildLoadData(Object object0, int v, int v1, r r0) {
        return this.buildLoadData(((Uri)object0), v, v1, r0);
    }

    public boolean handles(Uri uri0) {
        return b.isMediaStoreVideoUri(uri0);
    }

    @Override  // I2.X
    public boolean handles(Object object0) {
        return this.handles(((Uri)object0));
    }
}

