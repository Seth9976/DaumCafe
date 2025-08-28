package tb;

import T2.n;
import U7.l;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.h;
import java.io.File;

public final class a implements h {
    public final l b;

    public a(l l0) {
        super();
        this.b = l0;
    }

    @Override  // com.bumptech.glide.request.h
    public boolean onLoadFailed(GlideException glideException0, Object object0, n n0, boolean z) {
        return false;
    }

    public boolean onResourceReady(File file0, Object object0, n n0, DataSource dataSource0, boolean z) {
        this.b.invoke(file0);
        return true;
    }

    @Override  // com.bumptech.glide.request.h
    public boolean onResourceReady(Object object0, Object object1, n n0, DataSource dataSource0, boolean z) {
        return this.onResourceReady(((File)object0), object1, n0, dataSource0, z);
    }
}

