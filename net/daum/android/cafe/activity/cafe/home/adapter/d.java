package net.daum.android.cafe.activity.cafe.home.adapter;

import U7.l;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import h9.o;
import h9.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.articlelist.read.b;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.widget.placeholder.PlaceHolderDummyArticle;
import y9.a;

public final class d extends b {
    public static final int $stable = 8;
    public final String c;
    public final a d;
    public final l e;
    public final ArrayList f;
    public CafeInfo g;

    public d(String s, a a0, l l0) {
        A.checkNotNullParameter(s, "boardType");
        A.checkNotNullParameter(a0, "onArticleClickListener");
        A.checkNotNullParameter(l0, "onUnBlockClickListener");
        super();
        this.c = s;
        this.d = a0;
        this.e = l0;
        this.f = new ArrayList();
    }

    public final void clear() {
        this.f.clear();
        this.notifyDataSetChanged();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.f.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        Article article0 = (Article)this.f.get(v);
        article0.setMode(this.c);
        article0.setCafeInfo(this.g);
        if(PlaceHolderDummyArticle.isPlaceHolder(article0)) {
            return CafeHomeArticleListAdapter.ItemType.PLACE_HOLDER.ordinal();
        }
        return article0.isBlocked() ? CafeHomeArticleListAdapter.ItemType.BLOCK.ordinal() : CafeHomeArticleListAdapter.ItemType.ARTICLE.ordinal();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof o) {
            Article article0 = (Article)this.f.get(v);
            article0.setMode(this.c);
            article0.setCafeInfo(this.g);
            ((o)z10).bind(article0, v);
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        z1 z10;
        A.checkNotNullParameter(viewGroup0, "parent");
        Context context0 = viewGroup0.getContext();
        switch(c.$EnumSwitchMapping$0[CafeHomeArticleListAdapter.ItemType.Companion.getType(v).ordinal()]) {
            case 1: {
                A.checkNotNull(context0);
                l9.b b0 = new l9.b(context0);
                b0.setOnArticleClickListener(this.d);
                z10 = new net.daum.android.cafe.activity.cafe.home.adapter.a(b0);
                break;
            }
            case 2: {
                z10 = o9.b.Companion.create(viewGroup0, this.e);
                break;
            }
            case 3: {
                z10 = new q(new Hd.b(context0));
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        this.attachReadExecutor(z10);
        return z10;
    }

    public final void setArticles(List list0) {
        A.checkNotNullParameter(list0, "initItems");
        this.f.clear();
        this.f.addAll(list0);
        this.notifyDataSetChanged();
    }

    public final void setCafeInfo(CafeInfo cafeInfo0) {
        this.g = cafeInfo0;
    }
}

