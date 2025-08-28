package net.daum.android.cafe.activity.myhome;

import A7.g;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.Cafes;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import za.n;

public final class w implements g {
    public final int b;
    public final y c;

    public w(y y0, int v) {
        this.b = v;
        this.c = y0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            y y0 = this.c;
            if(((Throwable)object0) instanceof Exception) {
                ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(((Exception)(((Throwable)object0))));
                A.checkNotNullExpressionValue(errorLayoutType0, "getErrorLayoutType(...)");
                y0.a.showErrorLayout(errorLayoutType0);
            }
            y0.a.setRefresh(false);
            return;
        }
        A.checkNotNullParameter(((Cafes)object0), "requestResult");
        y y1 = this.c;
        List list0 = ((Cafes)object0).getList();
        A.checkNotNullExpressionValue(list0, "getList(...)");
        y1.a.onUpdateData(list0);
        n n0 = y1.a;
        n0.setRefresh(false);
        if(((Cafes)object0).isShowBizBoard()) {
            y1.loadBizBoard();
            return;
        }
        n0.hideBizBoard();
    }
}

