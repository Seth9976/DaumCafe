package Q8;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.articleview.article.common.entity.ArticleBottomSheetMenuType;

public final class i {
    public i(s s0) {
        super();
    }

    public final j newInstance(ArticleBottomSheetMenuType articleBottomSheetMenuType0) {
        A.checkNotNullParameter(articleBottomSheetMenuType0, "type");
        switch(h.$EnumSwitchMapping$0[articleBottomSheetMenuType0.ordinal()]) {
            case 1: {
                return new u();
            }
            case 2: {
                return new n();
            }
            case 3: {
                return new g();
            }
            case 4: {
                return new a();
            }
            case 5: {
                return new m();
            }
            case 6: {
                return new d();
            }
            case 7: {
                return new o();
            }
            case 8: {
                return new f();
            }
            case 9: {
                return new q();
            }
            case 10: {
                return new t();
            }
            case 11: {
                return new r();
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

