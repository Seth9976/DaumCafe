package net.daum.android.cafe.activity.setting.history.article;

import Ab.r;
import C9.g;
import G7.j;
import ac.d;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import androidx.lifecycle.X;
import bd.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import n1.e;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.db.history.cafearticle.ArticleHistoryItem;
import v7.N;
import y7.c;

public final class k extends D0 {
    public static final int $stable;
    public static final i Companion;
    public final h e;
    public final d f;
    public final X g;
    public static final J0 h;

    static {
        k.Companion = new i(null);
        k.$stable = 8;
        e e0 = new e();
        a a0 = new a(29);
        e0.addInitializer(G.getOrCreateKotlinClass(k.class), a0);
        k.h = e0.build();
    }

    public k(h h0) {
        A.checkNotNullParameter(h0, "historyArticleRepository");
        super();
        this.e = h0;
        this.f = new d();
        this.g = new X();
        N.fromCallable(new r(this, 8)).subscribeOn(j.io()).observeOn(c.mainThread()).subscribe(new g(new o(this, 23), 22), new Bd.d(new a(28), 6));
    }

    public static final J0 access$getFactory$cp() {
        return k.h;
    }

    public final void deleteReadArticle(int v) {
        ArrayList arrayList0;
        X x0 = this.g;
        List list0 = (List)x0.getValue();
        if(list0 != null) {
            ArticleHistoryItem articleHistoryItem0 = (ArticleHistoryItem)list0.get(v);
            if(articleHistoryItem0 != null) {
                long v1 = articleHistoryItem0.getId();
                this.e.deleteArticle(v1);
                List list1 = (List)x0.getValue();
                if(list1 == null) {
                    arrayList0 = null;
                }
                else {
                    arrayList0 = new ArrayList();
                    for(Object object0: list1) {
                        if(((ArticleHistoryItem)object0).getId() != v1) {
                            arrayList0.add(object0);
                        }
                    }
                }
                x0.postValue(arrayList0);
            }
        }
    }

    public final X getArticles() {
        return this.g;
    }

    public final d getShowArticleEvent() {
        return this.f;
    }

    public final void onClickItem(int v) {
        List list0 = (List)this.g.getValue();
        if(list0 != null) {
            ArticleHistoryItem articleHistoryItem0 = (ArticleHistoryItem)list0.get(v);
            if(articleHistoryItem0 != null) {
                this.f.postValue(articleHistoryItem0);
            }
        }
    }
}

