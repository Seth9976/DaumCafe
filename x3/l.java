package x3;

import com.google.android.exoplayer2.Format;
import j4.E;
import java.io.EOFException;

public final class l implements F {
    public l() {
        super();
    }

    @Override  // x3.F
    public void format(Format format0) {
    }

    @Override  // x3.F
    public int sampleData(n n0, int v, boolean z) {
        int v1 = ((j)n0).skip(v);
        if(v1 == -1) {
            if(!z) {
                throw new EOFException();
            }
            return -1;
        }
        return v1;
    }

    @Override  // x3.F
    public void sampleData(E e0, int v) {
        e0.skipBytes(v);
    }

    @Override  // x3.F
    public void sampleMetadata(long v, int v1, int v2, int v3, x3.E e0) {
    }
}

