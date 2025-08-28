package H5;

import com.google.firebase.crashlytics.internal.common.H;
import com.google.firebase.crashlytics.internal.settings.h;
import java.util.concurrent.Callable;

public final class g implements Callable {
    public final boolean b;
    public final H c;
    public final h d;

    public g(boolean z, H h0, h h1) {
        super();
        this.b = z;
        this.c = h0;
        this.d = h1;
    }

    @Override
    public Object call() {
        return this.call();
    }

    public Void call() {
        if(this.b) {
            this.c.doBackgroundInitializationAsync(this.d);
        }
        return null;
    }
}

