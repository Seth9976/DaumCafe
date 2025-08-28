package D9;

import A7.g;
import android.view.View;
import kc.f;
import lc.l;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.RequestResult;

public final class o implements g {
    public final int b;
    public final int c;
    public final Object d;

    public o(Object object0, int v, int v1) {
        this.b = v1;
        this.d = object0;
        this.c = v;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                RequestResult requestResult0 = (RequestResult)object0;
                ((s)this.d).a.removeItem(this.c);
                return;
            }
            case 1: {
                l l0 = (l)((f)this.d).g;
                int v = this.c;
                l0.showEmptyCalendarWithoutSchedule(v);
                ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)(((Throwable)object0))));
                if(ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR.equals(exceptionCode0)) {
                    l0.showEmptyLayoutWhenApiError(Z0.ErrorLayout_description_bad_network, true, v);
                }
                else if(!(((Throwable)object0) instanceof NestedCafeException) || !"20025".equals(((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode())) {
                    l0.showEmptyLayoutWhenApiError(Z0.ErrorLayout_description_common_exception_dao, true, v);
                }
                else {
                    l0.showEmptyLayoutWhenApiError(Z0.ScheduleListView_error_not_permit, true, v);
                }
                l0.showLoading(false);
                return;
            }
            default: {
                ((View)this.d).setVisibility((((Boolean)object0).booleanValue() ? 0 : this.c));
            }
        }
    }
}

