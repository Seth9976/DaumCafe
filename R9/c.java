package r9;

import Ld.d;
import U7.l;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import h9.o;
import h9.r;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.articlelist.read.b;
import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.adpater.ImageGridArticleListAdapter.ItemType;
import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.m;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.CafeInfo;
import y9.a;

public final class c extends b {
    public static final int $stable = 8;
    public final a c;
    public final l d;
    public final q9.b e;
    public final ArrayList f;
    public boolean g;
    public boolean h;
    public CafeInfo i;

    public c(a a0, l l0, q9.b b0) {
        A.checkNotNullParameter(a0, "onArticleClickListener");
        A.checkNotNullParameter(l0, "onUnBlockClickListener");
        A.checkNotNullParameter(b0, "moreLoadListener");
        super();
        this.c = a0;
        this.d = l0;
        this.e = b0;
        this.f = new ArrayList();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        int v = 0;
        int v1 = this.f.size() + (this.f.size() <= 0 || !this.h ? 0 : 1);
        if(v1 > 0 && this.f.size() % 2 == 0 && this.h) {
            v = 1;
        }
        return v1 + v;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        ArrayList arrayList0 = this.f;
        if(arrayList0.size() > 0 && v < arrayList0.size()) {
            Article article0 = (Article)arrayList0.get(v);
            article0.setMode("2");
            article0.setCafeInfo(this.i);
            A.checkNotNull(article0);
            if(v == 0) {
                return article0.isBlocked() ? ImageGridArticleListAdapter.ItemType.HeaderBlock.ordinal() : ImageGridArticleListAdapter.ItemType.Header.ordinal();
            }
            return article0.isBlocked() ? ImageGridArticleListAdapter.ItemType.Block.ordinal() : ImageGridArticleListAdapter.ItemType.Article.ordinal();
        }
        return arrayList0.size() % 2 != 0 || v != arrayList0.size() ? ImageGridArticleListAdapter.ItemType.MoreLoading.ordinal() : ImageGridArticleListAdapter.ItemType.Holder.ordinal();
    }

    public final boolean getMoreItemRetryMode() {
        return this.g;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        Article article0;
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof o) {
            ArrayList arrayList0 = this.f;
            if(v < arrayList0.size()) {
                article0 = (Article)arrayList0.get(v);
                article0.setMode("2");
                article0.setCafeInfo(this.i);
            }
            else {
                article0 = null;
            }
            if(article0 != null) {
                ((o)z10).bind(article0, v);
                return;
            }
            ((o)z10).clear();
            return;
        }
        if(z10 instanceof d) {
            ((d)z10).bind(this.g);
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        Context context0 = viewGroup0.getContext();
        ImageGridArticleListAdapter.ItemType imageGridArticleListAdapter$ItemType0 = ImageGridArticleListAdapter.ItemType.Companion.getType(v);
        switch(r9.b.$EnumSwitchMapping$0[imageGridArticleListAdapter$ItemType0.ordinal()]) {
            case 1: 
            case 2: 
            case 3: {
                A.checkNotNull(context0);
                m m0 = new m(context0);
                m0.setOnClickListenerFromArticleListAdapter(this.c);
                r r0 = new r(m0);
                this.attachReadExecutor(r0);
                return r0;
            }
            case 4: 
            case 5: {
                return imageGridArticleListAdapter$ItemType0 == ImageGridArticleListAdapter.ItemType.HeaderBlock ? s9.c.Companion.create(viewGroup0, this.d, true) : s9.c.Companion.create(viewGroup0, this.d, false);
            }
            case 6: {
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d d0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d(this, 12);
                return Ld.c.create$default(d.Companion, viewGroup0, true, d0, null, 8, null);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void setData(Articles articles0) {
        A.checkNotNullParameter(articles0, "articles");
        this.f.clear();
        this.h = true;
        Collection collection0 = articles0.getArticle();
        this.f.addAll(collection0);
        this.i = articles0.getCafeInfo();
        this.notifyDataSetChanged();
    }

    public final void setMoreItemRetryMode(boolean z) {
        this.g = z;
    }

    public final void setMoreItems(boolean z) {
        if(this.h && !z) {
            this.notifyItemRemoved(this.getItemCount() - 1);
        }
        this.h = z;
    }
}

