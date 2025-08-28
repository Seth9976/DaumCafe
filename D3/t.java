package D3;

import A3.b;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import j4.E;
import java.util.ArrayDeque;
import java.util.ArrayList;
import t3.d;
import x3.C;
import x3.D;
import x3.F;
import x3.m;
import x3.n;
import x3.o;
import x3.q;
import x3.w;
import x3.z;

public final class t implements C, m {
    public static final q FACTORY = null;
    public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 1;
    public final int a;
    public final E b;
    public final E c;
    public final E d;
    public final E e;
    public final ArrayDeque f;
    public int g;
    public int h;
    public long i;
    public int j;
    public E k;
    public int l;
    public int m;
    public int n;
    public int o;
    public o p;
    public s[] q;
    public long[][] r;
    public int s;
    public long t;
    public boolean u;

    static {
        t.FACTORY = new b(10);
    }

    public t() {
        this(0);
    }

    public t(int v) {
        super();
        this.a = v;
        this.e = new E(16);
        this.f = new ArrayDeque();
        this.b = new E(j4.C.NAL_START_CODE);
        this.c = new E(4);
        this.d = new E();
        this.l = -1;
    }

    public final void a(long v) {
        long v7;
        ArrayList arrayList2;
        int v2;
        Metadata metadata1;
        while(true) {
            ArrayDeque arrayDeque0 = this.f;
            if(arrayDeque0.isEmpty() || ((a)arrayDeque0.peek()).endPosition != v) {
                break;
            }
            a a0 = (a)arrayDeque0.pop();
            if(a0.type == 0x6D6F6F76) {
                ArrayList arrayList0 = new ArrayList();
                w w0 = new w();
                D3.b b0 = a0.getLeafAtomOfType(0x75647461);
                Metadata metadata0 = null;
                if(b0 == null) {
                    metadata1 = null;
                }
                else {
                    metadata1 = j.parseUdta(b0, this.u);
                    if(metadata1 != null) {
                        w0.setFromMetadata(metadata1);
                    }
                }
                a a1 = a0.getContainerAtomOfType(0x6D657461);
                if(a1 != null) {
                    metadata0 = j.parseMdtaFromMeta(a1);
                }
                boolean z = (this.a & 1) != 0;
                ArrayList arrayList1 = new ArrayList();
                int v1 = 0;
                while(v1 < a0.containerChildren.size()) {
                    a a2 = (a)a0.containerChildren.get(v1);
                    if(a2.type == 1953653099) {
                        v2 = v1;
                        arrayList2 = arrayList1;
                        x x0 = j.parseTrak(a2, a0.getLeafAtomOfType(0x6D766864), 0x8000000000000001L, null, z, this.u);
                        if(x0 != null) {
                            A a3 = j.parseStbl(x0, a2.getContainerAtomOfType(0x6D646961).getContainerAtomOfType(1835626086).getContainerAtomOfType(1937007212), w0);
                            if(a3.sampleCount != 0) {
                                arrayList2.add(a3);
                            }
                        }
                    }
                    else {
                        v2 = v1;
                        arrayList2 = arrayList1;
                    }
                    v1 = v2 + 1;
                    arrayList1 = arrayList2;
                }
                ArrayList arrayList3 = arrayList1;
                int v3 = arrayList3.size();
                long v4 = 0x8000000000000001L;
                int v5 = 0;
                int v6 = -1;
                while(true) {
                    v7 = 0L;
                    if(v5 >= v3) {
                        break;
                    }
                    A a4 = (A)arrayList3.get(v5);
                    x x1 = a4.track;
                    long v8 = x1.durationUs == 0x8000000000000001L ? a4.durationUs : x1.durationUs;
                    long v9 = Math.max(v4, v8);
                    s s0 = new s(x1, a4, this.p.track(v5, x1.type));
                    Format format0 = x1.format.copyWithMaxInputSize(a4.maximumSize + 30);
                    if(x1.type == 2 && v8 > 0L) {
                        int v10 = a4.sampleCount;
                        if(v10 > 1) {
                            format0 = format0.copyWithFrameRate(((float)v10) / (((float)v8) / 1000000.0f));
                        }
                    }
                    Format format1 = r.getFormatWithMetadata(x1.type, format0, metadata1, metadata0, w0);
                    s0.trackOutput.format(format1);
                    if(x1.type == 2 && v6 == -1) {
                        v6 = arrayList0.size();
                    }
                    arrayList0.add(s0);
                    ++v5;
                    v4 = v9;
                }
                this.s = v6;
                this.t = v4;
                s[] arr_s = (s[])arrayList0.toArray(new s[0]);
                this.q = arr_s;
                long[][] arr2_v = new long[arr_s.length][];
                int[] arr_v = new int[arr_s.length];
                long[] arr_v1 = new long[arr_s.length];
                boolean[] arr_z = new boolean[arr_s.length];
                for(int v11 = 0; v11 < arr_s.length; ++v11) {
                    arr2_v[v11] = new long[arr_s[v11].sampleTable.sampleCount];
                    arr_v1[v11] = arr_s[v11].sampleTable.timestampsUs[0];
                }
                int v12 = 0;
                while(v12 < arr_s.length) {
                    int v13 = -1;
                    long v14 = 0x7FFFFFFFFFFFFFFFL;
                    for(int v15 = 0; v15 < arr_s.length; ++v15) {
                        if(!arr_z[v15]) {
                            long v16 = arr_v1[v15];
                            if(v16 <= v14) {
                                v13 = v15;
                                v14 = v16;
                            }
                        }
                    }
                    int v17 = arr_v[v13];
                    long[] arr_v2 = arr2_v[v13];
                    arr_v2[v17] = v7;
                    A a5 = arr_s[v13].sampleTable;
                    v7 += (long)a5.sizes[v17];
                    int v18 = v17 + 1;
                    arr_v[v13] = v18;
                    if(v18 < arr_v2.length) {
                        arr_v1[v13] = a5.timestampsUs[v18];
                    }
                    else {
                        arr_z[v13] = true;
                        ++v12;
                    }
                }
                this.r = arr2_v;
                this.p.endTracks();
                this.p.seekMap(this);
                arrayDeque0.clear();
                this.g = 2;
            }
            else if(!arrayDeque0.isEmpty()) {
                ((a)arrayDeque0.peek()).add(a0);
            }
        }
        if(this.g != 2) {
            this.g = 0;
            this.j = 0;
        }
    }

