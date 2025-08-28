package Ja;

import Ka.h;
import Ka.i;
import android.view.ViewGroup;
import androidx.recyclerview.widget.y0;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.profile.Article;

public final class g extends y0 {
    public static final int $stable = 8;
    public final h c;

    public g(h h0) {
        A.checkNotNullParameter(h0, "onClickListener");
        super(new f());
        this.c = h0;
    }

    public void onBindViewHolder(i i0, int v) {
        A.checkNotNullParameter(i0, "holder");
        Object object0 = this.a(v);
        A.checkNotNullExpressionValue(object0, "getItem(...)");
        i0.bind(((Article)object0), v);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((i)z10), v);
    }

    public i onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return i.Companion.create(viewGroup0, this.c);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }
}

