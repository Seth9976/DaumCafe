package G3;

import x3.F;

public final class p {
    public final F a;
    public long b;
    public boolean c;
    public int d;
    public long e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public long k;
    public long l;
    public boolean m;

    public p(F f0) {
        super();
        this.a = f0;
    }

    public void endNalUnit(long v, int v1, boolean z) {
        if(this.j && this.g) {
            this.m = this.c;
            this.j = false;
            return;
        }
        if(this.h || this.g) {
            if(z && this.i) {
                this.a.sampleMetadata(this.l, ((int)this.m), ((int)(this.b - this.k)), v1 + ((int)(v - this.b)), null);
            }
            this.k = this.b;
            this.l = this.e;
            this.m = this.c;
            this.i = true;
        }
    }

    public void readNalUnitData(byte[] arr_b, int v, int v1) {
        if(this.f) {
            int v2 = this.d;
            int v3 = v + 2 - v2;
            if(v3 < v1) {
                this.g = (arr_b[v3] & 0x80) != 0;
                this.f = false;
                return;
            }
            this.d = v1 - v + v2;
        }
    }

    public void reset() {
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = false;
    }

    public void startNalUnit(long v, int v1, int v2, long v3, boolean z) {
        boolean z1 = false;
        this.g = false;
        this.h = false;
        this.e = v3;
        this.d = 0;
        this.b = v;
        if(v2 >= 0x20 && v2 != 40) {
            if(this.i && !this.j) {
                if(z) {
                    this.a.sampleMetadata(this.l, ((int)this.m), ((int)(v - this.k)), v1, null);
                }
                this.i = false;
            }
            if(0x20 <= v2 && v2 <= 35 || v2 == 39) {
                this.h = !this.j;
                this.j = true;
            }
        }
        boolean z2 = v2 >= 16 && v2 <= 21;
        this.c = z2;
        if(z2 || v2 <= 9) {
            z1 = true;
        }
        this.f = z1;
    }
}

