package ee;

import be.a;
import java.io.IOException;

public final class y extends a {
    public final z e;
    public final int f;
    public final long g;

    public y(String s, boolean z, z z1, int v, long v1) {
        this.e = z1;
        this.f = v;
        this.g = v1;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        z z0;
        try {
            z0 = this.e;
            z0.getWriter().windowUpdate(this.f, this.g);
        }
        catch(IOException iOException0) {
            z.access$failConnection(z0, iOException0);
        }
        return -1L;
    }
}

