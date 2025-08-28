package ce;

import okhttp3.C0;
import okhttp3.D0;
import okhttp3.Z;
import okhttp3.internal.connection.n;
import okhttp3.w0;
import okio.e0;
import okio.g0;

public interface f {
    public static final e Companion = null;
    public static final int DISCARD_STREAM_TIMEOUT_MILLIS = 100;

    static {
        f.Companion = e.a;
    }

    void cancel();

    e0 createRequestBody(w0 arg1, long arg2);

    void finishRequest();

    void flushRequest();

    n getConnection();

    g0 openResponseBodySource(D0 arg1);

    C0 readResponseHeaders(boolean arg1);

    long reportedContentLength(D0 arg1);

    Z trailers();

    void writeRequestHeaders(w0 arg1);
}

