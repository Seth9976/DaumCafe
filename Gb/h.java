package gb;

import A7.g;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.HotplyBoards;
import net.daum.android.cafe.model.RequestResult;

public final class h implements g {
    public final int b;
    public final k c;

    public h(k k0, int v) {
        this.b = v;
        this.c = k0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                this.c.getClass();
                l l1 = this.c.a;
                l1.setData(((HotplyBoards)object0).getList());
                if(((HotplyBoards)object0).getList().size() == 0) {
                    l1.showError(ExceptionCode.HOTPLY_LIST_NOT_EXIST);
                    return;
                }
                l1.setAddEnable(((HotplyBoards)object0).getList().size() < 20);
                l1.hideError();
                return;
            }
            case 1: {
                k k1 = this.c;
                k1.getClass();
                if(((Throwable)object0) instanceof Exception) {
                    ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)(((Throwable)object0))));
                    k1.a.showError(exceptionCode0);
                }
                return;
            }
            case 2: {
                RequestResult requestResult0 = (RequestResult)object0;
                this.c.a.dismissProgress();
                this.c.loadData();
                return;
            }
            default: {
                k k0 = this.c;
                l l0 = k0.a;
                l0.dismissProgress();
                if(((Throwable)object0) instanceof NestedCafeException && "45003".equals(((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode())) {
                    k0.loadData();
                    return;
                }
                l0.showError(ExceptionCode.getExceptionCode(((Exception)(((Throwable)object0)))));
            }
        }
    }
}

