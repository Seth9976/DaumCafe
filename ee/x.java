package ee;

import be.a;
import java.io.IOException;
import okhttp3.internal.http2.ErrorCode;

public final class x extends a {
    public final z e;
    public final int f;
    public final ErrorCode g;

    public x(String s, boolean z, z z1, int v, ErrorCode errorCode0) {
        this.e = z1;
        this.f = v;
        this.g = errorCode0;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        z z0;
        try {
            z0 = this.e;
            z0.writeSynReset$okhttp(this.f, this.g);
        }
        catch(IOException iOException0) {
            z.access$failConnection(z0, iOException0);
        }
        return -1L;
    }
}

