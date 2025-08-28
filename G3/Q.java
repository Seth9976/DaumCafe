package G3;

import com.google.android.exoplayer2.Format;
import j4.C;
import j4.E;
import java.util.Collections;
import net.daum.android.cafe.widget.errorlayout.d;
import x3.F;
import x3.o;

public final class q implements j {
    public final D a;
    public String b;
    public F c;
    public p d;
    public boolean e;
    public final boolean[] f;
    public final u g;
    public final u h;
    public final u i;
    public final u j;
    public final u k;
    public long l;
    public long m;
    public final E n;

    public q(D d0) {
        super();
        this.a = d0;
        this.f = new boolean[3];
        this.g = new u(0x20, 0x80);
        this.h = new u(33, 0x80);
        this.i = new u(34, 0x80);
        this.j = new u(39, 0x80);
        this.k = new u(40, 0x80);
        this.n = new E();
    }

    public final void a(byte[] arr_b, int v, int v1) {
        this.d.readNalUnitData(arr_b, v, v1);
        if(!this.e) {
            this.g.appendToNalUnit(arr_b, v, v1);
            this.h.appendToNalUnit(arr_b, v, v1);
            this.i.appendToNalUnit(arr_b, v, v1);
        }
        this.j.appendToNalUnit(arr_b, v, v1);
        this.k.appendToNalUnit(arr_b, v, v1);
    }

