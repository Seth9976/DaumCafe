package oa;

import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import pa.c;
import pa.d;
import qa.j;
import qa.k;

public final class a extends Q0 {
    public static final int $stable = 8;
    public final k b;
    public final c c;

    public a(k k0, c c0) {
        A.checkNotNullParameter(k0, "popular");
        A.checkNotNullParameter(c0, "onClickListener");
        super();
        this.b = k0;
        this.c = c0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b.getPageList().size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((d)z10), v);
    }

    public void onBindViewHolder(d d0, int v) {
        A.checkNotNullParameter(d0, "holder");
        d0.bind(((j)this.b.getPageList().get(v)));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public d onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        int v1 = this.b.getMaxItemCount();
        boolean z = this.b.isCommentVisible();
        return d.Companion.create(viewGroup0, this.c, v1, z);
    }
}

