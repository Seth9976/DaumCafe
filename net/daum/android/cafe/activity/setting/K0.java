package net.daum.android.cafe.activity.setting;

import A7.g;
import net.daum.android.cafe.model.RequestResult;

public final class k0 implements g {
    public final int b;
    public final l0 c;

    public k0(l0 l00, int v) {
        this.b = v;
        this.c = l00;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            Throwable throwable0 = (Throwable)object0;
            m0 m00 = this.c.a;
            if(this.c.c < 3) {
                m00.showRetry();
            }
            else {
                m00.showRetryOverflow();
            }
            m00.finishProcess();
            m00.finishProcess();
            return;
        }
        RequestResult requestResult0 = (RequestResult)object0;
        this.c.c = 0;
        this.c.a.showSuccess();
        this.c.a.finishProcess();
    }
}

