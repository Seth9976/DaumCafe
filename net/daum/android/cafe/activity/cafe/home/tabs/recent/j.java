package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import Ca.b;
import D9.q;
import Hb.e;
import U7.l;
import U7.p;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import m3.k;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Articles;
import v7.N;

public final class j {
    public static final int $stable = 8;
    public final String a;
    public final RetrofitManager b;
    public final e c;
    public Article d;
    public boolean e;
    public boolean f;

    public j(String s) {
        A.checkNotNullParameter(s, "grpCode");
        super();
        this.a = s;
        this.b = new RetrofitManager();
        this.c = v.getCafeApi();
        this.e = true;
    }

    public final void a(Articles articles0) {
        if(articles0.getArticle().size() > 0) {
            List list0 = articles0.getArticle();
            A.checkNotNullExpressionValue(list0, "getArticle(...)");
            this.d = (Article)s0.getOrNull(list0, articles0.getArticle().size() - 1);
            this.e = true;
            return;
        }
        this.d = null;
        this.e = false;
    }

    public final String getGrpCode() {
        return this.a;
    }

    public final void loadFirstPage(p p0, l l0) {
        A.checkNotNullParameter(p0, "onResult");
        A.checkNotNullParameter(l0, "onError");
        this.f = true;
        N n0 = N.zip(this.c.getNotice(this.a), this.c.getRecentArticles(this.a, true, "20"), new k(new b(23), 12));
        A.checkNotNullExpressionValue(n0, "zip(...)");
        q q0 = new q(17, this, p0);
        i i0 = new i(l0, this, 0);
        this.b.subscribe(n0, q0, i0);
    }

    public final void loadNextPage(l l0, l l1) {
        A.checkNotNullParameter(l0, "onArticles");
        A.checkNotNullParameter(l1, "onError");
        if(this.e) {
            Article article0 = this.d;
            if(article0 != null && !this.f) {
                this.f = true;
                A.checkNotNull(article0);
                Article article1 = this.d;
                A.checkNotNull(article1);
                Article article2 = this.d;
                A.checkNotNull(article2);
                N n0 = this.c.getRecentArticles(this.a, true, "20", article0.getFldid(), article1.getDataid(), article2.getRegDttm());
                A.checkNotNullExpressionValue(n0, "getRecentArticles(...)");
                i i0 = new i(this, l0);
                i i1 = new i(l1, this, 2);
                this.b.subscribe(n0, i0, i1);
            }
        }
    }

    public final boolean needDummyPlaceHolder() {
        return this.d == null;
    }
}

