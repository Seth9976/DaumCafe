package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import U7.a;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.Notice;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem;

public final class x implements a {
    public final int b;
    public final l c;
    public final LatestPostItem d;

    public x(l l0, LatestPostItem latestPostItem0, int v) {
        this.b = v;
        this.c = l0;
        this.d = latestPostItem0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                net.daum.android.cafe.v5.presentation.screen.otable.home.latest.l l0 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.l(((LatestPost)this.d).getAuthorId());
                this.c.invoke(l0);
                return L.INSTANCE;
            }
            case 1: {
                i i0 = new i(((LatestPost)this.d));
                this.c.invoke(i0);
                return L.INSTANCE;
            }
            default: {
                h h0 = new h(((Notice)this.d).getNoticePost().getPostId());
                this.c.invoke(h0);
                return L.INSTANCE;
            }
        }
    }
}

