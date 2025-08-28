package ee;

import be.a;
import ge.s;
import java.io.IOException;
import okhttp3.internal.http2.ErrorCode;

public final class n extends a {
    public final z e;
    public final K f;

    public n(String s, boolean z, z z1, K k0) {
        this.e = z1;
        this.f = k0;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        z z0;
        K k0;
        try {
            k0 = this.f;
            z0 = this.e;
            z0.getListener$okhttp().onStream(k0);
        }
        catch(IOException iOException0) {
            s.Companion.get().log("Http2Connection.Listener failure for " + z0.getConnectionName$okhttp(), 4, iOException0);
            try {
                k0.close(ErrorCode.PROTOCOL_ERROR, iOException0);
            }
            catch(IOException unused_ex) {
            }
        }
        return -1L;
    }
}

