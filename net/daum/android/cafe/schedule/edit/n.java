package net.daum.android.cafe.schedule.edit;

import A7.g;

public final class n implements g {
    public final q b;

    public n(q q0) {
        super();
        this.b = q0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((Throwable)object0));
    }

    public void accept(Throwable throwable0) {
        this.b.a.showNetworkError();
        this.b.a.finish();
    }
}

