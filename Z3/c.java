package z3;

import com.google.android.exoplayer2.metadata.Metadata;
import j4.E;
import x3.B;
import x3.C;
import x3.F;
import x3.j;
import x3.m;
import x3.n;
import x3.o;
import x3.q;
import x3.r;
import x3.s;
import x3.t;
import x3.u;
import x3.v;
import x3.z;
import y3.a;

public final class c implements m {
    public static final q FACTORY = null;
    public static final int FLAG_DISABLE_ID3_METADATA = 1;
    public final byte[] a;
    public final E b;
    public final boolean c;
    public final r d;
    public o e;
    public F f;
    public int g;
    public Metadata h;
    public j4.q i;
    public int j;
    public int k;
    public b l;
    public int m;
    public long n;

    static {
        c.FACTORY = new a(1);
    }

    public c() {
        this(0);
    }

    public c(int v) {
        super();
        this.a = new byte[42];
        this.b = new E(new byte[0x8000], 0);
        this.c = (v & 1) != 0;
        this.d = new r();
        this.g = 0;
    }

    public final void a() {
        this.f.sampleMetadata(this.n * 1000000L / ((long)this.i.sampleRate), 1, this.m, 0, null);
    }

    @Override  // x3.m
    public void init(o o0) {
        this.e = o0;
        this.f = o0.track(0, 1);
        o0.endTracks();
    }

    @Override  // x3.m
    public int read(n n0, z z0) {
        boolean z3;
        long v9;
        C c0;
        int v = this.g;
        boolean z1 = true;
        if(v != 0) {
            byte[] arr_b = this.a;
            switch(v) {
                case 1: {
                    ((j)n0).peekFully(arr_b, 0, arr_b.length);
                    ((j)n0).resetPeekPosition();
                    this.g = 2;
                    return 0;
                }
                case 2: {
                    u.readStreamMarker(n0);
                    this.g = 3;
                    return 0;
                }
                case 3: {
                    t t0 = new t(this.i);
                    boolean z2 = false;
                    while(!z2) {
                        z2 = u.readMetadataBlock(n0, t0);
                        this.i = t0.flacStreamMetadata;
                    }
                    j4.a.checkNotNull(this.i);
                    this.j = Math.max(this.i.minFrameSize, 6);
                    this.f.format(this.i.getFormat(arr_b, this.h));
                    this.g = 4;
                    return 0;
                }
                case 4: {
                    this.k = u.getFrameStartMarker(n0);
                    o o0 = this.e;
                    long v1 = ((j)n0).getPosition();
                    long v2 = ((j)n0).getLength();
                    j4.a.checkNotNull(this.i);
                    j4.q q0 = this.i;
                    if(q0.seekTable != null) {
                        c0 = new v(q0, v1);
                    }
                    else if(v2 == -1L || q0.totalSamples <= 0L) {
                        c0 = new B(q0.getDurationUs());
                    }
                    else {
                        b b0 = new b(q0, this.k, v1, v2);
                        this.l = b0;
                        c0 = b0.getSeekMap();
                    }
                    o0.seekMap(c0);
                    this.g = 5;
                    return 0;
                }
                case 5: {
                    j4.a.checkNotNull(this.f);
                    j4.a.checkNotNull(this.i);
                    if(this.l != null && this.l.isSeeking()) {
                        return this.l.handlePendingSeek(n0, z0);
                    }
                    if(this.n == -1L) {
                        this.n = s.getFirstSampleNumber(n0, this.i);
                        return 0;
                    }
                    E e0 = this.b;
                    int v3 = e0.limit();
                    if(v3 < 0x8000) {
                        int v4 = ((j)n0).read(e0.data, v3, 0x8000 - v3);
                        if(v4 != -1) {
                            z1 = false;
                            e0.setLimit(v3 + v4);
                        }
                        else if(e0.bytesLeft() == 0) {
                            this.a();
                            return -1;
                        }
                    }
                    else {
                        z1 = false;
                    }
                    int v5 = e0.getPosition();
                    int v6 = this.m;
                    int v7 = this.j;
                    if(v6 < v7) {
                        e0.skipBytes(Math.min(v7 - v6, e0.bytesLeft()));
                    }
                    j4.a.checkNotNull(this.i);
                    int v8 = e0.getPosition();
                alab1:
                    while(true) {
                        r r0 = this.d;
                        if(v8 > e0.limit() - 16) {
                            if(z1) {
                                while(v8 <= e0.limit() - this.j) {
                                    e0.setPosition(v8);
                                    try {
                                        z3 = false;
                                        z3 = s.checkAndReadFrameHeader(e0, this.i, this.k, r0);
                                    }
                                    catch(IndexOutOfBoundsException unused_ex) {
                                    }
                                    if(e0.getPosition() > e0.limit()) {
                                        z3 = false;
                                    }
                                    if(z3) {
                                        e0.setPosition(v8);
                                        v9 = r0.sampleNumber;
                                        break alab1;
                                    }
                                    ++v8;
                                }
                                e0.setPosition(e0.limit());
                            }
                            else {
                                e0.setPosition(v8);
                            }
                            v9 = -1L;
                            break;
                        }
                        e0.setPosition(v8);
                        if(s.checkAndReadFrameHeader(e0, this.i, this.k, r0)) {
                            e0.setPosition(v8);
                            v9 = r0.sampleNumber;
                            break;
                        }
                        ++v8;
                    }
                    int v10 = e0.getPosition() - v5;
                    e0.setPosition(v5);
                    this.f.sampleData(e0, v10);
                    this.m += v10;
                    if(v9 != -1L) {
                        this.a();
                        this.m = 0;
                        this.n = v9;
                    }
                    if(e0.bytesLeft() < 16) {
                        System.arraycopy(e0.data, e0.getPosition(), e0.data, 0, e0.bytesLeft());
                        e0.reset(e0.bytesLeft());
                    }
                    return 0;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
        }
        this.h = u.readId3Metadata(n0, !this.c);
        this.g = 1;
        return 0;
    }

    @Override  // x3.m
    public void release() {
    }

    @Override  // x3.m
    public void seek(long v, long v1) {
        long v2 = 0L;
        if(Long.compare(v, 0L) == 0) {
            this.g = 0;
        }
        else {
            b b0 = this.l;
            if(b0 != null) {
                b0.setSeekTargetUs(v1);
            }
        }
        if(v1 != 0L) {
            v2 = -1L;
        }
        this.n = v2;
        this.m = 0;
        this.b.reset();
    }

    @Override  // x3.m
    public boolean sniff(n n0) {
        u.peekId3Metadata(n0, false);
        return u.checkAndPeekStreamMarker(n0);
    }
}

