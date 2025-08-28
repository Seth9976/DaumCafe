package Q8;

import Ab.f;
import U7.a;
import U8.l;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.d0;
import net.daum.android.cafe.util.x0;
import xd.m;

public final class d extends j {
    public static final int $stable;

    public d() {
        super();
    }

    public final void a(O o0, Article article0, a a0) {
        if(!article0.isMine() && !article0.isAdmin()) {
            Member member0 = article0.getMember();
            A.checkNotNullExpressionValue(member0, "getMember(...)");
            if(!d0.INSTANCE.hasDeletePerm(member0)) {
                x0.showToast(o0, Z0.alert_no_perm);
                return;
            }
        }
        new m(o0, 0, 2, null).setTitle(Z0.DeleteArticleExecutor_dialog_title).setPositiveButton(Z0.delete, new b(this, o0, article0, a0, 0)).setNegativeButton(Z0.cancel, new f(16)).show();
    }

    public final void deleteArticle(O o0, Article article0, c c0) {
        A.checkNotNullParameter(o0, "activity");
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(c0, "deleteSuccessListener");
        this.a(o0, article0, new Aa.b(9, c0, article0));
    }

    @Override  // Q8.j
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        if(article0 != null) {
            this.a(o0, article0, new Aa.b(8, l0, article0));
        }
    }
}

