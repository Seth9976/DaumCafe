package net.daum.android.cafe.activity.popular.table;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.c;
import net.daum.android.cafe.external.tiara.s;
import net.daum.android.cafe.model.popular.PopularCard;
import net.daum.android.cafe.model.popular.PopularContent;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;
import net.daum.android.cafe.v5.presentation.screen.otable.home.popular.C;

public final class n implements l {
    public final int b;
    public final l c;
    public final net.daum.android.cafe.external.tiara.n d;
    public final int e;
    public final Object f;

    public n(l l0, Object object0, net.daum.android.cafe.external.tiara.n n0, int v, int v1) {
        this.b = v1;
        this.c = l0;
        this.f = object0;
        this.d = n0;
        this.e = v;
        super();
    }

    public n(l l0, net.daum.android.cafe.external.tiara.n n0, PopularCard popularCard0, int v) {
        this.b = 0;
        super();
        this.c = l0;
        this.d = n0;
        this.f = popularCard0;
        this.e = v;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((PopularContent)object0), "it");
                this.c.invoke(((PopularContent)object0));
                TiaraSectionKt.clickCode$default(this.d, Layer.table_post_title, null, null, null, 14, null);
                Long long0 = ((PopularCard)this.f).getContent().getTableId();
                s.clickUserAction$default(this.d, null, Layer.enter_post_view, new c(null, null, null, null, null, null, null, null, null, (long0 == null ? null : long0.toString()), ((PopularCard)this.f).getContent().getPostId(), "popular_list", null, null, String.valueOf(this.e), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB1FF, null), 1, null);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((LatestPost)object0), "it");
                this.c.invoke(((LatestPostItem)this.f));
                c c2 = new c(null, null, null, null, null, null, null, null, null, String.valueOf(((LatestPost)(((LatestPostItem)this.f))).getTableId()), ((LatestPost)(((LatestPostItem)this.f))).getPostId(), "all_table_recent_feed", null, null, String.valueOf(this.e), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB1FF, null);
                s.clickUserAction$default(this.d, null, Layer.enter_post_view, c2, 1, null);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((OcafeShotSearchPost)object0), "it");
                ((net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.c)this.c).invoke(((OcafeShotSearchPost)this.f));
                c c3 = new c(null, null, null, null, null, null, null, null, null, String.valueOf(((OcafeShotSearchPost)this.f).getTableId()), ((OcafeShotSearchPost)this.f).getPostId(), "table_shot_search", null, null, String.valueOf(this.e), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB1FF, null);
                s.clickUserAction$default(this.d, null, Layer.enter_post_view, c3, 1, null);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((String)object0), "it");
                C c0 = new C(((OtablePopularPost)this.f).getPostId());
                this.c.invoke(c0);
                c c1 = new c(null, null, null, null, null, null, null, null, null, String.valueOf(((OtablePopularPost)this.f).getTableId()), ((OtablePopularPost)this.f).getPostId(), "table_popular_feed", null, null, String.valueOf(this.e), null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFB1FF, null);
                s.clickUserAction$default(this.d, null, Layer.enter_post_view, c1, 1, null);
                return L.INSTANCE;
            }
        }
    }
}

