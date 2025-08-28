package io.reactivex.internal.functions;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public final class j implements Callable {
    public final int b;

    public j(int v) {
        super();
        this.b = v;
    }

    @Override
    public Object call() {
        return this.call();
    }

    public List call() {
        return new ArrayList(this.b);
    }
}