    @Override  // x3.C
    public long getDurationUs() {
        return this.t;
    }

    @Override  // x3.C
    public x3.A getSeekPoints(long v) {
        long v8;
        long v7;
        long v6;
        long v4;
        s[] arr_s = this.q;
        if(arr_s.length == 0) {
            return new x3.A(D.START);
        }
        int v1 = this.s;
        if(v1 == -1) {
            v4 = 0x7FFFFFFFFFFFFFFFL;
            v8 = -1L;
            v6 = 0x8000000000000001L;
        }
        else {
            A a0 = arr_s[v1].sampleTable;
            int v2 = a0.getIndexOfEarlierOrEqualSynchronizationSample(v);
            if(v2 == -1) {
                v2 = a0.getIndexOfLaterOrEqualSynchronizationSample(v);
            }
            if(v2 == -1) {
                return new x3.A(D.START);
            }
            long v3 = a0.timestampsUs[v2];
            v4 = a0.offsets[v2];
            if(v3 >= v || v2 >= a0.sampleCount - 1) {
                v7 = -1L;
                v6 = 0x8000000000000001L;
            }
            else {
                int v5 = a0.getIndexOfLaterOrEqualSynchronizationSample(v);
                if(v5 == -1 || v5 == v2) {
                    v7 = -1L;
                    v6 = 0x8000000000000001L;
                }
                else {
                    v6 = a0.timestampsUs[v5];
                    v7 = a0.offsets[v5];
                }
            }
            v8 = v7;
            v = v3;
        }
        for(int v9 = 0; true; ++v9) {
            s[] arr_s1 = this.q;
            if(v9 >= arr_s1.length) {
                break;
            }
            if(v9 != this.s) {
                A a1 = arr_s1[v9].sampleTable;
                int v10 = a1.getIndexOfEarlierOrEqualSynchronizationSample(v);
                if(v10 == -1) {
                    v10 = a1.getIndexOfLaterOrEqualSynchronizationSample(v);
                }
                if(v10 != -1) {
                    v4 = Math.min(a1.offsets[v10], v4);
                }
                if(v6 != 0x8000000000000001L) {
                    int v11 = a1.getIndexOfEarlierOrEqualSynchronizationSample(v6);
                    if(v11 == -1) {
                        v11 = a1.getIndexOfLaterOrEqualSynchronizationSample(v6);
                    }
                    if(v11 != -1) {
                        v8 = Math.min(a1.offsets[v11], v8);
                    }
                }
            }
        }
        D d0 = new D(v, v4);
        return v6 == 0x8000000000000001L ? new x3.A(d0) : new x3.A(d0, new D(v6, v8));
    }

    @Override  // x3.m
    public void init(o o0) {
        this.p = o0;
    }

    @Override  // x3.C
    public boolean isSeekable() {
        return true;
    }

