package Q8;

import D9.q;
import M8.c;
import U8.l;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.repository.g;
import net.daum.android.cafe.util.x0;

public final class t extends j {
    public static final int $stable;
    public static final s Companion;
    public final g a;

    static {
        t.Companion = new s(null);
        t.$stable = 8;
    }

    public t() {
        super();
        this.a = new g();
    }

    @Override  // Q8.j
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        if(article0 == null) {
            return;
        }
        if(article0.isMine()) {
            x0.showToast(o0, Z0.alert_report_cannot_report_my_article);
            return;
        }
        String s = article0.getGrpcode();
        c c0 = new c(this, 10, o0, article0);
        q q0 = new q(10, o0, this);
        this.a.articleAvailable(s, article0.getFldid(), article0.getDataidToString(), c0, q0);
    }
}

