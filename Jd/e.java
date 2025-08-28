package Jd;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.activity.image.r;

public final class e implements a {
    public final int b;
    public final h c;

    public e(h h0, int v) {
        this.b = v;
        this.c = h0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            ((r)this.c.b).onClickDownloadAll();
            this.c.dismiss();
            return L.INSTANCE;
        }
        ((r)this.c.b).onClickDownloadSingle();
        this.c.dismiss();
        return L.INSTANCE;
    }
}

