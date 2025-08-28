package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import ac.d;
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
import net.daum.android.cafe.activity.cafe.q;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.util.f;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import sc.a;
import sc.c;

public final class r extends CafeStateViewModel implements a {
    public static final int $stable = 8;
    public final o r;
    public long s;
    public final X t;
    public final HashMap u;
    public final d v;
    public final d w;
    public final d x;
    public final d y;
    public final int z;

    public r(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super(null, 1, null);
        Object object0 = r00.get("GRPCODE");
        A.checkNotNull(object0);
        o o0 = new o(((String)object0));
        this.r = o0;
        this.s = System.currentTimeMillis();
        this.t = new X();
        this.u = new HashMap();
        this.v = new d();
        this.w = new d();
        this.x = new d();
        this.y = new d();
        o0.load(new p(this, 0), new p(this, 1), true);
        this.z = -1;
    }

    public final X getArticlesLiveData() {
        return this.t;
    }

    public final d getErrorLayoutTypeEvent() {
        return this.y;
    }

    public final d getInitLoadingEvent() {
        return this.v;
    }

    public final d getMoreLoadingEvent() {
        return this.w;
    }

    public final d getScrollTopEvent() {
        return this.x;
    }

    public final long getSyncTime() {
        return this.s;
    }

    @Override  // sc.a
    public void initBlockMap(List list0) {
        A.checkNotNullParameter(list0, "initList");
        c.INSTANCE.init(this.u, list0);
    }

    public final void loadNextPage() {
        p p0 = new p(this, 2);
        p p1 = new p(this, 3);
        o.load$default(this.r, p0, p1, false, 4, null);
    }

    @Override  // sc.a
    public void moreBlockMapThenUpdate(List list0, List list1) {
        A.checkNotNullParameter(list0, "moreList");
        A.checkNotNullParameter(list1, "articleListForUpdate");
        c.INSTANCE.moreThenUpdate(this.u, list0, list1);
    }

    public final void reloadData() {
        p p0 = new p(this, 0);
        p p1 = new p(this, 1);
        this.r.load(p0, p1, true);
    }

    @Override  // sc.a
    public void removeBlockMapThenUpdate(String s) {
        A.checkNotNullParameter(s, "userId");
        X x0 = this.t;
        Articles articles0 = (Articles)x0.getValue();
        if(articles0 == null) {
            articles0 = null;
        }
        else {
            List list0 = articles0.getArticle();
            A.checkNotNullExpressionValue(list0, "getArticle(...)");
            c.INSTANCE.removeThenUpdate(this.u, s, list0);
        }
        x0.setValue(articles0);
    }

    public final void removeItem(Article article0) {
        A.checkNotNullParameter(article0, "article");
        X x0 = this.t;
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
            int v2 = this.z;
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
        this.s = v;
    }

    public final void sync(LinkedHashMap linkedHashMap0) {
        A.checkNotNullParameter(linkedHashMap0, "linkedHashMap");
        for(Object object0: P.filterAfter(linkedHashMap0, this.s)) {
            q q0 = (q)object0;
            switch(net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.q.$EnumSwitchMapping$0[q0.getType().ordinal()]) {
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
        this.s = System.currentTimeMillis();
    }

    @Override  // sc.a
    public void updateBlockMapThenUpdate(Map map0, Set set0) {
        A.checkNotNullParameter(map0, "blockMap");
        A.checkNotNullParameter(set0, "unblockSet");
        X x0 = this.t;
        Articles articles0 = (Articles)x0.getValue();
        if(articles0 == null) {
            articles0 = null;
        }
        else {
            List list0 = articles0.getArticle();
            A.checkNotNullExpressionValue(list0, "getArticle(...)");
            c.INSTANCE.updateThenUpdate(this.u, map0, set0, list0);
        }
        x0.setValue(articles0);
    }

    public final void updateItem(Article article0, Article article1) {
        A.checkNotNullParameter(article0, "originArticle");
        A.checkNotNullParameter(article1, "newArticle");
        X x0 = this.t;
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
                int v2 = this.z;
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

