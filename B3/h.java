package B3;

import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import j4.C;
import j4.E;
import j4.Y;
import j4.a;
import j4.v;
import j4.w;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import x3.F;
import x3.m;
import x3.n;
import x3.o;
import x3.q;
import x3.z;

public final class h implements m {
    public long A;
    public long B;
    public w C;
    public w D;
    public boolean E;
    public boolean F;
    public static final q FACTORY = null;
    public static final int FLAG_DISABLE_SEEK_FOR_CUES = 1;
    public int G;
    public long H;
    public long I;
    public int J;
    public int K;
    public int[] L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int X;
    public byte Y;
    public boolean Z;
    public final b a;
    public o a0;
    public final j b;
    public static final byte[] b0;
    public final SparseArray c;
    public static final byte[] c0;
    public final boolean d;
    public static final byte[] d0;
    public final E e;
    public static final UUID e0;
    public final E f;
    public final E g;
    public final E h;
    public final E i;
    public final E j;
    public final E k;
    public final E l;
    public final E m;
    public final E n;
    public ByteBuffer o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public f u;
    public boolean v;
    public int w;
    public long x;
    public boolean y;
    public long z;

    static {
        h.FACTORY = new A3.b(5);
        h.b0 = new byte[]{49, 10, 0x30, 0x30, 58, 0x30, 0x30, 58, 0x30, 0x30, 44, 0x30, 0x30, 0x30, 0x20, 45, 45, 62, 0x20, 0x30, 0x30, 58, 0x30, 0x30, 58, 0x30, 0x30, 44, 0x30, 0x30, 0x30, 10};
        h.c0 = Y.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
        h.d0 = new byte[]{68, 105, 97, 108, 0x6F, 103, 0x75, 101, 58, 0x20, 0x30, 58, 0x30, 0x30, 58, 0x30, 0x30, 58, 0x30, 0x30, 44, 0x30, 58, 0x30, 0x30, 58, 0x30, 0x30, 58, 0x30, 0x30, 44};
        h.e0 = new UUID(0x100000000001000L, 0x800000AA00389B71L);
    }

    public h() {
        this(0);
    }

    public h(int v) {
        b b0 = new b();
        super();
        this.q = -1L;
        this.r = 0x8000000000000001L;
        this.s = 0x8000000000000001L;
        this.t = 0x8000000000000001L;
        this.z = -1L;
        this.A = -1L;
        this.B = 0x8000000000000001L;
        this.a = b0;
        b0.init(new e(this));
        this.d = (v & 1) == 0;
        this.b = new j();
        this.c = new SparseArray();
        this.g = new E(4);
        this.h = new E(ByteBuffer.allocate(4).putInt(-1).array());
        this.i = new E(4);
        this.e = new E(C.NAL_START_CODE);
        this.f = new E(4);
        this.j = new E();
        this.k = new E();
        this.l = new E(8);
        this.m = new E();
        this.n = new E();
    }

