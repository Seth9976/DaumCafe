package H5;

import G5.u;
import J5.a;
import J5.f;
import K5.c;
import java.util.ArrayList;

public final class b {
    public volatile a a;
    public volatile K5.b b;
    public final ArrayList c;

    public b(c6.b b0) {
        this(b0, new c(), new f());
    }

    public b(c6.b b0, K5.b b1, a a0) {
        super();
        this.b = b1;
        this.c = new ArrayList();
        this.a = a0;
        ((u)b0).whenAvailable(new H5.a(this));
    }

    public a getAnalyticsEventLogger() {
        return new H5.a(this);
    }

    public K5.b getDeferredBreadcrumbSource() {
        return new H5.a(this);
    }
}

