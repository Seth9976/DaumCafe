package P2;

import D2.r;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.X;
import com.bumptech.glide.load.engine.bitmap_recycle.d;

public final class c implements e {
    public final d a;
    public final e b;
    public final e c;

    public c(d d0, e e0, e e1) {
        super();
        this.a = d0;
        this.b = e0;
        this.c = e1;
    }

    @Override  // P2.e
    public X transcode(X x0, r r0) {
        Drawable drawable0 = (Drawable)x0.get();
        if(drawable0 instanceof BitmapDrawable) {
            com.bumptech.glide.load.resource.bitmap.e e0 = com.bumptech.glide.load.resource.bitmap.e.obtain(((BitmapDrawable)drawable0).getBitmap(), this.a);
            return this.b.transcode(e0, r0);
        }
        return drawable0 instanceof O2.e ? this.c.transcode(x0, r0) : null;
    }
}

