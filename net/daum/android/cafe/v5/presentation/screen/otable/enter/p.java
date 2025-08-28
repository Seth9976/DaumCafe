package net.daum.android.cafe.v5.presentation.screen.otable.enter;

import U7.a;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;

public final class p implements a {
    public final int b;
    public final r c;
    public final g d;
    public final Object e;

    public p(g g0, r r0, OtableActivity otableActivity0) {
        this.b = 0;
        super();
        this.d = g0;
        this.c = r0;
        this.e = otableActivity0;
    }

    public p(r r0, g g0, OtableViewModel otableViewModel0) {
        this.b = 1;
        super();
        this.c = r0;
        this.d = g0;
        this.e = otableViewModel0;
    }

    @Override  // U7.a
    public final Object invoke() {
        return this.b == 0 ? OtableStartDelegator.1.invokeSuspend$lambda$0(this.d, this.c, ((OtableActivity)this.e)) : OtableStartDelegator.1.invokeSuspend$lambda$1(this.c, this.d, ((OtableViewModel)this.e));
    }
}

