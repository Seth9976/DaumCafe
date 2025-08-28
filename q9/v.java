package Q9;

import C9.g;
import U7.l;
import Y9.b;
import Y9.c;
import Y9.d;
import android.text.Html;
import android.view.ViewGroup;
import androidx.recyclerview.widget.y0;
import androidx.recyclerview.widget.z1;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.comment.adapter.CommentsAdapter.ItemType;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.SearchedComment;
import net.daum.android.cafe.util.setting.SettingManager;

public final class v extends y0 {
    public static final int $stable;
    public static final r Companion;
    public final l c;
    public final a d;
    public Article e;
    public Board f;
    public Member g;
    public boolean h;
    public int i;
    public String j;
    public boolean k;

    static {
        v.Companion = new r(null);
        v.$stable = 8;
    }

    public v(l l0, a a0) {
        A.checkNotNullParameter(l0, "unblock");
        A.checkNotNullParameter(a0, "commentClickListener");
        super(new s());
        this.c = l0;
        this.d = a0;
        this.setHasStableIds(true);
    }

    public final void clearSearchQuery() {
        this.j = "";
        this.notifyDataSetChanged();
    }

    public final int commentIdToPosition(int v) {
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        int v1 = 0;
        for(Object object0: list0) {
            if(!(((d)object0) instanceof b) || ((b)(((d)object0))).getComment().seq != v) {
                ++v1;
                continue;
            }
            return v1;
        }
        return -1;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public long getItemId(int v) {
        d d0 = (d)this.a(v);
        if(d0 instanceof b) {
            return (long)((b)d0).getComment().seq;
        }
        if(!(d0 instanceof c)) {
            throw new NoWhenBranchMatchedException();
        }
        return -1L;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        d d0 = (d)this.a(v);
        if(d0 instanceof b) {
            return ((b)d0).getComment().isBlocked((this.f == null ? false : this.f.isAnonymous())) ? CommentsAdapter.ItemType.BLOCK.ordinal() : CommentsAdapter.ItemType.COMMENT.ordinal();
        }
        if(!(d0 instanceof c)) {
            throw new NoWhenBranchMatchedException();
        }
        return CommentsAdapter.ItemType.READ_UP_TO_HERE.ordinal();
    }

    public final int getPositionFromCurrentCommentList(SearchedComment searchedComment0, int v, boolean z) {
        String s1;
        String s;
        A.checkNotNullParameter(searchedComment0, "searchedComment");
        int v1 = this.getItemCount();
        if(v > v1) {
            v = v1;
        }
        if(z) {
            for(int v2 = v == -1 ? v1 - 1 : v - 1; -1 < v2; --v2) {
                Object object0 = this.a(v2);
                b b0 = object0 instanceof b ? ((b)object0) : null;
                if(b0 == null) {
                    s = null;
                }
                else {
                    Comment comment0 = b0.getComment();
                    if(comment0 != null) {
                        s = comment0.getCmtdepth();
                    }
                }
                if(A.areEqual(s, searchedComment0.getCmtdepth())) {
                    return v2;
                }
            }
            return -1;
        }
        while(true) {
            ++v;
            if(v >= v1) {
                break;
            }
            Object object1 = this.a(v);
            b b1 = object1 instanceof b ? ((b)object1) : null;
            if(b1 == null) {
                s1 = null;
            }
            else {
                Comment comment1 = b1.getComment();
                if(comment1 != null) {
                    s1 = comment1.getCmtdepth();
                }
            }
            if(A.areEqual(s1, searchedComment0.getCmtdepth())) {
                return v;
            }
        }
        return -1;
    }

    public final int getReadUpToHerePosition() {
        List list0 = this.getCurrentList();
        A.checkNotNullExpressionValue(list0, "getCurrentList(...)");
        int v = 0;
        for(Object object0: list0) {
            if(!(((d)object0) instanceof c)) {
                ++v;
                continue;
            }
            return v;
        }
        return -1;
    }

    public void onBindViewHolder(q q0, int v) {
        A.checkNotNullParameter(q0, "holder");
        this.onBindViewHolder(q0, v, h0.emptyList());
    }

    public void onBindViewHolder(q q0, int v, List list0) {
        A.checkNotNullParameter(q0, "holder");
        A.checkNotNullParameter(list0, "payloads");
        boolean z = list0.contains("highlight");
        if(q0 instanceof m) {
            Object object0 = this.a(v);
            A.checkNotNull(object0, "null cannot be cast to non-null type net.daum.android.cafe.activity.comment.model.CommentListItem.CommentItem");
            int v1 = this.i;
            boolean z1 = ((b)object0).getComment().seq == v1;
            if(z1) {
                v7.A.timer(500L, TimeUnit.MILLISECONDS).subscribe(new g(new N8.a(this, v1, 1), 3));
            }
            m m0 = ((m)q0) == null ? null : ((m)q0);
            if(m0 != null) {
                m0.bindCommentHighlight(((b)object0).getComment(), this.g, z1);
            }
            if(z) {
                return;
            }
            Object object1 = this.a(v);
            A.checkNotNull(object1, "null cannot be cast to non-null type net.daum.android.cafe.activity.comment.model.CommentListItem.CommentItem");
            if(((m)q0) instanceof k) {
                boolean z2 = ((b)object1).isFirst();
                ((k)(((m)q0))).bind(((b)object1).getComment(), this.e, this.f, this.g, this.h, z2, this.j, this.k);
                return;
            }
            if(!(((m)q0) instanceof Q9.c)) {
                throw new NoWhenBranchMatchedException();
            }
            ((Q9.c)(((m)q0))).bind(((b)object1).getComment());
            return;
        }
        if(!(q0 instanceof p)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((q)z10), v);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v, List list0) {
        this.onBindViewHolder(((q)z10), v, list0);
    }

    public q onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        switch(u.$EnumSwitchMapping$0[CommentsAdapter.ItemType.Companion.get(v).ordinal()]) {
            case 1: {
                return Q9.c.Companion.create(viewGroup0, this.c);
            }
            case 2: {
                j j0 = k.Companion;
                switch(SettingManager.getCommentFontSizeSetting()) {
                    case 0: {
                        return j0.create(viewGroup0, this.d, 16);
                    }
                    case 2: {
                        return j0.create(viewGroup0, this.d, 13);
                    }
                    default: {
                        return j0.create(viewGroup0, this.d, 14);
                    }
                }
            }
            case 3: {
                return p.Companion.create(viewGroup0);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public final void setArticleInfo(Article article0, Board board0, Member member0, boolean z) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(member0, "member");
        this.e = article0;
        this.f = board0;
        this.g = member0;
        this.h = z;
        this.notifyDataSetChanged();
    }

    public final void setHighlightCommentId(int v) {
        if(this.i == v) {
            return;
        }
        this.i = v;
        this.notifyItemChanged(this.commentIdToPosition(v), "highlight");
    }

    public final void setSearchQuery(String s, boolean z) {
        A.checkNotNullParameter(s, "searchQuery");
        this.j = Html.fromHtml(s).toString();
        this.k = z;
        this.notifyDataSetChanged();
    }
}

