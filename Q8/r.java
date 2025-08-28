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
import xd.m;

public final class r extends j {
    public static final int $stable = 8;
    public final RetrofitManager a;
    public final a b;
    public l c;

    public r() {
        super();
        this.a = new RetrofitManager();
        this.b = v.getManagementApi();
    }

    public static void a(O o0, int v) {
        new m(o0, 0, 2, null).setMessage(v).setPositiveButton(Z0.ok, new f(20)).setCancelable(true).show();
    }

    @Override  // Q8.j
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        this.c = l0;
        if(article0 != null) {
            new m(o0, 0, 2, null).setTitle(Z0.article_spam_dialog_title).setMessage(Z0.article_spam_dialog_desc).setPositiveButton(Z0.AlertDialog_select_button_spam, new e(2, article0, this, o0)).setNegativeButton(Z0.cancel, new f(19)).show();
        }
    }
}

