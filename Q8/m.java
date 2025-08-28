package Q8;

import Ab.f;
import U8.l;
import androidx.fragment.app.O;
import c9.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.Article;

public final class m extends j {
    public static final int $stable = 8;
    public final RetrofitManager a;
    public final a b;
    public l c;

    public m() {
        super();
        this.a = new RetrofitManager();
        this.b = v.getManagementApi();
    }

    @Override  // Q8.j
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        this.c = l0;
        if(article0 != null) {
            new xd.m(o0, 0, 2, null).setTitle(Z0.article_move_dialog_title).setPositiveButton(Z0.move, new e(1, article0, this, o0)).setNegativeButton(Z0.cancel, new f(18)).show();
        }
    }
}