    @Override  // G3.j
    public void consume(E e0) {
        int v46;
        float f3;
        int v35;
        u u6;
        u u5;
        int v24;
        u u4;
        u u3;
        int v13;
        int v12;
        int v11;
        byte[] arr_b1;
        int v9;
        while(e0.bytesLeft() > 0) {
            int v = e0.getPosition();
            int v1 = e0.limit();
            byte[] arr_b = e0.data;
            this.l += (long)e0.bytesLeft();
            this.c.sampleData(e0, e0.bytesLeft());
            while(v < v1) {
                int v2 = C.findNalUnit(arr_b, v, v1, this.f);
                if(v2 == v1) {
                    this.a(arr_b, v, v1);
                    return;
                }
                int v3 = C.getH265NalUnitType(arr_b, v2);
                int v4 = v2 - v;
                if(v4 > 0) {
                    this.a(arr_b, v, v2);
                }
                int v5 = v1 - v2;
                long v6 = this.l - ((long)v5);
                int v7 = v4 >= 0 ? 0 : -v4;
                long v8 = this.m;
                this.d.endNalUnit(v6, v5, this.e);
                u u0 = this.i;
                u u1 = this.h;
                u u2 = this.g;
                if(this.e) {
                    u6 = u2;
                    v9 = v1;
                    arr_b1 = arr_b;
                    v11 = v2;
                    v13 = v5;
                    u3 = u1;
                    v12 = v3;
                    u4 = u0;
                }
                else {
                    u2.endNalUnit(v7);
                    u1.endNalUnit(v7);
                    u0.endNalUnit(v7);
                    if(u2.isCompleted() && u1.isCompleted() && u0.isCompleted()) {
                        F f0 = this.c;
                        String s = this.b;
                        v9 = v1;
                        int v10 = u2.nalLength;
                        arr_b1 = arr_b;
                        v11 = v2;
                        byte[] arr_b2 = new byte[u1.nalLength + v10 + u0.nalLength];
                        v12 = v3;
                        System.arraycopy(u2.nalData, 0, arr_b2, 0, v10);
                        v13 = v5;
                        System.arraycopy(u1.nalData, 0, arr_b2, u2.nalLength, u1.nalLength);
                        System.arraycopy(u0.nalData, 0, arr_b2, u2.nalLength + u1.nalLength, u0.nalLength);
                        j4.F f1 = new j4.F(u1.nalData, 0, u1.nalLength);
                        f1.skipBits(44);
                        int v14 = f1.readBits(3);
                        f1.skipBit();
                        f1.skipBits(88);
                        f1.skipBits(8);
                        int v15 = 0;
                        for(int v16 = 0; v16 < v14; ++v16) {
                            if(f1.readBit()) {
                                v15 += 89;
                            }
                            if(f1.readBit()) {
                                v15 += 8;
                            }
                        }
                        f1.skipBits(v15);
                        if(v14 > 0) {
                            f1.skipBits((8 - v14) * 2);
                        }
                        f1.readUnsignedExpGolombCodedInt();
                        int v17 = f1.readUnsignedExpGolombCodedInt();
                        if(v17 == 3) {
                            f1.skipBit();
                        }
                        int v18 = f1.readUnsignedExpGolombCodedInt();
                        int v19 = f1.readUnsignedExpGolombCodedInt();
                        u3 = u1;
                        if(f1.readBit()) {
                            int v20 = f1.readUnsignedExpGolombCodedInt();
                            int v21 = f1.readUnsignedExpGolombCodedInt();
                            int v22 = f1.readUnsignedExpGolombCodedInt();
                            int v23 = f1.readUnsignedExpGolombCodedInt();
                            if(v17 == 1 || v17 == 2) {
                                u4 = u0;
                                v24 = 2;
                            }
                            else {
                                u4 = u0;
                                v24 = 1;
                            }
                            v18 -= (v20 + v21) * v24;
                            v19 -= (v22 + v23) * (v17 == 1 ? 2 : 1);
                        }
                        else {
                            u4 = u0;
                        }
                        f1.readUnsignedExpGolombCodedInt();
                        f1.readUnsignedExpGolombCodedInt();
                        int v25 = f1.readUnsignedExpGolombCodedInt();
                        for(int v26 = f1.readBit() ? 0 : v14; v26 <= v14; ++v26) {
                            f1.readUnsignedExpGolombCodedInt();
                            f1.readUnsignedExpGolombCodedInt();
                            f1.readUnsignedExpGolombCodedInt();
                        }
                        f1.readUnsignedExpGolombCodedInt();
                        f1.readUnsignedExpGolombCodedInt();
                        f1.readUnsignedExpGolombCodedInt();
                        f1.readUnsignedExpGolombCodedInt();
                        f1.readUnsignedExpGolombCodedInt();
                        f1.readUnsignedExpGolombCodedInt();
                        if(f1.readBit() && f1.readBit()) {
                            for(int v27 = 0; v27 < 4; ++v27) {
                                int v28 = 0;
                                while(v28 < 6) {
                                    if(f1.readBit()) {
                                        u5 = u2;
                                        int v29 = Math.min(0x40, 1 << (v27 << 1) + 4);
                                        if(v27 > 1) {
                                            f1.readSignedExpGolombCodedInt();
                                        }
                                        for(int v30 = 0; v30 < v29; ++v30) {
                                            f1.readSignedExpGolombCodedInt();
                                        }
                                    }
                                    else {
                                        f1.readUnsignedExpGolombCodedInt();
                                        u5 = u2;
                                    }
                                    v28 += (v27 == 3 ? 3 : 1);
                                    u2 = u5;
                                }
                            }
                        }
                        u6 = u2;
                        f1.skipBits(2);
                        if(f1.readBit()) {
                            f1.skipBits(8);
                            f1.readUnsignedExpGolombCodedInt();
                            f1.readUnsignedExpGolombCodedInt();
                            f1.skipBit();
                        }
                        int v31 = f1.readUnsignedExpGolombCodedInt();
                        int v32 = 0;
                        boolean z = false;
                        int v33 = 0;
                        while(v32 < v31) {
                            if(v32 != 0) {
                                z = f1.readBit();
                            }
                            if(z) {
                                f1.skipBit();
                                f1.readUnsignedExpGolombCodedInt();
                                for(int v34 = 0; v34 <= v33; ++v34) {
                                    if(f1.readBit()) {
                                        f1.skipBit();
                                    }
                                }
                                v35 = v31;
                            }
                            else {
                                int v36 = f1.readUnsignedExpGolombCodedInt();
                                int v37 = f1.readUnsignedExpGolombCodedInt();
                                v35 = v31;
                                for(int v38 = 0; v38 < v36; ++v38) {
                                    f1.readUnsignedExpGolombCodedInt();
                                    f1.skipBit();
                                }
                                for(int v39 = 0; v39 < v37; ++v39) {
                                    f1.readUnsignedExpGolombCodedInt();
                                    f1.skipBit();
                                }
                                v33 = v36 + v37;
                            }
                            ++v32;
                            v31 = v35;
                        }
                        if(f1.readBit()) {
                            for(int v40 = 0; v40 < f1.readUnsignedExpGolombCodedInt(); ++v40) {
                                f1.skipBits(v25 + 5);
                            }
                        }
                        f1.skipBits(2);
                        float f2 = 1.0f;
                        if(f1.readBit() && f1.readBit()) {
                            int v41 = f1.readBits(8);
                            if(v41 == 0xFF) {
                                int v42 = f1.readBits(16);
                                int v43 = f1.readBits(16);
                                if(v42 != 0 && v43 != 0) {
                                    f2 = ((float)v42) / ((float)v43);
                                }
                            }
                            else {
                                float[] arr_f = C.ASPECT_RATIO_IDC_VALUES;
                                if(v41 < arr_f.length) {
                                    f3 = arr_f[v41];
                                    goto label_185;
                                }
                                else {
                                    d.g(v41, "Unexpected aspect_ratio_idc value: ", "H265Reader");
                                }
                            }
                        }
                        f3 = f2;
                    label_185:
                        f0.format(Format.createVideoSampleFormat(s, "video/hevc", null, -1, -1, v18, v19, -1.0f, Collections.singletonList(arr_b2), -1, f3, null));
                        this.e = true;
                    }
                }
                u u7 = this.j;
                boolean z1 = u7.endNalUnit(v7);
                D d0 = this.a;
                E e1 = this.n;
                if(z1) {
                    int v44 = C.unescapeStream(u7.nalData, u7.nalLength);
                    e1.reset(u7.nalData, v44);
                    e1.skipBytes(5);
                    d0.consume(v8, e1);
                }
                u u8 = this.k;
                if(u8.endNalUnit(v7)) {
                    int v45 = C.unescapeStream(u8.nalData, u8.nalLength);
                    e1.reset(u8.nalData, v45);
                    e1.skipBytes(5);
                    d0.consume(v8, e1);
                }
                this.d.startNalUnit(v6, v13, v12, this.m, this.e);
                if(this.e) {
                    v46 = v12;
                }
                else {
                    v46 = v12;
                    u6.startNalUnit(v46);
                    u3.startNalUnit(v46);
                    u4.startNalUnit(v46);
                }
                u7.startNalUnit(v46);
                u8.startNalUnit(v46);
                v = v11 + 3;
                v1 = v9;
                arr_b = arr_b1;
            }
        }
    }

    @Override  // G3.j
    public void createTracks(o o0, O o1) {
        o1.generateNewId();
        this.b = o1.getFormatId();
        F f0 = o0.track(o1.getTrackId(), 2);
        this.c = f0;
        this.d = new p(f0);
        this.a.createTracks(o0, o1);
    }

    @Override  // G3.j
    public void packetFinished() {
    }

    @Override  // G3.j
    public void packetStarted(long v, int v1) {
        this.m = v;
    }

    @Override  // G3.j
    public void seek() {
        C.clearPrefixFlags(this.f);
        this.g.reset();
        this.h.reset();
        this.i.reset();
        this.j.reset();
        this.k.reset();
        this.d.reset();
        this.l = 0L;
    }
}

