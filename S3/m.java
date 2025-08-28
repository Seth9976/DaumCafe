package S3;

import com.google.android.exoplayer2.Format;
import h4.i;
import h4.k;
import j4.Y;
import x3.j;
import x3.z;

public final class m extends a {
    public final int d;
    public final long e;
    public final g f;
    public long g;
    public volatile boolean h;
    public boolean i;
    public static final z j;

    static {
        m.j = new z();
    }

    public m(i i0, k k0, Format format0, int v, Object object0, long v1, long v2, long v3, long v4, long v5, int v6, long v7, g g0) {
        super(i0, k0, format0, v, object0, v1, v2, v3, v4, v5);
        this.d = v6;
        this.e = v7;
        this.f = g0;
    }

    @Override  // S3.a
    public final void cancelLoad() {
        this.h = true;
    }

    @Override  // S3.p
    public long getNextChunkIndex() {
        return this.chunkIndex + ((long)this.d);
    }

    @Override  // S3.p
    public boolean isLoadCompleted() {
        return this.i;
    }

    @Override  // S3.a
    public final void load() {
        j j0;
        if(this.g == 0L) {
            c c0 = this.b;
            c0.setSampleOffsetUs(this.e);
            g g0 = this.f;
            long v = 0x8000000000000001L;
            long v1 = this.clippedStartTimeUs == 0x8000000000000001L ? 0x8000000000000001L : this.clippedStartTimeUs - this.e;
            long v2 = this.clippedEndTimeUs;
            if(v2 != 0x8000000000000001L) {
                v = v2 - this.e;
            }
            g0.init(c0, v1, v);
        }
        try {
            k k0 = this.dataSpec.subrange(this.g);
            long v3 = this.a.open(k0);
            j0 = new j(this.a, k0.absoluteStreamPosition, v3);
        }
        catch(Throwable throwable0) {
            Y.closeQuietly(this.a);
            throw throwable0;
        }
        try {
            x3.m m0 = this.f.extractor;
            boolean z = false;
            int v4;
            for(v4 = 0; v4 == 0 && !this.h; v4 = m0.read(j0, m.j)) {
            }
            if(v4 != 1) {
                z = true;
            }
            j4.a.checkState(z);
            goto label_26;
        }
        catch(Throwable throwable1) {
        }
        try {
            this.g = j0.getPosition() - this.dataSpec.absoluteStreamPosition;
            throw throwable1;
        label_26:
            this.g = j0.getPosition() - this.dataSpec.absoluteStreamPosition;
        }
        catch(Throwable throwable0) {
            Y.closeQuietly(this.a);
            throw throwable0;
        }
        Y.closeQuietly(this.a);
        this.i = true;
    }
}

