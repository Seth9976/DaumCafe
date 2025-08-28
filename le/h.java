package le;

import be.a;
import java.io.IOException;

public final class h extends a {
    public final l e;

    public h(l l0) {
        this.e = l0;
        super(l.access$getName$p(l0) + " writer", false, 2, null);
    }

    @Override  // be.a
    public long runOnce() {
        l l0;
        try {
            l0 = this.e;
            if(l0.writeOneFrame$okhttp()) {
                return 0L;
            }
        }
        catch(IOException iOException0) {
            l0.failWebSocket(iOException0, null);
        }
        return -1L;
    }
}

