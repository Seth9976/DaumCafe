package net.daum.android.cafe.activity.cafe.home.tabs.best;

import ac.d;
import androidx.lifecycle.D0;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;
import net.daum.android.cafe.activity.cafe.P;
import net.daum.android.cafe.activity.cafe.articlelist.InitLoadingStatus;
import net.daum.android.cafe.activity.cafe.q;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.util.f;
import net.daum.android.cafe.widget.placeholder.PlaceHolderDummyArticle;
import sc.a;
import sc.c;

public final class m extends D0 implements a {
    public static final int $stable = 8;
    public final j e;
    public long f;
    public final X g;
    public final HashMap h;
    public final d i;
    public final d j;
    public final d k;
    public final d l;
    public final int m;

    public m(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super();
        Object object0 = r00.get("GRPCODE");
        A.checkNotNull(object0);
        this.e = new j(((String)object0));
        this.f = System.currentTimeMillis();
        this.g = new X();
        this.h = new HashMap();
        this.i = new d();
        this.j = new d();
        this.k = new d();
        this.l = new d();
        this.a();
        this.m = -1;
    }

    public final void a() {
        j j0 = this.e;
        if(j0.needDummyPlaceHolder()) {
            Articles articles0 = PlaceHolderDummyArticle.makePlaceHolders(5);
            A.checkNotNullExpressionValue(articles0, "makePlaceHolders(...)");
            this.b(articles0);
        }
        j0.load(new k(this, 0), new k(this, 1), true);
    }

    public final void b(Articles articles0) {
        this.i.setValue(InitLoadingStatus.Done);
        this.k.call();
        this.g.setValue(articles0);
        List list0 = articles0.getArticle();
        A.checkNotNullExpressionValue(list0, "getArticle(...)");
        this.initBlockMap(list0);
    }

    public final X getArticlesLiveData() {
        return this.g;
    }

    public final d getErrorLayoutTypeEvent() {
        return this.l;
    }

    public final d getInitLoadingEvent() {
        return this.i;
    }

    public final d getMoreLoadingEvent() {
        return this.j;
    }

    public final d getScrollTopEvent() {
        return this.k;
    }

    public final long getSyncTime() {
        return this.f;
    }

    @Override  // sc.a
    public void initBlockMap(List list0) {
        A.checkNotNullParameter(list0, "initList");
        c.INSTANCE.init(this.h, list0);
    }

    public final void loadNextPage() {
        k k0 = new k(this, 2);
        k k1 = new k(this, 3);
        j.load$default(this.e, k0, k1, false, 4, null);
    }

    @Override  // sc.a
    public void moreBlockMapThenUpdate(List list0, List list1) {
        A.checkNotNullParameter(list0, "moreList");
        A.checkNotNullParameter(list1, "articleListForUpdate");
        c.INSTANCE.moreThenUpdate(this.h, list0, list1);
    }

    public final void reloadData() {
        this.a();
    }

    @Override  // sc.a
    public void removeBlockMapThenUpdate(String s) {
        A.checkNotNullParameter(s, "userId");
        X x0 = this.g;
        Articles articles0 = (Articles)x0.getValue();
        if(articles0 == null) {
            articles0 = null;
        }
        else {
            List list0 = articles0.getArticle();
            A.checkNotNullExpressionValue(list0, "getArticle(...)");
            c.INSTANCE.removeThenUpdate(this.h, s, list0);
        }
        x0.setValue(articles0);
    }

    public final void removeItem(Article article0) {
        A.checkNotNullParameter(article0, "article");
        X x0 = this.g;
        Articles articles0 = (Articles)x0.getValue();
        List list0 = null;
        if((articles0 == null ? null : articles0.getArticle()) == null) {
            return;
        }
        Articles articles1 = (Articles)x0.getValue();
        if(articles1 != null) {
            list0 = articles1.getArticle();
        }
        A.checkNotNull(list0, "null cannot be cast to non-null type kotlin.collections.MutableList<net.daum.android.cafe.model.Article>");
        List list1 = M.asMutableList(list0);
        int v = list1.size();
        int v1;
        for(v1 = 0; true; ++v1) {
            int v2 = this.m;
            if(v1 >= v) {
                v1 = v2;
                break;
            }
            if(f.equals(((Article)list1.get(v1)), article0)) {
                break;
            }
        }
        if(v1 == v2) {
            return;
        }
        list1.remove(v1);
        Object object0 = x0.getValue();
        A.checkNotNull(object0);
        ((Articles)object0).setArticle(list1);
        x0.setValue(((Articles)object0));
    }

    public final void setSyncTime(long v) {
        this.f = v;
    }

    public final void sync(LinkedHashMap linkedHashMap0) {
        A.checkNotNullParameter(linkedHashMap0, "linkedHashMap");
        for(Object object0: P.filterAfter(linkedHashMap0, this.f)) {
            q q0 = (q)object0;
            switch(l.$EnumSwitchMapping$0[q0.getType().ordinal()]) {
                case 1: {
                    Article article0 = q0.getNewArticle();
                    A.checkNotNull(article0);
                    this.updateItem(q0.getOriginArticle(), article0);
                    break;
                }
                case 2: {
                    this.removeItem(q0.getOriginArticle());
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        this.f = System.currentTimeMillis();
    }

    @Override  // sc.a
    public void updateBlockMapThenUpdate(Map map0, Set set0) {
        A.checkNotNullParameter(map0, "blockMap");
        A.checkNotNullParameter(set0, "unblockSet");
        X x0 = this.g;
        Articles articles0 = (Articles)x0.getValue();
        if(articles0 == null) {
            articles0 = null;
        }
        else {
            List list0 = articles0.getArticle();
            A.checkNotNullExpressionValue(list0, "getArticle(...)");
            c.INSTANCE.updateThenUpdate(this.h, map0, set0, list0);
        }
        x0.setValue(articles0);
    }

    public final void updateItem(Article article0, Article article1) {
        A.checkNotNullParameter(article0, "originArticle");
        A.checkNotNullParameter(article1, "newArticle");
        X x0 = this.g;
        Articles articles0 = (Articles)x0.getValue();
        List list0 = null;
        if((articles0 == null ? null : articles0.getArticle()) != null) {
            Articles articles1 = (Articles)x0.getValue();
            if(articles1 != null) {
                list0 = articles1.getArticle();
            }
            A.checkNotNull(list0, "null cannot be cast to non-null type kotlin.collections.MutableList<net.daum.android.cafe.model.Article>");
            List list1 = M.asMutableList(list0);
            int v = list1.size();
            int v1;
            for(v1 = 0; true; ++v1) {
                int v2 = this.m;
                if(v1 >= v) {
                    v1 = v2;
                    break;
                }
                if(f.equals(((Article)list1.get(v1)), article0)) {
                    break;
                }
            }
            if(v1 != v2) {
                list1.set(v1, article1);
                Object object0 = x0.getValue();
                A.checkNotNull(object0);
                ((Articles)object0).setArticle(list1);
                x0.setValue(((Articles)object0));
            }
        }
    }
}

