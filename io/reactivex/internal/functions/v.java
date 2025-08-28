package io.reactivex.internal.functions;

import A7.a;
import java.util.concurrent.Future;

public final class v implements a {
    public final Future b;

    public v(Future future0) {
        super();
        this.b = future0;
    }

    @Override  // A7.a
    public void run() {
        this.b.get();
    }
}

