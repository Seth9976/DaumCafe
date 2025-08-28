package o9;

import Ib.k1;
import U7.l;
import androidx.constraintlayout.widget.ConstraintLayout;
import h9.o;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.search.suggest.j;
import net.daum.android.cafe.model.Article;

public final class b extends o {
    public static final int $stable;
    public static final a Companion;
    public final k1 c;
    public final l d;

    static {
        b.Companion = new a(null);
        b.$stable = 8;
    }

    public b(k1 k10, l l0, s s0) {
        ConstraintLayout constraintLayout0 = k10.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        super(constraintLayout0);
        this.c = k10;
        this.d = l0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.d
    public void bind(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        j j0 = new j(4, this, article0);
        this.c.btnUnblock.setOnClickListener(j0);
    }
}

