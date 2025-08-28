package H6;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

public final class f extends ByteArrayOutputStream {
    public final g b;

    public f(g g0, int v) {
        this.b = g0;
        super(v);
    }

    @Override
    public String toString() {
        int v = this.count <= 0 || this.buf[this.count - 1] != 13 ? this.count : this.count - 1;
        try {
            return new String(this.buf, 0, v, this.b.c.name());
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new AssertionError(unsupportedEncodingException0);
        }
    }
}

