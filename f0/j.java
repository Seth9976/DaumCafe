package F0;

import java.util.concurrent.Callable;

public final class j implements Callable {
    public i b;
    public CharSequence c;

    public l call() {
        return l.create(this.c, this.b);
    }

    @Override
    public Object call() {
        return this.call();
    }
}