    public final void a(f f0, long v, int v1, int v2, int v3) {
        int v8;
        int v7;
        int v6;
        byte[] arr_b1;
        int v4;
        g g0 = f0.trueHdSampleRechunker;
        if(g0 == null) {
            if(!"S_TEXT/UTF8".equals(f0.codecId) && !"S_TEXT/ASS".equals(f0.codecId)) {
                v4 = v2;
            }
            else if(this.K > 1) {
                v.w("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                v4 = v2;
            }
            else {
                long v5 = this.I;
                if(v5 == 0x8000000000000001L) {
                    v.w("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    v4 = v2;
                }
                else {
                    String s = f0.codecId;
                    E e0 = this.k;
                    byte[] arr_b = e0.data;
                    s.getClass();
                    if(s.equals("S_TEXT/ASS")) {
                        arr_b1 = h.b("%01d:%02d:%02d:%02d", v5, 10000L);
                        v6 = 21;
                    }
                    else {
                        if(!s.equals("S_TEXT/UTF8")) {
                            throw new IllegalArgumentException();
                        }
                        arr_b1 = h.b("%02d:%02d:%02d,%03d", v5, 1000L);
                        v6 = 19;
                    }
                    System.arraycopy(arr_b1, 0, arr_b, v6, arr_b1.length);
                    f0.output.sampleData(e0, e0.limit());
                    v4 = e0.limit() + v2;
                }
            }
            if((v1 & 0x10000000) == 0) {
                v8 = v1;
                v7 = v4;
            }
            else if(this.K > 1) {
                v7 = v4;
                v8 = v1 & 0xEFFFFFFF;
            }
            else {
                int v9 = this.n.limit();
                f0.output.sampleData(this.n, v9);
                v8 = v1;
                v7 = v4 + v9;
            }
            f0.output.sampleMetadata(v, v8, v7, v3, f0.cryptoData);
        }
        else {
            g0.sampleMetadata(f0, v, v1, v2, v3);
        }
        this.F = true;
    }

    public static byte[] b(String s, long v, long v1) {
        a.checkArgument(v != 0x8000000000000001L);
        long v2 = v - ((long)(((int)(v / 3600000000L)) * 3600)) * 1000000L;
        long v3 = v2 - ((long)(((int)(v2 / 60000000L)) * 60)) * 1000000L;
        return Y.getUtf8Bytes(String.format(Locale.US, s, ((int)(v / 3600000000L)), ((int)(v2 / 60000000L)), ((int)(v3 / 1000000L)), ((int)((v3 - ((long)(((int)(v3 / 1000000L)))) * 1000000L) / v1))));
    }

    public final void c(n n0, int v) {
        E e0 = this.g;
        if(e0.limit() >= v) {
            return;
        }
        if(e0.capacity() < v) {
            e0.reset(Arrays.copyOf(e0.data, Math.max(e0.data.length * 2, v)), e0.limit());
        }
        ((x3.j)n0).readFully(e0.data, e0.limit(), v - e0.limit());
        e0.setLimit(v);
    }

    public final void d() {
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = 0;
        this.Y = 0;
        this.Z = false;
        this.j.reset();
    }

    public final long e(long v) {
        long v1 = this.r;
        if(v1 == 0x8000000000000001L) {
            throw new ParserException("Can\'t scale timecode prior to timecodeScale being set.");
        }
        return Y.scaleLargeTimestamp(v, v1, 1000L);
    }

    public final int f(n n0, f f0, int v) {
        int v16;
        int v21;
        if("S_TEXT/UTF8".equals(f0.codecId)) {
            this.g(n0, h.b0, v);
            int v1 = this.S;
            this.d();
            return v1;
        }
        if("S_TEXT/ASS".equals(f0.codecId)) {
            this.g(n0, h.d0, v);
            int v2 = this.S;
            this.d();
            return v2;
        }
        F f1 = f0.output;
        boolean z = true;
        E e0 = this.j;
        if(!this.U) {
            E e1 = this.g;
            if(f0.hasContentEncryption) {
                this.O &= 0xBFFFFFFF;
                if(!this.V) {
                    ((x3.j)n0).readFully(e1.data, 0, 1);
                    ++this.R;
                    byte b = e1.data[0];
                    if((b & 0x80) == 0x80) {
                        throw new ParserException("Extension bit is set in signal byte");
                    }
                    this.Y = b;
                    this.V = true;
                }
                int v3 = this.Y;
                if((v3 & 1) == 1) {
                    boolean z1 = (v3 & 2) == 2;
                    this.O |= 0x40000000;
                    if(!this.Z) {
                        ((x3.j)n0).readFully(this.l.data, 0, 8);
                        this.R += 8;
                        this.Z = true;
                        e1.data[0] = (byte)((z1 ? 0x80 : 0) | 8);
                        e1.setPosition(0);
                        f1.sampleData(e1, 1);
                        ++this.S;
                        this.l.setPosition(0);
                        f1.sampleData(this.l, 8);
                        this.S += 8;
                    }
                    if(z1) {
                        if(!this.W) {
                            ((x3.j)n0).readFully(e1.data, 0, 1);
                            ++this.R;
                            e1.setPosition(0);
                            this.X = e1.readUnsignedByte();
                            this.W = true;
                        }
                        int v4 = this.X * 4;
                        e1.reset(v4);
                        ((x3.j)n0).readFully(e1.data, 0, v4);
                        this.R += v4;
                        int v5 = (short)(this.X / 2 + 1);
                        int v6 = v5 * 6 + 2;
                        if(this.o == null || this.o.capacity() < v6) {
                            this.o = ByteBuffer.allocate(v6);
                        }
                        this.o.position(0);
                        this.o.putShort(((short)v5));
                        int v7 = 0;
                        int v8;
                        for(v8 = 0; true; v8 = v10) {
                            int v9 = this.X;
                            if(v7 >= v9) {
                                break;
                            }
                            int v10 = e1.readUnsignedIntToInt();
                            if(v7 % 2 == 0) {
                                this.o.putShort(((short)(v10 - v8)));
                            }
                            else {
                                this.o.putInt(v10 - v8);
                            }
                            ++v7;
                        }
                        int v11 = v - this.R - v8;
                        if(v9 % 2 == 1) {
                            this.o.putInt(v11);
                        }
                        else {
                            this.o.putShort(((short)v11));
                            this.o.putInt(0);
                        }
                        byte[] arr_b = this.o.array();
                        this.m.reset(arr_b, v6);
                        f1.sampleData(this.m, v6);
                        this.S += v6;
                    }
                }
            }
            else {
                byte[] arr_b1 = f0.sampleStrippedBytes;
                if(arr_b1 != null) {
                    e0.reset(arr_b1, arr_b1.length);
                }
            }
            if(f0.maxBlockAdditionId > 0) {
                this.O |= 0x10000000;
                this.n.reset();
                e1.reset(4);
                byte[] arr_b2 = e1.data;
                arr_b2[0] = (byte)(v >> 24 & 0xFF);
                arr_b2[1] = (byte)(v >> 16 & 0xFF);
                arr_b2[2] = (byte)(v >> 8 & 0xFF);
                arr_b2[3] = (byte)(v & 0xFF);
                f1.sampleData(e1, 4);
                this.S += 4;
            }
            this.U = true;
        }
        int v12 = e0.limit() + v;
        if("V_MPEG4/ISO/AVC".equals(f0.codecId) || "V_MPEGH/ISO/HEVC".equals(f0.codecId)) {
            E e2 = this.f;
            byte[] arr_b3 = e2.data;
            arr_b3[0] = 0;
            arr_b3[1] = 0;
            arr_b3[2] = 0;
            int v17 = f0.nalUnitLengthFieldLength;
            while(this.R < v12) {
                int v18 = this.T;
                if(v18 == 0) {
                    int v19 = Math.min(v17, e0.bytesLeft());
                    ((x3.j)n0).readFully(arr_b3, 4 - v17 + v19, v17 - v19);
                    if(v19 > 0) {
                        e0.readBytes(arr_b3, 4 - v17, v19);
                    }
                    this.R += v17;
                    e2.setPosition(0);
                    this.T = e2.readUnsignedIntToInt();
                    this.e.setPosition(0);
                    f1.sampleData(this.e, 4);
                    this.S += 4;
                }
                else {
                    int v20 = e0.bytesLeft();
                    if(v20 > 0) {
                        v21 = Math.min(v18, v20);
                        f1.sampleData(e0, v21);
                    }
                    else {
                        v21 = f1.sampleData(n0, v18, false);
                    }
                    this.R += v21;
                    this.S += v21;
                    this.T -= v21;
                }
            }
        }
        else {
            if(f0.trueHdSampleRechunker != null) {
                if(e0.limit() != 0) {
                    z = false;
                }
                a.checkState(z);
                f0.trueHdSampleRechunker.startSample(n0);
            }
            int v13;
            while((v13 = this.R) < v12) {
                int v14 = v12 - v13;
                int v15 = e0.bytesLeft();
                if(v15 > 0) {
                    v16 = Math.min(v14, v15);
                    f1.sampleData(e0, v16);
                }
                else {
                    v16 = f1.sampleData(n0, v14, false);
                }
                this.R += v16;
                this.S += v16;
            }
        }
        if("A_VORBIS".equals(f0.codecId)) {
            this.h.setPosition(0);
            f1.sampleData(this.h, 4);
            this.S += 4;
        }
        int v22 = this.S;
        this.d();
        return v22;
    }

    public final void g(n n0, byte[] arr_b, int v) {
        int v1 = arr_b.length + v;
        E e0 = this.k;
        if(e0.capacity() < v1) {
            e0.data = Arrays.copyOf(arr_b, v1 + v);
        }
        else {
            System.arraycopy(arr_b, 0, e0.data, 0, arr_b.length);
        }
        ((x3.j)n0).readFully(e0.data, arr_b.length, v);
        e0.reset(v1);
    }

    @Override  // x3.m
    public final void init(o o0) {
        this.a0 = o0;
    }

    @Override  // x3.m
    public final int read(n n0, z z0) {
        this.F = false;
        boolean z1 = true;
        while(z1 && !this.F) {
            z1 = this.a.read(n0);
            if(z1) {
                long v1 = ((x3.j)n0).getPosition();
                if(this.y) {
                    this.A = v1;
                    z0.position = this.z;
                    this.y = false;
                    return 1;
                }
                if(this.v) {
                    long v2 = this.A;
                    if(v2 != -1L) {
                        z0.position = v2;
                        this.A = -1L;
                        return 1;
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        if(!z1) {
            for(int v = 0; true; ++v) {
                SparseArray sparseArray0 = this.c;
                if(v >= sparseArray0.size()) {
                    break;
                }
                ((f)sparseArray0.valueAt(v)).outputPendingSampleMetadata();
            }
            return -1;
        }
        return 0;
    }

    @Override  // x3.m
    public final void release() {
    }

    @Override  // x3.m
    public void seek(long v, long v1) {
        this.B = 0x8000000000000001L;
        this.G = 0;
        this.a.reset();
        this.b.reset();
        this.d();
        for(int v2 = 0; true; ++v2) {
            SparseArray sparseArray0 = this.c;
            if(v2 >= sparseArray0.size()) {
                break;
            }
            ((f)sparseArray0.valueAt(v2)).reset();
        }
    }

    @Override  // x3.m
    public final boolean sniff(n n0) {
        return new i().sniff(n0);
    }
}

