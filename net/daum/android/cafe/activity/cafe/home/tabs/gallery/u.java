package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import ac.d;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.P;
import net.daum.android.cafe.activity.cafe.q;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.photogallery.PhotoGallery;
import net.daum.android.cafe.util.f;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import sc.a;
import sc.c;

public final class u extends CafeStateViewModel implements a {
    public static final int $stable = 8;
    public final r r;
    public long s;
    public final X t;
    public final HashMap u;
    public final d v;
    public final d w;
    public final d x;
    public final d y;
    public final int z;

    public u(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super(null, 1, null);
        Object object0 = r00.get("GRPCODE");
        A.checkNotNull(object0);
        r r0 = new r(((String)object0));
        this.r = r0;
        this.s = System.currentTimeMillis();
        this.t = new X();
        this.u = new HashMap();
        this.v = new d();
        this.w = new d();
        this.x = new d();
        this.y = new d();
        r0.load(new s(this, 2), new s(this, 3), true);
        this.z = -1;
    }

    public final d getErrorLayoutTypeEvent() {
        return this.y;
    }

    public final X getGalleryLiveData() {
        return this.t;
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
        s s0 = new s(this, 0);
        s s1 = new s(this, 1);
        r.load$default(this.r, s0, s1, false, 4, null);
    }

    @Override  // sc.a
    public void moreBlockMapThenUpdate(List list0, List list1) {
        A.checkNotNullParameter(list0, "moreList");
        A.checkNotNullParameter(list1, "articleListForUpdate");
        c.INSTANCE.moreThenUpdate(this.u, list0, list1);
    }

    public final void reloadData() {
        s s0 = new s(this, 2);
        s s1 = new s(this, 3);
        this.r.load(s0, s1, true);
    }

    @Override  // sc.a
    public void removeBlockMapThenUpdate(String s) {
        A.checkNotNullParameter(s, "userId");
        X x0 = this.t;
        PhotoGallery photoGallery0 = (PhotoGallery)x0.getValue();
        if(photoGallery0 == null) {
            photoGallery0 = null;
        }
        else {
            List list0 = photoGallery0.getGallery();
            A.checkNotNullExpressionValue(list0, "getGallery(...)");
            List list1 = i0.flatten(list0);
            c.INSTANCE.removeThenUpdate(this.u, s, list1);
        }
        x0.setValue(photoGallery0);
    }

    public final void setSyncTime(long v) {
        this.s = v;
    }

    public final void sync(LinkedHashMap linkedHashMap0) {
        A.checkNotNullParameter(linkedHashMap0, "linkedHashMap");
        for(Object object0: P.filterAfter(linkedHashMap0, this.s)) {
            q q0 = (q)object0;
            switch(t.$EnumSwitchMapping$0[q0.getType().ordinal()]) {
                case 1: {
                    Article article0 = q0.getNewArticle();
                    A.checkNotNull(article0);
                    this.updateItem(q0.getOriginArticle(), article0);
                    break;
                }
                case 2: {
                    this.reloadData();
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
        PhotoGallery photoGallery0 = (PhotoGallery)x0.getValue();
        if(photoGallery0 == null) {
            photoGallery0 = null;
        }
        else {
            List list0 = photoGallery0.getGallery();
            A.checkNotNullExpressionValue(list0, "getGallery(...)");
            List list1 = i0.flatten(list0);
            c.INSTANCE.updateThenUpdate(this.u, map0, set0, list1);
        }
        x0.setValue(photoGallery0);
    }

    public final void updateItem(Article article0, Article article1) {
        A.checkNotNullParameter(article0, "originArticle");
        A.checkNotNullParameter(article1, "newArticle");
        X x0 = this.t;
        PhotoGallery photoGallery0 = (PhotoGallery)x0.getValue();
        List list0 = photoGallery0 == null ? null : photoGallery0.getGallery();
        if(list0 != null && !list0.isEmpty()) {
            int v = list0.size();
            int v1 = 0;
        alab1:
            while(true) {
                int v2 = this.z;
                if(v1 >= v) {
                    v1 = v2;
                    v4 = v1;
                    break;
                }
                int v3 = ((List)list0.get(v1)).size();
                int v4;
                for(v4 = 0; v4 < v3; ++v4) {
                    if(f.equals(((Article)((List)list0.get(v1)).get(v4)), article0)) {
                        break alab1;
                    }
                }
                ++v1;
            }
            if(v1 != v2 && v4 != v2) {
                ((List)list0.get(v1)).set(v4, article1);
                PhotoGallery photoGallery1 = (PhotoGallery)x0.getValue();
                if(photoGallery1 != null) {
                    photoGallery1.setGallery(list0);
                    x0.postValue(photoGallery1);
                }
            }
        }
    }
}

