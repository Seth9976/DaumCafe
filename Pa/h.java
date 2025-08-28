package pa;

import Ib.C2;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import oa.a;
import qa.k;

public final class h extends z1 {
    public static final int $stable;
    public static final g Companion;
    public final C2 b;
    public final c c;

    static {
        h.Companion = new g(null);
        h.$stable = 8;
    }

    public h(C2 c20, c c0, s s0) {
        super(c20.getRoot());
        this.b = c20;
        this.c = c0;
    }

    public final void bind(k k0) {
        A.checkNotNullParameter(k0, "popular");
        this.b.recyclerView.setItemDecorationCount(k0.getPageList().size());
        a a0 = new a(k0, this.c);
        this.b.recyclerView.setAdapter(a0);
    }
}

