package h9;

import U7.l;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import l9.i;
import net.daum.android.cafe.activity.cafe.articlelist.adapter.BoardNoticeListAdapter.ItemType;
import net.daum.android.cafe.activity.cafe.articlelist.read.b;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.f;
import net.daum.android.cafe.util.setting.SettingManager;
import y9.a;

public final class n extends b {
    public static final int $stable;
    public static final h Companion;
    public final a c;
    public final l d;
    public final ArrayList e;
    public final ArrayList f;
    public CafeInfo g;
    public Board h;
    public Member i;
    public boolean j;

    static {
        n.Companion = new h(null);
        n.$stable = 8;
    }

    public n(a a0, l l0) {
        A.checkNotNullParameter(a0, "onArticleClickListener");
        A.checkNotNullParameter(l0, "onUpdateVisibleNoticeCount");
        super();
        this.c = a0;
        this.d = l0;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.j = SettingManager.isHideNoticeSetting();
    }

    public final void clear() {
        this.e.clear();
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

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.j ? this.e.size() : this.f.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        Board board0 = this.h;
        if(board0 == null) {
            return BoardNoticeListAdapter.ItemType.NoticeArticle.ordinal();
        }
        A.checkNotNull(board0);
        if(board0.isMemoBoard()) {
            return BoardNoticeListAdapter.ItemType.NoticeMemo.ordinal();
        }
        return !this.j || this.e.isEmpty() ? BoardNoticeListAdapter.ItemType.NoticeArticle.ordinal() : BoardNoticeListAdapter.ItemType.NoticeHeaderArticle.ordinal();
    }

    public final ArrayList getNotices() {
        return this.f;
    }

    public final boolean isNotice(Article article0) {
        A.checkNotNullParameter(article0, "article");
        ArrayList arrayList0 = this.f;
        int v = arrayList0.size();
        int v1;
        for(v1 = 0; true; ++v1) {
            if(v1 >= v) {
                v1 = -1;
                break;
            }
            if(f.equals(((Article)arrayList0.get(v1)), article0)) {
                break;
            }
        }
        return v1 == -1 ? false : ((Article)arrayList0.get(v1)).getNotice();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof k) {
            ((k)z10).bind(this.getArticle(v));
            return;
        }
        if(z10 instanceof j) {
            ((j)z10).bind(this.getArticle(v), v);
            return;
        }
        if(z10 instanceof h9.l) {
            ((h9.l)z10).bind(this.getArticle(v), v);
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        z1 z10;
        A.checkNotNullParameter(viewGroup0, "parent");
        Context context0 = viewGroup0.getContext();
        int v1 = m.$EnumSwitchMapping$0[BoardNoticeListAdapter.ItemType.Companion.getType(v).ordinal()];
        a a0 = this.c;
        switch(v1) {
            case 1: {
                i i0 = new i(context0);
                i0.setOnArticleClickListener(a0);
                z10 = new k(i0);
                break;
            }
            case 2: {
                l9.k k0 = new l9.k(context0);
                k0.setOnArticleClickListener(a0);
                z10 = new j(k0, false);
                break;
            }
            case 3: {
                A.checkNotNull(context0);
                l9.m m0 = new l9.m(context0);
                m0.setOnArticleClickListener(a0);
                z10 = new h9.l(m0, false);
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
        A.checkNotNullParameter(list0, "notices");
        this.clear();
        this.f.addAll(list0);
        for(Object object0: list0) {
            Article article0 = (Article)object0;
            if(article0.getMustreadnoti()) {
                this.e.add(article0);
            }
        }
        this.setNoticeHidden(SettingManager.isHideNoticeSetting());
    }

    public final void setDefaultInfo(CafeInfo cafeInfo0, Board board0, Member member0) {
        A.checkNotNullParameter(cafeInfo0, "cafeInfo");
        this.g = cafeInfo0;
        this.h = board0;
        this.i = member0;
    }

    public final void setNoticeHidden(boolean z) {
        this.j = z;
        this.d.invoke((z ? this.e : this.f).size());
        this.notifyDataSetChanged();
    }
}

