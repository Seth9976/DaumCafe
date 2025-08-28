package h9;

import U7.l;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import l9.e;
import l9.h;
import net.daum.android.cafe.activity.cafe.articlelist.adapter.BoardArticleListAdapter.ItemType;
import net.daum.android.cafe.activity.cafe.articlelist.read.b;
import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.m;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleState;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import s9.c;
import y9.a;

public final class g extends b {
    public static final int $stable = 8;
    public final a c;
    public final y9.b d;
    public final l e;
    public final ArrayList f;
    public CafeInfo g;
    public Board h;
    public Member i;
    public boolean j;
    public boolean k;
    public boolean l;

    public g(a a0, y9.b b0, l l0) {
        A.checkNotNullParameter(a0, "onArticleClickListener");
        A.checkNotNullParameter(b0, "onArticleLongClickListener");
        A.checkNotNullParameter(l0, "onUnBlockClickListener");
        super();
        this.c = a0;
        this.d = b0;
        this.e = l0;
        this.f = new ArrayList();
    }

    public final void clear() {
        this.f.clear();
    }

    public final Article getArticle(int v) {
        Object object0 = this.f.get(v);
        A.checkNotNullExpressionValue(object0, "get(...)");
        ((Article)object0).setCafeInfo(this.g);
        ((Article)object0).setBoard(this.h);
        ((Article)object0).setMember(this.i);
        return (Article)object0;
    }

    public final ArrayList getArticles() {
        return this.f;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.f.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        Board board0 = this.h;
        if(this.l) {
            if(board0 != null && board0.isAlbumBoard()) {
                return BoardArticleListAdapter.ItemType.AlbumPlaceHolder.ordinal();
            }
            return board0 == null || !board0.isMemoBoard() ? BoardArticleListAdapter.ItemType.PlaceHolder.ordinal() : BoardArticleListAdapter.ItemType.MemoPlaceHolder.ordinal();
        }
        Object object0 = this.f.get(v);
        A.checkNotNullExpressionValue(object0, "get(...)");
        if(ArticleState.isBlocked(((Article)object0).getBbsdepth())) {
            return BoardArticleListAdapter.ItemType.Blind.ordinal();
        }
        if(board0 != null && board0.isAlbumBoard() && ((Article)object0).isBlocked()) {
            return BoardArticleListAdapter.ItemType.AlbumBlock.ordinal();
        }
        if(((Article)object0).isBlocked()) {
            return BoardArticleListAdapter.ItemType.Block.ordinal();
        }
        if(board0 != null && board0.isAlbumBoard()) {
            return BoardArticleListAdapter.ItemType.Album.ordinal();
        }
        if(board0 != null && board0.isMemoBoard()) {
            return BoardArticleListAdapter.ItemType.Memo.ordinal();
        }
        return board0 == null || !board0.isFanmagazineBoard() ? BoardArticleListAdapter.ItemType.Article.ordinal() : BoardArticleListAdapter.ItemType.FanMagazine.ordinal();
    }

    public final void initBoardWithPlaceholders(Board board0, Articles articles0) {
        A.checkNotNullParameter(articles0, "articles");
        this.h = board0;
        this.l = true;
        Collection collection0 = articles0.getArticle();
        this.f.addAll(collection0);
        this.notifyItemRangeInserted(0, articles0.getArticle().size());
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof o) {
            ((o)z10).bind(this.getArticle(v), v);
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        z1 z10;
        A.checkNotNullParameter(viewGroup0, "parent");
        Context context0 = viewGroup0.getContext();
        int v1 = BoardArticleListAdapter.ItemType.Companion.getType(v).ordinal();
        a a0 = this.c;
        switch(f.$EnumSwitchMapping$0[v1]) {
            case 1: 
            case 2: {
                A.checkNotNull(context0);
                e e0 = new e(context0);
                e0.setOnArticleClickListener(a0);
                z10 = new p(e0, this.j);
                break;
            }
            case 3: {
                A.checkNotNull(context0);
                z10 = new s(new h(context0, a0, this.d), this.i, this.k);
                break;
            }
            case 4: {
                A.checkNotNull(context0);
                m m0 = new m(context0);
                m0.setOnClickListenerFromArticleListAdapter(a0);
                z10 = new r(m0);
                break;
            }
            case 5: {
                z10 = new d(new l9.a(context0));
                break;
            }
            case 6: {
                z10 = o9.b.Companion.create(viewGroup0, this.e);
                break;
            }
            case 7: {
                z10 = s9.b.create$default(c.Companion, viewGroup0, this.e, false, 4, null);
                break;
            }
            case 8: {
                z10 = new t(new Hd.c(context0));
                break;
            }
            case 9: {
                z10 = new h9.a(new Hd.a(context0));
                break;
            }
            case 10: {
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

    public final void setData(List list0) {
        A.checkNotNullParameter(list0, "articleList");
        this.clear();
        this.l = false;
        this.f.addAll(list0);
        this.notifyDataSetChanged();
    }

    public final void setDefaultInfo(CafeInfo cafeInfo0, Board board0, Member member0) {
        A.checkNotNullParameter(cafeInfo0, "cafeInfo");
        this.g = cafeInfo0;
        this.h = board0;
        this.i = member0;
        boolean z = false;
        this.j = board0 == null ? false : board0.isAnonymous();
        Member member1 = this.i;
        if(member1 != null) {
            String s = member1.getRolecode();
            A.checkNotNullExpressionValue(s, "getRolecode(...)");
            if(Integer.parseInt(s) >= 0x1F && A.areEqual(member1.getUserid(), (this.h == null ? null : this.h.getUserid()))) {
                z = true;
            }
        }
        this.k = z;
    }
}

