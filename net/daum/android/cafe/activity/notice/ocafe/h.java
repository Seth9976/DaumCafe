package net.daum.android.cafe.activity.notice.ocafe;

import A7.g;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.mynotice.NoticeCafeActionDeleteResult;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class h implements g {
    public final int b;
    public final j c;

    public h(j j0, int v) {
        this.b = v;
        this.c = j0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            j j0 = this.c;
            if(((Throwable)object0) instanceof Exception) {
                ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(((Exception)(((Throwable)object0))));
                A.checkNotNullExpressionValue(errorLayoutType0, "getErrorLayoutType(...)");
                j0.a.showErrorLayout(errorLayoutType0);
            }
            j0.a.setRefresh(false);
            return;
        }
        NoticeCafeActionDeleteResult noticeCafeActionDeleteResult0 = (NoticeCafeActionDeleteResult)object0;
        this.c.a.removeAllData();
        this.c.a.setRefresh(false);
    }
}

