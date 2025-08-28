package coil.fetch;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import coil.request.p;
import coil.util.q;
import coil.util.s;
import kotlin.coroutines.d;

public final class j implements n {
    public final Drawable a;
    public final p b;

    public j(Drawable drawable0, p p0) {
        super();
        this.a = drawable0;
        this.b = p0;
    }

    @Override  // coil.fetch.n
    public Object fetch(d d0) {
        Drawable drawable0 = this.a;
        boolean z = q.isVector(drawable0);
        if(z) {
            Bitmap bitmap0 = s.INSTANCE.convertToBitmap(this.a, this.b.getConfig(), this.b.getSize(), this.b.getScale(), this.b.getAllowInexactSize());
            drawable0 = new BitmapDrawable(this.b.getContext().getResources(), bitmap0);
        }
        return new k(drawable0, z, DataSource.MEMORY);
    }
}

