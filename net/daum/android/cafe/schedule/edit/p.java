package net.daum.android.cafe.schedule.edit;

import A7.g;
import net.daum.android.cafe.exception.NestedCafeException;

public final class p implements g {
    public final q b;

    public p(q q0) {
        super();
        this.b = q0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((Throwable)object0));
    }

    public void accept(Throwable throwable0) {
        q q0 = this.b;
        if(throwable0 instanceof NestedCafeException) {
            q0.a.showShowError(throwable0.getMessage());
            return;
        }
        q0.a.showNetworkError();
    }
}

