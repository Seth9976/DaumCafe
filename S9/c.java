package s9;

import Ib.z1;
import U7.l;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import h9.o;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.Article;

public final class c extends o {
    public static final int $stable;
    public static final b Companion;
    public final z1 c;
    public final l d;

    static {
        c.Companion = new b(null);
        c.$stable = 8;
    }

    public c(z1 z10, l l0, s s0) {
        ConstraintLayout constraintLayout0 = z10.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        super(constraintLayout0);
        this.c = z10;
        this.d = l0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.d
    public void bind(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        boolean z = true;
        int v1 = 0;
        if(v != 0 && v % 2 != 1) {
            z = false;
        }
        z1 z10 = this.c;
        A.checkNotNullExpressionValue(z10.itemImageGridArticleImageBorderLeft, "itemImageGridArticleImageBorderLeft");
        z10.itemImageGridArticleImageBorderLeft.setVisibility((z ? 0 : 8));
        View view0 = z10.itemImageGridArticleImageBorderRight;
        A.checkNotNullExpressionValue(view0, "itemImageGridArticleImageBorderRight");
        if(z) {
            v1 = 8;
        }
        view0.setVisibility(v1);
        a a0 = new a(this, article0, 0);
        z10.btnHeaderUnblock.setOnClickListener(a0);
        a a1 = new a(this, article0, 1);
        z10.btnUnblock.setOnClickListener(a1);
    }
}

