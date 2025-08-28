package ee;

import kotlin.jvm.internal.A;
import okhttp3.internal.http2.ErrorCode;

public final class j extends l {
    @Override  // ee.l
    public void onStream(K k0) {
        A.checkNotNullParameter(k0, "stream");
        k0.close(ErrorCode.REFUSED_STREAM, null);
    }
}

