package H3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import j4.Y;
import net.daum.android.cafe.widget.errorlayout.d;
import x3.F;
import x3.n;
import x3.o;

public final class c implements b {
    public final o a;
    public final F b;
    public final e c;
    public final Format d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public c(o o0, F f0, e e0, String s, int v) {
        super();
        this.a = o0;
        this.b = f0;
        this.c = e0;
        int v1 = e0.numChannels * e0.bitsPerSample / 8;
        if(e0.blockSize == v1) {
            int v2 = Math.max(v1, e0.frameRateHz * v1 / 10);
            this.e = v2;
            this.d = Format.createAudioSampleFormat(null, s, null, v1 * e0.frameRateHz * 8, v2, e0.numChannels, e0.frameRateHz, v, null, null, 0, null);
            return;
        }
        StringBuilder stringBuilder0 = d.f(v1, "Expected block size: ", "; got: ");
        stringBuilder0.append(e0.blockSize);
        throw new ParserException(stringBuilder0.toString());
    }

    @Override  // H3.b
    public void init(int v, long v1) {
        h h0 = new h(this.c, 1, ((long)v), v1);
        this.a.seekMap(h0);
        this.b.format(this.d);
    }

    @Override  // H3.b
    public void reset(long v) {
        this.f = v;
        this.g = 0;
        this.h = 0L;
    }

    @Override  // H3.b
    public boolean sampleData(n n0, long v) {
        int v1;
        while((v1 = Long.compare(v, 0L)) > 0) {
            int v2 = this.g;
            int v3 = this.e;
            if(v2 >= v3) {
                break;
            }
            int v4 = this.b.sampleData(n0, ((int)Math.min(v3 - v2, v)), true);
            if(v4 == -1) {
                v = 0L;
            }
            else {
                this.g += v4;
                v -= (long)v4;
            }
        }
        e e0 = this.c;
        int v5 = e0.blockSize;
        int v6 = this.g / v5;
        if(v6 > 0) {
            long v7 = this.f;
            long v8 = Y.scaleLargeTimestamp(this.h, 1000000L, e0.frameRateHz);
            int v9 = v6 * v5;
            int v10 = this.g - v9;
            this.b.sampleMetadata(v7 + v8, 1, v9, v10, null);
            this.h += (long)v6;
            this.g = v10;
        }
        return v1 <= 0;
    }
}

