package y3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import j4.Y;
import java.io.EOFException;
import java.util.Arrays;
import x3.B;
import x3.C;
import x3.F;
import x3.i;
import x3.j;
import x3.m;
import x3.n;
import x3.o;
import x3.q;
import x3.z;

public final class b implements m {
    public static final q FACTORY = null;
    public static final int FLAG_ENABLE_CONSTANT_BITRATE_SEEKING = 1;
    public final byte[] a;
    public final int b;
    public boolean c;
    public long d;
    public int e;
    public int f;
    public boolean g;
    public long h;
    public int i;
    public int j;
    public long k;
    public o l;
    public F m;
    public C n;
    public boolean o;
    public static final int[] p;
    public static final int[] q;
    public static final byte[] r;
    public static final byte[] s;
    public static final int t;

    static {
        b.FACTORY = new a(0);
        b.p = new int[]{13, 14, 16, 18, 20, 21, 27, 0x20, 6, 7, 6, 6, 1, 1, 1, 1};
        b.q = new int[]{18, 24, 33, 37, 41, 0x2F, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        b.r = Y.getUtf8Bytes("#!AMR\n");
        b.s = Y.getUtf8Bytes("#!AMR-WB\n");
        b.t = 61;
    }

    public b() {
        this(0);
    }

    public b(int v) {
        super();
        this.b = v;
        this.a = new byte[1];
        this.i = -1;
    }

    public final int a(n n0) {
        ((j)n0).resetPeekPosition();
        ((j)n0).peekFully(this.a, 0, 1);
        int v = this.a[0];
        if((v & 0x83) > 0) {
            throw new ParserException("Invalid padding bits for frame header " + v);
        }
        int v1 = v >> 3 & 15;
        boolean z = this.c;
        if((!z || v1 >= 10 && v1 <= 13) && (z || v1 >= 12 && v1 <= 14)) {
            throw new ParserException("Illegal AMR " + (this.c ? "WB" : "NB") + " frame type " + v1);
        }
        return z ? b.q[v1] : b.p[v1];
    }

    public final boolean b(n n0) {
        ((j)n0).resetPeekPosition();
        byte[] arr_b = b.r;
        byte[] arr_b1 = new byte[arr_b.length];
        ((j)n0).peekFully(arr_b1, 0, arr_b.length);
        if(Arrays.equals(arr_b1, arr_b)) {
            this.c = false;
            ((j)n0).skipFully(arr_b.length);
            return true;
        }
        ((j)n0).resetPeekPosition();
        byte[] arr_b2 = b.s;
        byte[] arr_b3 = new byte[arr_b2.length];
        ((j)n0).peekFully(arr_b3, 0, arr_b2.length);
        if(Arrays.equals(arr_b3, arr_b2)) {
            this.c = true;
            ((j)n0).skipFully(arr_b2.length);
            return true;
        }
        return false;
    }

    @Override  // x3.m
    public void init(o o0) {
        this.l = o0;
        this.m = o0.track(0, 1);
        o0.endTracks();
    }

    @Override  // x3.m
    public int read(n n0, z z0) {
        int v3;
        j j0 = (j)n0;
        if(j0.getPosition() == 0L && !this.b(j0)) {
            throw new ParserException("Could not find AMR header.");
        }
        if(!this.o) {
            this.o = true;
            this.m.format(Format.createAudioSampleFormat(null, (this.c ? "audio/amr-wb" : "audio/3gpp"), null, -1, b.t, 1, (this.c ? 16000 : 8000), -1, null, null, 0, null));
        }
        if(this.f == 0) {
            try {
                int v = this.a(j0);
                this.e = v;
                this.f = v;
                if(this.i == -1) {
                    goto label_11;
                }
                goto label_13;
            }
            catch(EOFException unused_ex) {
                goto label_24;
            }
        label_11:
            this.h = j0.getPosition();
            this.i = this.e;
        label_13:
            if(this.i == this.e) {
                ++this.j;
            }
        }
        int v1 = this.m.sampleData(j0, this.f, true);
        if(v1 == -1) {
        label_24:
            v3 = -1;
        }
        else {
            int v2 = this.f - v1;
            this.f = v2;
            v3 = 0;
            if(v2 <= 0) {
                this.m.sampleMetadata(this.k + this.d, 1, this.e, 0, null);
                this.d += 20000L;
            }
        }
        long v4 = j0.getLength();
        if(!this.g) {
            if((this.b & 1) == 0 || v4 == -1L) {
            label_36:
                B b0 = new B(0x8000000000000001L);
                this.n = b0;
                this.l.seekMap(b0);
                this.g = true;
            }
            else {
                int v5 = this.i;
                if(v5 != -1 && v5 != this.e) {
                    goto label_36;
                }
                else if(this.j >= 20 || v3 == -1) {
                    i i0 = new i(v4, this.h, ((int)(((long)(v5 * 8)) * 1000000L / 20000L)), v5);
                    this.n = i0;
                    this.l.seekMap(i0);
                    this.g = true;
                    return v3;
                }
            }
        }
        return v3;
    }

    @Override  // x3.m
    public void release() {
    }

    @Override  // x3.m
    public void seek(long v, long v1) {
        this.d = 0L;
        this.e = 0;
        this.f = 0;
        if(v != 0L) {
            C c0 = this.n;
            if(c0 instanceof i) {
                this.k = ((i)c0).getTimeUsAtPosition(v);
                return;
            }
        }
        this.k = 0L;
    }

    @Override  // x3.m
    public boolean sniff(n n0) {
        return this.b(n0);
    }
}

