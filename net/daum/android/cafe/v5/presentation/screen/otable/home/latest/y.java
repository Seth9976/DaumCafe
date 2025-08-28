package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.result.post.D;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.c;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.external.tiara.s;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.p;

public final class y implements l {
    public final int b;
    public final l c;
    public final n d;
    public final int e;

    public y(l l0, n n0, int v, int v1) {
        this.b = v1;
        this.c = l0;
        this.d = n0;
        this.e = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((D)object0), "it");
            p p0 = new p(((D)object0));
            this.c.invoke(p0);
            c c0 = new c(null, null, null, null, null, null, null, null, null, String.valueOf(((D)object0).getTableId()), ((D)object0).getPostId(), "table_search", null, null, String.valueOf(this.e), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB1FF, null);
            s.clickUserAction$default(this.d, null, Layer.enter_post_view, c0, 1, null);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((LatestPost)object0), "it");
        j j0 = new j(((LatestPost)object0));
        this.c.invoke(j0);
        c c1 = new c(null, null, null, null, null, null, null, null, null, String.valueOf(((LatestPost)object0).getTableId()), ((LatestPost)object0).getPostId(), "table_recent_feed", null, null, String.valueOf(this.e), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB1FF, null);
        s.clickUserAction$default(this.d, null, Layer.enter_post_view, c1, 1, null);
        return L.INSTANCE;
    }
}

