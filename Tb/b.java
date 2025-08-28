package tb;

import T2.n;
import U7.a;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.h;

public final class b implements h {
    public final a b;
    public final a c;
    public final a d;

    public b(a a0, a a1, a a2) {
        super();
        this.b = a0;
        this.c = a1;
        this.d = a2;
    }

    @Override  // com.bumptech.glide.request.h
    public boolean onLoadFailed(GlideException glideException0, Object object0, n n0, boolean z) {
        a a0 = this.b;
        if(a0 != null) {
            a0.invoke();
        }
        a a1 = this.c;
        if(a1 != null) {
            a1.invoke();
        }
        return false;
    }

    public boolean onResourceReady(Drawable drawable0, Object object0, n n0, DataSource dataSource0, boolean z) {
        a a0 = this.d;
        if(a0 != null) {
            a0.invoke();
        }
        a a1 = this.c;
        if(a1 != null) {
            a1.invoke();
        }
        return false;
    }

    @Override  // com.bumptech.glide.request.h
    public boolean onResourceReady(Object object0, Object object1, n n0, DataSource dataSource0, boolean z) {
        return this.onResourceReady(((Drawable)object0), object1, n0, dataSource0, z);
    }
}

