package le;

import kotlin.jvm.internal.A;
import okio.ByteString;

public final class f {
    public final int a;
    public final ByteString b;

    public f(int v, ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "data");
        super();
        this.a = v;
        this.b = byteString0;
    }

    public final ByteString getData() {
        return this.b;
    }

    public final int getFormatOpcode() {
        return this.a;
    }
}

