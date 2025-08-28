package S3;

import com.google.android.exoplayer2.Format;
import h4.i;
import h4.k;
import j4.Y;
import j4.a;
import x3.j;
import x3.m;
import x3.z;

public final class o extends d {
    public final g b;
    public f c;
    public long d;
    public volatile boolean e;
    public static final z f;

    static {
        o.f = new z();
    }

    public o(i i0, k k0, Format format0, int v, Object object0, g g0) {
        super(i0, k0, 2, format0, v, object0, 0x8000000000000001L, 0x8000000000000001L);
        this.b = g0;
    }

    @Override  // S3.d
    public void cancelLoad() {
        this.e = true;
    }

    public void init(f f0) {
        this.c = f0;
    }

    @Override  // S3.d
    public void load() {
        j j0;
        if(this.d == 0L) {
            this.b.init(this.c, 0x8000000000000001L, 0x8000000000000001L);
        }
        try {
            k k0 = this.dataSpec.subrange(this.d);
            long v = this.a.open(k0);
            j0 = new j(this.a, k0.absoluteStreamPosition, v);
        }
        catch(Throwable throwable0) {
            Y.closeQuietly(this.a);
            throw throwable0;
        }
        try {
            m m0 = this.b.extractor;
            boolean z = false;
            int v1;
            for(v1 = 0; v1 == 0 && !this.e; v1 = m0.read(j0, o.f)) {
            }
            if(v1 != 1) {
                z = true;
            }
            a.checkState(z);
            goto label_18;
        }
        catch(Throwable throwable1) {
        }
        try {
            this.d = j0.getPosition() - this.dataSpec.absoluteStreamPosition;
            throw throwable1;
        label_18:
            this.d = j0.getPosition() - this.dataSpec.absoluteStreamPosition;
        }
        catch(Throwable throwable0) {
            Y.closeQuietly(this.a);
            throw throwable0;
        }
        Y.closeQuietly(this.a);
    }
}

