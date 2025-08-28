package X0;

import java.io.InputStream;

public final class g extends b {
    public g(InputStream inputStream0) {
        super(inputStream0);
        if(!inputStream0.markSupported()) {
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
        this.b.mark(0x7FFFFFFF);
    }

    public g(byte[] arr_b) {
        super(arr_b);
        this.b.mark(0x7FFFFFFF);
    }

    public void seek(long v) {
        int v1 = this.c;
        if(((long)v1) > v) {
            this.c = 0;
            this.b.reset();
        }
        else {
            v -= (long)v1;
        }
        this.skipFully(((int)v));
    }
}

