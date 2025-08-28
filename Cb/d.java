package cb;

import A7.g;
import Xa.C;
import Xa.x;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.Cafes;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class d implements g {
    public final int b;
    public final e c;

    public d(e e0, int v) {
        this.b = v;
        this.c = e0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            e e0 = this.c;
            if(((Throwable)object0) instanceof Exception) {
                C c0 = e0.b;
                if(c0 != null) {
                    ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(((Exception)(((Throwable)object0))));
                    A.checkNotNullExpressionValue(errorLayoutType0, "getErrorLayoutType(...)");
                    ((x)c0).showErrorLayout(errorLayoutType0);
                }
            }
            C c1 = e0.b;
            if(c1 != null) {
                ((x)c1).setLoadingProgress(false);
            }
            return;
        }
        A.checkNotNullParameter(((Cafes)object0), "requestResult");
        int v = ((Cafes)object0).getList().size();
        e e1 = this.c;
        if(v == 0) {
            C c2 = e1.b;
            if(c2 != null) {
                ((x)c2).showErrorLayout(e1.d);
            }
        }
        else {
            C c3 = e1.b;
            if(c3 != null) {
                ((x)c3).onUpdateData(((Cafes)object0));
            }
        }
        C c4 = e1.b;
        if(c4 != null) {
            ((x)c4).setLoadingProgress(false);
        }
    }
}

