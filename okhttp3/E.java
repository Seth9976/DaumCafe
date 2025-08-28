package okhttp3;

import okio.g0;
import okio.z;

public final class e extends z {
    public final f c;

    public e(g0 g00, f f0) {
        this.c = f0;
        super(g00);
    }

    @Override  // okio.z
    public void close() {
        this.c.getSnapshot().close();
        super.close();
    }
}

