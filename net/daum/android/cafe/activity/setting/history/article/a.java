package net.daum.android.cafe.activity.setting.history.article;

import Ib.v1;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.db.history.cafearticle.ArticleHistoryItem;

public final class a extends Q0 {
    public static final int $stable = 8;
    public final l b;
    public final ArrayList c;

    public a(l l0) {
        A.checkNotNullParameter(l0, "itemClickListener");
        super();
        this.b = l0;
        this.c = new ArrayList();
    }

    public final l getItemClickListener() {
        return this.b;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.c.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((g)z10), v);
    }

    public void onBindViewHolder(g g0, int v) {
        A.checkNotNullParameter(g0, "holder");
        g0.bind(((ArticleHistoryItem)this.c.get(v)));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public g onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        v1 v10 = v1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(v10, "inflate(...)");
        return new g(v10, this.b);
    }

    public final void setArticleList(List list0) {
        A.checkNotNullParameter(list0, "articles");
        this.c.clear();
        this.c.addAll(list0);
        this.notifyDataSetChanged();
    }
}

