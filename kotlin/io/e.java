package kotlin.io;

import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.A;

public final class e extends ByteArrayOutputStream {
    public e(int v) {
        super(v);
    }

    public final byte[] getBuffer() {
        byte[] arr_b = this.buf;
        A.checkNotNullExpressionValue(arr_b, "buf");
        return arr_b;
    }
}

