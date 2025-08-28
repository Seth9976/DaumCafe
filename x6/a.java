package x6;

import A7.q;
import java.util.concurrent.Callable;

public final class a implements q, Callable {
    public Boolean call() {
        return true;
    }

    @Override
    public Object call() {
        return this.call();
    }

    @Override  // A7.q
    public boolean test(Object object0) {
        return true;
    }
}

