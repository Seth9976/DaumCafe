package S3;

import com.google.android.exoplayer2.Format;
import h4.i;
import h4.k;
import j4.a;

public abstract class p extends d {
    public final long chunkIndex;

    public p(i i0, k k0, Format format0, int v, Object object0, long v1, long v2, long v3) {
        super(i0, k0, 1, format0, v, object0, v1, v2);
        a.checkNotNull(format0);
        this.chunkIndex = v3;
    }

    @Override  // S3.d
    public abstract void cancelLoad();

    public long getNextChunkIndex() {
        return this.chunkIndex == -1L ? -1L : this.chunkIndex + 1L;
    }

    public abstract boolean isLoadCompleted();

    @Override  // S3.d
    public abstract void load();
}

