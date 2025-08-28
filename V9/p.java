package v9;

import net.daum.android.cafe.activity.cafe.home.y;
import net.daum.android.cafe.login.LoginFacade;
import x9.h;

public final class p implements h {
    public final r a;
    public final s b;

    public p(r r0, s s0) {
        super();
        this.a = r0;
        this.b = s0;
    }

    @Override  // x9.h
    public void onEndCheerUp(int v) {
        r.access$requestCheerup(this.a, v);
    }

    @Override  // x9.h
    public void onReachLimitedHeartCount() {
        ((y)this.b).reachLimitedHeartCount();
    }

    @Override  // x9.h
    public void onStartCheerUp() {
        boolean z = LoginFacade.INSTANCE.isLoggedIn();
        r r0 = this.a;
        if(z) {
            r.access$requestCharge(r0);
            return;
        }
        r.access$onRequestLogin(r0);
    }
}

