package Z8;

import A7.g;
import android.content.Context;
import net.daum.android.cafe.activity.cafe.admin.ManagementFragment;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.CafeProfileInfo;
import net.daum.android.cafe.model.admin.Statistics;

public final class d implements g {
    public final int b;
    public final ManagementFragment c;

    public d(ManagementFragment managementFragment0, int v) {
        this.b = v;
        this.c = managementFragment0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                this.c.l.onUpdateData(((CafeProfileInfo)object0));
                this.c.m.hide();
                this.c.l();
                return;
            }
            case 1: {
                this.c.getClass();
                ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)(((Throwable)object0))));
                Context context0 = this.c.requireContext();
                this.c.i.onCommonFail(context0, exceptionCode0);
                this.c.l();
                this.c.m.hide();
                return;
            }
            case 2: {
                this.c.l.onUpdateData(((Statistics)object0));
                this.c.m.hide();
                return;
            }
            default: {
                Throwable throwable0 = (Throwable)object0;
                this.c.m.hide();
            }
        }
    }
}

