package v9;

import A7.g;
import net.daum.android.cafe.activity.cafe.home.view.fancafe.api.CheerupRequestResult;
import net.daum.android.cafe.external.retrofit.converter.ChargeRequestResult;

public final class n implements g {
    public final int b;
    public final r c;

    public n(r r0, int v) {
        this.b = v;
        this.c = r0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                r.b(this.c, ((ChargeRequestResult)object0));
                return;
            }
            case 1: {
                r.c(this.c, ((Throwable)object0));
                return;
            }
            case 2: {
                r.a(this.c, ((CheerupRequestResult)object0));
                return;
            }
            default: {
                r.d(this.c, ((Throwable)object0));
            }
        }
    }
}

