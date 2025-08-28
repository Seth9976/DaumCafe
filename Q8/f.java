package Q8;

import Ab.w;
import U8.l;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Article;
import xd.m;

public final class f extends j {
    public static final int $stable;

    public f() {
        super();
    }

    @Override  // Q8.j
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        if(article0 == null) {
            return;
        }
        if(article0.isMemo()) {
            w.startWriteMemoActivity(o0, article0.getCafeInfo().getGrpcode(), article0.getFldid(), article0, RequestCode.WRITE_ACTIVITY_EDIT.getCode());
            return;
        }
        if(article0.isFragileModifying()) {
            new m(o0, 0, 2, null).setTitle(Z0.TempWriteManager_dialog_title_load_old_temp_article).setPositiveButton(Z0.ok, new e(0, article0, this, o0)).setNegativeButton(Z0.cancel, new Ab.f(17)).show();
            return;
        }
        w.startWriteArticleActivity(o0, article0.getCafeInfo().getGrpcode(), article0.getFldid(), article0, RequestCode.WRITE_ACTIVITY_EDIT.getCode());
    }
}

