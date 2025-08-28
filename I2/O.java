package i2;

import java.lang.ref.WeakReference;
import java.util.Map;

public final class o {
    public final int a;
    public final WeakReference b;
    public final Map c;
    public final int d;

    public o(int v, WeakReference weakReference0, Map map0, int v1) {
        super();
        this.a = v;
        this.b = weakReference0;
        this.c = map0;
        this.d = v1;
    }

    public final WeakReference getBitmap() {
        return this.b;
    }

    public final Map getExtras() {
        return this.c;
    }

    public final int getIdentityHashCode() {
        return this.a;
    }

    public final int getSize() {
        return this.d;
    }
}