    @Override  // x3.m
    public int read(n n0, z z0) {
        boolean z2;
        boolean z1;
        while(true) {
            int v = this.g;
            ArrayDeque arrayDeque0 = this.f;
            E e0 = this.d;
            if(v != 0) {
                switch(v) {
                    case 1: {
                        long v26 = this.i - ((long)this.j);
                        long v27 = ((x3.j)n0).getPosition();
                        E e2 = this.k;
                        if(e2 != null) {
                            ((x3.j)n0).readFully(e2.data, this.j, ((int)v26));
                            if(this.h == 0x66747970) {
                                E e3 = this.k;
                                e3.setPosition(8);
                                if(e3.readInt() != 0x71742020) {
                                    z1 = false;
                                    e3.skipBytes(4);
                                    while(true) {
                                        if(e3.bytesLeft() <= 0) {
                                            goto label_117;
                                        }
                                        if(e3.readInt() == 0x71742020) {
                                            break;
                                        }
                                    }
                                }
                                z1 = true;
                            label_117:
                                this.u = z1;
                            }
                            else if(!arrayDeque0.isEmpty()) {
                                ((a)arrayDeque0.peek()).add(new D3.b(this.h, this.k));
                            }
                            z2 = false;
                        }
                        else if(v26 < 0x40000L) {
                            ((x3.j)n0).skipFully(((int)v26));
                            z2 = false;
                        }
                        else {
                            z0.position = ((x3.j)n0).getPosition() + v26;
                            z2 = true;
                        }
                        this.a(v27 + v26);
                        if(!z2 || this.g == 2) {
                            continue;
                        }
                        return 1;
                    }
                    case 2: {
                        long v1 = ((x3.j)n0).getPosition();
                        if(this.l == -1) {
                            int v2 = 1;
                            int v3 = 1;
                            int v4 = -1;
                            int v5 = -1;
                            long v6 = 0x7FFFFFFFFFFFFFFFL;
                            long v7 = 0x7FFFFFFFFFFFFFFFL;
                            long v8 = 0x7FFFFFFFFFFFFFFFL;
                            for(int v9 = 0; true; ++v9) {
                                s[] arr_s = this.q;
                                if(v9 >= arr_s.length) {
                                    break;
                                }
                                s s0 = arr_s[v9];
                                int v10 = s0.sampleIndex;
                                A a0 = s0.sampleTable;
                                if(v10 != a0.sampleCount) {
                                    long v11 = a0.offsets[v10];
                                    long v12 = this.r[v9][v10];
                                    long v13 = v11 - v1;
                                    int v14 = v13 < 0L || v13 >= 0x40000L ? 1 : 0;
                                    if(v14 == 0 && v2 != 0 || v14 == v2 && v13 < v8) {
                                        v5 = v9;
                                        v2 = v14;
                                        v8 = v13;
                                        v7 = v12;
                                    }
                                    if(v12 < v6) {
                                        v4 = v9;
                                        v3 = v14;
                                        v6 = v12;
                                    }
                                }
                            }
                            int v15 = v6 == 0x7FFFFFFFFFFFFFFFL || v3 == 0 || v7 < v6 + 0xA00000L ? v5 : v4;
                            this.l = v15;
                            if(v15 == -1) {
                                return -1;
                            }
                        }
                        s s1 = this.q[this.l];
                        F f0 = s1.trackOutput;
                        int v16 = s1.sampleIndex;
                        long v17 = s1.sampleTable.offsets[v16];
                        int v18 = s1.sampleTable.sizes[v16];
                        long v19 = v17 - v1 + ((long)this.m);
                        if(v19 >= 0L && v19 < 0x40000L) {
                            if(s1.track.sampleTransformation == 1) {
                                v19 += 8L;
                                v18 -= 8;
                            }
                            ((x3.j)n0).skipFully(((int)v19));
                            x x0 = s1.track;
                            int v20 = x0.nalUnitLengthFieldLength;
                            if(v20 == 0) {
                                if("audio/ac4".equals(x0.format.sampleMimeType)) {
                                    if(this.n == 0) {
                                        d.getAc4SampleHeader(v18, e0);
                                        f0.sampleData(e0, 7);
                                        this.n += 7;
                                    }
                                    v18 += 7;
                                }
                                int v24;
                                while((v24 = this.n) < v18) {
                                    int v25 = f0.sampleData(((x3.j)n0), v18 - v24, false);
                                    this.m += v25;
                                    this.n += v25;
                                    this.o -= v25;
                                }
                            }
                            else {
                                E e1 = this.c;
                                byte[] arr_b = e1.data;
                                arr_b[0] = 0;
                                arr_b[1] = 0;
                                arr_b[2] = 0;
                                while(this.n < v18) {
                                    int v21 = this.o;
                                    if(v21 == 0) {
                                        ((x3.j)n0).readFully(arr_b, 4 - v20, v20);
                                        this.m += v20;
                                        e1.setPosition(0);
                                        int v22 = e1.readInt();
                                        if(v22 < 0) {
                                            throw new ParserException("Invalid NAL length");
                                        }
                                        this.o = v22;
                                        this.b.setPosition(0);
                                        f0.sampleData(this.b, 4);
                                        this.n += 4;
                                        v18 += 4 - v20;
                                    }
                                    else {
                                        int v23 = f0.sampleData(((x3.j)n0), v21, false);
                                        this.m += v23;
                                        this.n += v23;
                                        this.o -= v23;
                                    }
                                }
                            }
                            f0.sampleMetadata(s1.sampleTable.timestampsUs[v16], s1.sampleTable.flags[v16], v18, 0, null);
                            ++s1.sampleIndex;
                            this.l = -1;
                            this.m = 0;
                            this.n = 0;
                            this.o = 0;
                            return 0;
                        }
                        z0.position = v17;
                        return 1;
                    }
                    default: {
                        throw new IllegalStateException();
                    }
                }
            }
            E e4 = this.e;
            if(this.j == 0) {
                if(!((x3.j)n0).readFully(e4.data, 0, 8, true)) {
                    return -1;
                }
                this.j = 8;
                e4.setPosition(0);
                this.i = e4.readUnsignedInt();
                this.h = e4.readInt();
            }
            long v28 = this.i;
            if(v28 == 1L) {
                ((x3.j)n0).readFully(e4.data, 8, 8);
                this.j += 8;
                this.i = e4.readUnsignedLongToLong();
            }
            else if(v28 == 0L) {
                long v29 = ((x3.j)n0).getLength();
                if(v29 == -1L && !arrayDeque0.isEmpty()) {
                    v29 = ((a)arrayDeque0.peek()).endPosition;
                }
                if(v29 != -1L) {
                    this.i = v29 - ((x3.j)n0).getPosition() + ((long)this.j);
                }
            }
            int v30 = this.j;
            if(this.i < ((long)v30)) {
                break;
            }
            switch(this.h) {
                case 1701082227: 
                case 0x6D646961: 
                case 0x6D657461: 
                case 1835626086: 
                case 0x6D6F6F76: 
                case 1937007212: 
                case 1953653099: {
                    long v31 = ((x3.j)n0).getPosition() + this.i - ((long)this.j);
                    if(this.i != ((long)this.j) && this.h == 0x6D657461) {
                        e0.reset(8);
                        ((x3.j)n0).peekFully(e0.data, 0, 8);
                        e0.skipBytes(4);
                        if(e0.readInt() == 0x68646C72) {
                            ((x3.j)n0).resetPeekPosition();
                        }
                        else {
                            ((x3.j)n0).skipFully(4);
                        }
                    }
                    arrayDeque0.push(new a(this.h, v31));
                    if(this.i == ((long)this.j)) {
                        this.a(v31);
                    }
                    else {
                        goto label_179;
                    }
                    break;
                }
                case 0x636F3634: 
                case 0x63747473: 
                case 1701606260: 
                case 0x66747970: 
                case 0x68646C72: 
                case 0x696C7374: 
                case 1801812339: 
                case 0x6D646864: 
                case 0x6D766864: 
                case 1937007471: 
                case 1937011555: 
                case 1937011556: 
                case 1937011571: 
                case 1937011578: 
                case 1937011827: 
                case 1937013298: 
                case 0x746B6864: 
                case 0x75647461: {
                    j4.a.checkState(v30 == 8);
                    j4.a.checkState(this.i <= 0x7FFFFFFFL);
                    E e5 = new E(((int)this.i));
                    this.k = e5;
                    System.arraycopy(e4.data, 0, e5.data, 0, 8);
                    this.g = 1;
                    break;
                }
                default: {
                    this.k = null;
                    this.g = 1;
                }
            }
            continue;
        label_179:
            this.g = 0;
            this.j = 0;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    @Override  // x3.m
    public void release() {
    }

    @Override  // x3.m
    public void seek(long v, long v1) {
        this.f.clear();
        this.j = 0;
        this.l = -1;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        if(v == 0L) {
            this.g = 0;
            this.j = 0;
            return;
        }
        s[] arr_s = this.q;
        if(arr_s != null) {
            for(int v2 = 0; v2 < arr_s.length; ++v2) {
                s s0 = arr_s[v2];
                A a0 = s0.sampleTable;
                int v3 = a0.getIndexOfEarlierOrEqualSynchronizationSample(v1);
                if(v3 == -1) {
                    v3 = a0.getIndexOfLaterOrEqualSynchronizationSample(v1);
                }
                s0.sampleIndex = v3;
            }
        }
    }

    @Override  // x3.m
    public boolean sniff(n n0) {
        return D3.w.sniffUnfragmented(n0);
    }
}

