package B3;

import t3.b;
import x3.j;
import x3.n;

public final class g {
    public final byte[] a;
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public g() {
        super();
        this.a = new byte[10];
    }

    public void outputPendingSampleMetadata(f f0) {
        if(this.c > 0) {
            f0.output.sampleMetadata(this.d, this.e, this.f, this.g, f0.cryptoData);
            this.c = 0;
        }
    }

    public void reset() {
        this.b = false;
        this.c = 0;
    }

    public void sampleMetadata(f f0, long v, int v1, int v2, int v3) {
        if(!this.b) {
            return;
        }
        int v4 = this.c;
        this.c = v4 + 1;
        if(v4 == 0) {
            this.d = v;
            this.e = v1;
            this.f = 0;
        }
        this.f += v2;
        this.g = v3;
        if(v4 + 1 >= 16) {
            this.outputPendingSampleMetadata(f0);
        }
    }

    public void startSample(n n0) {
        if(this.b) {
            return;
        }
        ((j)n0).peekFully(this.a, 0, 10);
        ((j)n0).resetPeekPosition();
        if(b.parseTrueHdSyncframeAudioSampleCount(this.a) == 0) {
            return;
        }
        this.b = true;
    }
}

