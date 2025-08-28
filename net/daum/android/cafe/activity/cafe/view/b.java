package net.daum.android.cafe.activity.cafe.view;

import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.a;
import net.daum.android.cafe.model.Boards;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class b implements l {
    public final int b;
    public final CafeViewController c;

    public b(CafeViewController cafeViewController0, int v) {
        this.b = v;
        this.c = cafeViewController0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNull(((Boards)object0));
                this.c.getClass();
                CafeInfo cafeInfo0 = ((Boards)object0).getCafeInfo();
                String s = cafeInfo0.getGrpcode();
                A.checkNotNullExpressionValue(s, "getGrpcode(...)");
                String s1 = cafeInfo0.getGrpid();
                A.checkNotNullExpressionValue(s1, "getGrpid(...)");
                this.c.b.menuLayout.updateCafeInfo(s, s1);
                Member member0 = ((Boards)object0).getMember();
                A.checkNotNullExpressionValue(member0, "getMember(...)");
                this.c.b.menuLayout.updateMember(member0);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNull(((List)object0));
                this.c.b.menuLayout.updateMenuItemList(((List)object0));
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNull(((a)object0));
                this.c.b.menuLayout.showSuggestDialogThenAction(((a)object0));
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNull(((Integer)object0));
                this.c.b.menuLayout.showToast(((int)(((Integer)object0))));
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNull(((ErrorLayoutType)object0));
                this.c.b.menuLayout.showErrorLayout(((ErrorLayoutType)object0));
                return L.INSTANCE;
            }
            default: {
                Void void0 = (Void)object0;
                this.c.b.menuLayout.showEmptyLayout();
                return L.INSTANCE;
            }
        }
    }
}

