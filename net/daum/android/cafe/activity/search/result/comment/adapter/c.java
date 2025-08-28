package net.daum.android.cafe.activity.search.result.comment.adapter;

import Ld.b;
import Ld.d;
import U7.l;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.cafe.menu.view.a;
import net.daum.android.cafe.activity.search.result.post.y;

public final class c extends b {
    public static final int $stable = 8;
    public final q9.b b;
    public final l c;
    public ArrayList d;
    public boolean e;
    public boolean f;

    public c(q9.b b0, l l0) {
        A.checkNotNullParameter(b0, "moreLoadListener");
        A.checkNotNullParameter(l0, "onClickComment");
        super();
        this.b = b0;
        this.c = l0;
        this.d = new ArrayList();
    }

    public final void addData(List list0) {
        A.checkNotNullParameter(list0, "comments");
        this.e = !list0.isEmpty();
        this.d.addAll(list0);
        this.notifyDataSetChanged();
    }

    @Override  // Ld.b
    public void bindHolder(Object object0, int v) {
        A.checkNotNullParameter(((z1)object0), "holder");
        if(((z1)object0) instanceof h) {
            y y0 = this.getItem(v);
            if(y0 == null) {
                y0 = null;
            }
            if(y0 != null) {
                ((h)(((z1)object0))).bind(y0, new o(this, 20));
            }
        }
        else if(((z1)object0) instanceof d) {
            ((d)(((z1)object0))).bind(this.f);
        }
    }

    public final void clear() {
        this.d = new ArrayList();
    }

    @Override  // Ld.b
    public Object createHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        switch(net.daum.android.cafe.activity.search.result.comment.adapter.b.$EnumSwitchMapping$0[SearchCommentResultAdapter.Type.Companion.getType(v).ordinal()]) {
            case 1: {
                return h.Companion.createForIntegrated(viewGroup0);
            }
            case 2: {
                return e.Companion.create(viewGroup0);
            }
            case 3: {
                a a0 = new a(this, 17);
                return Ld.c.create$default(d.Companion, viewGroup0, true, a0, null, 8, null);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final boolean getHasMore() {
        return this.e;
    }

    public final y getItem(int v) {
        Object object0 = this.d.get(v);
        A.checkNotNullExpressionValue(object0, "get(...)");
        return (y)object0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        if(this.d.isEmpty()) {
            return 1000;
        }
        int v = this.d.size();
        return this.d.size() <= 0 || !this.e ? v : v + 1;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        if(this.d.size() == 0) {
            return SearchCommentResultAdapter.Type.Loading.ordinal();
        }
        return v >= this.d.size() ? SearchCommentResultAdapter.Type.MoreLoading.ordinal() : SearchCommentResultAdapter.Type.Comment.ordinal();
    }

    @Override  // Ld.b
    public View getView(ViewGroup viewGroup0, int v, Object object0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(((z1)object0), "holder");
        A.checkNotNullExpressionValue(((z1)object0).itemView, "itemView");
        return ((z1)object0).itemView;
    }

    public final boolean isMoreItemRetryMode() {
        return this.f;
    }

    public final void setData(List list0, String s) {
        A.checkNotNullParameter(list0, "comments");
        this.clear();
        this.e = true;
        this.d.addAll(list0);
        this.notifyDataSetChanged();
    }

    public final void setHasMore(boolean z) {
        this.e = z;
    }

    public final void setMoreItemRetryMode(boolean z) {
        this.f = z;
    }
}

