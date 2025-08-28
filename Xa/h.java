package Xa;

import A7.g;
import Wa.d;
import android.view.View;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.HotplyBoard;
import net.daum.android.cafe.model.HotplyBoards;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;

public final class h implements g {
    public final int b;
    public final l c;

    public h(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        l l0 = this.c;
        if(this.b != 0) {
            ProgressLayout progressLayout0 = l0.k;
            if(progressLayout0 != null) {
                progressLayout0.hide();
            }
            View view0 = l0.r;
            if(view0 != null) {
                view0.setEnabled(false);
            }
            ErrorLayout errorLayout0 = l0.l;
            if(errorLayout0 != null) {
                ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(((Throwable)object0));
                A.checkNotNullExpressionValue(errorLayoutType0, "getErrorLayoutType(...)");
                errorLayout0.show(errorLayoutType0);
            }
            return;
        }
        A.checkNotNullParameter(((HotplyBoards)object0), "hotplyBoards");
        O o0 = l0.requireActivity();
        d d0 = o0 instanceof d ? ((d)o0) : null;
        if(d0 != null) {
            d0.onHotplaceContentLoaded(((HotplyBoards)object0));
        }
        for(Object object1: ((HotplyBoards)object0).getList()) {
            HotplyBoard hotplyBoard0 = (HotplyBoard)object1;
            if(A.areEqual(hotplyBoard0.getGrpid(), (l0.n == null ? null : l0.n.getGrpid())) && A.areEqual(hotplyBoard0.getFldid(), (l0.o == null ? null : l0.o.getFldid()))) {
                l0.p = hotplyBoard0.getCount();
            }
        }
        l0.l();
        ProgressLayout progressLayout1 = l0.k;
        if(progressLayout1 != null) {
            progressLayout1.hide();
        }
        View view1 = l0.r;
        if(view1 != null) {
            view1.setEnabled(true);
        }
    }
}

