package S3;

import com.google.android.exoplayer2.Format;
import h4.L;
import h4.i;
import h4.k;
import j4.Y;
import x3.F;
import x3.j;

public final class s extends a {
    public final int d;
    public final Format e;
    public long f;
    public boolean g;

    public s(i i0, k k0, Format format0, int v, Object object0, long v1, long v2, long v3, int v4, Format format1) {
        super(i0, k0, format0, v, object0, v1, v2, 0x8000000000000001L, 0x8000000000000001L, v3);
        this.d = v4;
        this.e = format1;
    }

    @Override  // S3.a
    public void cancelLoad() {
    }

    @Override  // S3.p
    public boolean isLoadCompleted() {
        return this.g;
    }

    @Override  // S3.a
    public void load() {
        L l0 = this.a;
        c c0 = this.b;
        c0.setSampleOffsetUs(0L);
        F f0 = c0.track(0, this.d);
        f0.format(this.e);
        try {
            long v1 = l0.open(this.dataSpec.subrange(this.f));
            if(v1 != -1L) {
                v1 += this.f;
            }
            j j0 = new j(this.a, this.f, v1);
            for(int v = 0; v != -1; v = f0.sampleData(j0, 0x7FFFFFFF, true)) {
                this.f += (long)v;
            }
            f0.sampleMetadata(this.startTimeUs, 1, ((int)this.f), 0, null);
        }
        catch(Throwable throwable0) {
            Y.closeQuietly(l0);
            throw throwable0;
        }
        Y.closeQuietly(l0);
        this.g = true;
    }
}

