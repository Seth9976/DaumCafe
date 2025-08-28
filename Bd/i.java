package bd;

import U7.a;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.OtableExploreNewPostItem;

public final class i implements a {
    public final int b;
    public final l c;
    public final OtableExploreNewPostItem d;

    public i(l l0, OtableExploreNewPostItem otableExploreNewPostItem0, int v) {
        this.b = v;
        this.c = l0;
        this.d = otableExploreNewPostItem0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.invoke(this.d);
            return L.INSTANCE;
        }
        this.c.invoke(this.d);
        return L.INSTANCE;
    }
}

