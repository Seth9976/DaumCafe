package md;

import U7.l;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;

public final class a implements U7.a {
    public final int b;
    public final l c;
    public final OtablePopularPost d;

    public a(l l0, OtablePopularPost otablePopularPost0, int v) {
        this.b = v;
        this.c = l0;
        this.d = otablePopularPost0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                this.c.invoke(this.d.getPostId());
                return L.INSTANCE;
            }
            case 1: {
                this.c.invoke(this.d);
                return L.INSTANCE;
            }
            default: {
                this.c.invoke(this.d);
                return L.INSTANCE;
            }
        }
    }
}

