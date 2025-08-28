package coil.fetch;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import coil.decode.DataSource;
import coil.request.p;

public final class d implements n {
    public final Bitmap a;
    public final p b;

    public d(Bitmap bitmap0, p p0) {
        super();
        this.a = bitmap0;
        this.b = p0;
    }

    @Override  // coil.fetch.n
    public Object fetch(kotlin.coroutines.d d0) {
        return new k(new BitmapDrawable(this.b.getContext().getResources(), this.a), false, DataSource.MEMORY);
    }
}

