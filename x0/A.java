package X0;

import android.media.MediaDataSource;
import java.io.IOException;

public final class a extends MediaDataSource {
    public long b;
    public final g c;

    public a(g g0) {
        this.c = g0;
        super();
    }

    @Override
    public void close() {
    }

    @Override  // android.media.MediaDataSource
    public long getSize() {
        return -1L;
    }

    @Override  // android.media.MediaDataSource
    public int readAt(long v, byte[] arr_b, int v1, int v2) {
        if(v2 == 0) {
            return 0;
        }
        if(Long.compare(v, 0L) < 0) {
            return -1;
        }
        try {
            long v3 = this.b;
            g g0 = this.c;
            if(Long.compare(v3, v) != 0) {
                if(v3 >= 0L && v >= v3 + ((long)g0.available())) {
                    return -1;
                }
                g0.seek(v);
                this.b = v;
            }
            if(v2 > g0.available()) {
                v2 = g0.available();
            }
            int v4 = g0.read(arr_b, v1, v2);
            if(v4 >= 0) {
                this.b += (long)v4;
                return v4;
            }
        }
        catch(IOException unused_ex) {
        }
        this.b = -1L;
        return -1;
    }
}

