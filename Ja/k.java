package Ja;

import Ka.o;
import U7.l;
import android.view.ViewGroup;
import androidx.recyclerview.widget.y0;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.profile.Follow;

public final class k extends y0 {
    public static final int $stable = 8;
    public final l c;
    public final l d;

    public k(l l0, l l1) {
        A.checkNotNullParameter(l0, "onClick");
        A.checkNotNullParameter(l1, "onFavoriteStateChanged");
        super(new j());
        this.c = l0;
        this.d = l1;
    }

    public void onBindViewHolder(o o0, int v) {
        A.checkNotNullParameter(o0, "holder");
        Object object0 = this.a(v);
        A.checkNotNullExpressionValue(object0, "getItem(...)");
        o0.bind(((Follow)object0));
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((o)z10), v);
    }

    public o onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return o.Companion.create(viewGroup0, this.c, this.d);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }
}

