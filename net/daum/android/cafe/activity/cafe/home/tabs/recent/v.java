package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import U7.l;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import h9.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.A;
import l9.c;
import net.daum.android.cafe.activity.cafe.articlelist.read.b;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.widget.placeholder.PlaceHolderDummyArticle;
import y9.a;

public final class v extends b {
    public static final int $stable = 0;
    public static final p Companion = null;
    public static final int NOTICE_HEADER_COUNT = 1;
    public final a c;
    public final l d;
    public final ArrayList e;
    public CafeInfo f;
    public boolean g;

    static {
        v.Companion = new p(null);
        v.$stable = 8;
    }

    public v(a a0, l l0) {
        A.checkNotNullParameter(a0, "onArticleClickListener");
        A.checkNotNullParameter(l0, "onUpdateVisibleNoticeCount");
        super();
        this.c = a0;
        this.d = l0;
        this.e = new ArrayList();
        this.g = true;
    }

    public final void clear() {
        this.e.clear();
        this.notifyDataSetChanged();
    }

    public final Article getItem(int v) {
        Article article0 = (Article)this.e.get(v);
        if(article0 != null) {
            article0.setMode("M");
        }
        if(article0 != null) {
            article0.setCafeInfo(this.f);
        }
        return article0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        int v = this.e.size();
        if(v == 0) {
            return 0;
        }
        return this.g ? v : 1;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        if(PlaceHolderDummyArticle.isPlaceHolder(this.getItem(v))) {
            return RecentNoticeListAdapter.ItemType.PlaceHolder.ordinal();
        }
        return v == 0 ? RecentNoticeListAdapter.ItemType.NoticeHeader.ordinal() : RecentNoticeListAdapter.ItemType.Notice.ordinal();
    }

    public final boolean isNoticeExpanded() {
        return this.g;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        ArrayList arrayList0 = this.e;
        if(z10 instanceof r) {
            Article article0 = (Article)arrayList0.get(v);
            if(article0 != null) {
                ((r)z10).bind(article0, v);
            }
        }
        else if(z10 instanceof t) {
            Article article1 = (Article)arrayList0.get(v);
            if(article1 != null) {
                ((t)z10).bind(article1, this.g);
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        z1 z10;
        A.checkNotNullParameter(viewGroup0, "parent");
        Context context0 = viewGroup0.getContext();
        switch(u.$EnumSwitchMapping$0[RecentNoticeListAdapter.ItemType.Companion.getType(v).ordinal()]) {
            case 1: {
                A.checkNotNull(context0);
                z10 = new t(new n(context0), new o(this, 0));
                break;
            }
            case 2: {
                c c0 = new c(context0);
                c0.setOnArticleClickListener(this.c);
                z10 = new r(c0);
                break;
            }
            default: {
                z10 = new q(new Hd.b(context0));
            }
        }
        this.attachReadExecutor(z10);
        return z10;
    }

    public final void setCafeInfo(CafeInfo cafeInfo0) {
        this.f = cafeInfo0;
    }

    public final void setNotice(List list0) {
        Article article1;
        A.checkNotNullParameter(list0, "notice");
        if(list0.isEmpty()) {
            return;
        }
        ArrayList arrayList0 = this.e;
        arrayList0.clear();
        arrayList0.addAll(list0);
        ArrayList arrayList1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        boolean z1 = false;
        boolean z2 = false;
        for(Object object0: list0) {
            Article article0 = (Article)object0;
            if(article0 != null) {
                if(article0.getMustreadnoti()) {
                    arrayList1.add(article0);
                    if(article0.isNewArticle()) {
                        z = true;
                    }
                    z2 = true;
                }
                if(article0.isNewArticle()) {
                    arrayList2.add(article0);
                    z1 = true;
                }
            }
        }
        if(z) {
            article1 = (Article)arrayList1.get(0);
        }
        else {
            article1 = z1 ? ((Article)arrayList2.get(new Random().nextInt(arrayList2.size()))) : ((Article)(z2 ? arrayList1.get(0) : list0.get(new Random().nextInt(list0.size()))));
        }
        arrayList0.add(0, article1);
    }

    public final void setNoticeExpanded(boolean z) {
        this.g = z;
        int v = this.e.size();
        if(v == 0) {
            v = 0;
        }
        else if(!this.g) {
            v = 1;
        }
        this.d.invoke(v);
        this.notifyDataSetChanged();
    }
}

