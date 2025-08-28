package le;

import okio.ByteString;

public final class d {
    public final int a;
    public final ByteString b;
    public final long c;

    public d(int v, ByteString byteString0, long v1) {
        super();
        this.a = v;
        this.b = byteString0;
        this.c = v1;
    }

    public final long getCancelAfterCloseMillis() {
        return this.c;
    }

    public final int getCode() {
        return this.a;
    }

    public final ByteString getReason() {
        return this.b;
    }
}

