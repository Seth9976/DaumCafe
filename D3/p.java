package D3;

import A3.b;
import K3.c;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData.SchemeData;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import j4.C;
import j4.E;
import j4.Q;
import j4.Y;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import net.daum.android.cafe.widget.errorlayout.d;
import x3.B;
import x3.F;
import x3.h;
import x3.m;
import x3.n;
import x3.o;
import x3.q;

public final class p implements m {
    public int A;
    public int B;
    public int C;
    public boolean D;
    public o E;
    public F[] F;
    public static final q FACTORY = null;
    public static final int FLAG_ENABLE_EMSG_TRACK = 4;
    public static final int FLAG_WORKAROUND_EVERY_VIDEO_FRAME_IS_SYNC_FRAME = 1;
    public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 16;
    public static final int FLAG_WORKAROUND_IGNORE_TFDT_BOX = 2;
    public F[] G;
    public boolean H;
    public static final byte[] I;
    public static final Format J;
    public final int a;
    public final x b;
    public final List c;
    public final SparseArray d;
    public final E e;
    public final E f;
    public final E g;
    public final byte[] h;
    public final E i;
    public final Q j;
    public final c k;
    public final E l;
    public final ArrayDeque m;
    public final ArrayDeque n;
    public final F o;
    public int p;
    public int q;
    public long r;
    public int s;
    public E t;
    public long u;
    public int v;
    public long w;
    public long x;
    public long y;
    public D3.o z;

    static {
        p.FACTORY = new b(9);
        p.I = new byte[]{-94, 57, 0x4F, 82, 90, -101, 0x4F, 20, -94, 68, 108, 66, 0x7C, 100, (byte)0x8D, -12};
        p.J = Format.createSampleFormat(null, "application/x-emsg", 0x7FFFFFFFFFFFFFFFL);
    }

    public p() {
        this(0);
    }

    public p(int v) {
        this(v, null);
    }

    public p(int v, Q q0) {
        this(v, q0, null, Collections.emptyList());
    }

    public p(int v, Q q0, x x0) {
        this(v, q0, x0, Collections.emptyList());
    }

    public p(int v, Q q0, x x0, List list0) {
        this(v, q0, x0, list0, null);
    }

    public p(int v, Q q0, x x0, List list0, F f0) {
        super();
        this.a = v | (x0 == null ? 0 : 8);
        this.j = q0;
        this.b = x0;
        this.c = Collections.unmodifiableList(list0);
        this.o = f0;
        this.k = new c();
        this.l = new E(16);
        this.e = new E(C.NAL_START_CODE);
        this.f = new E(5);
        this.g = new E();
        byte[] arr_b = new byte[16];
        this.h = arr_b;
        this.i = new E(arr_b);
        this.m = new ArrayDeque();
        this.n = new ArrayDeque();
        this.d = new SparseArray();
        this.x = 0x8000000000000001L;
        this.w = 0x8000000000000001L;
        this.y = 0x8000000000000001L;
        this.p = 0;
        this.s = 0;
    }

    public static DrmInitData a(List list0) {
        int v = list0.size();
        List list1 = null;
        for(int v1 = 0; v1 < v; ++v1) {
            D3.b b0 = (D3.b)list0.get(v1);
            if(b0.type == 0x70737368) {
                if(list1 == null) {
                    list1 = new ArrayList();
                }
                byte[] arr_b = b0.data.data;
                UUID uUID0 = v.parseUuid(arr_b);
                if(uUID0 == null) {
                    j4.v.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                }
                else {
                    ((ArrayList)list1).add(new SchemeData(uUID0, "video/mp4", arr_b));
                }
            }
        }
        return list1 == null ? null : new DrmInitData(list1);
    }

    public final void b() {
        int v1;
        SparseArray sparseArray0 = this.d;
        if(this.F == null) {
            F[] arr_f = new F[2];
            this.F = arr_f;
            F f0 = this.o;
            if(f0 == null) {
                v1 = 0;
            }
            else {
                arr_f[0] = f0;
                v1 = 1;
            }
            if((this.a & 4) != 0) {
                arr_f[v1] = this.E.track(sparseArray0.size(), 4);
                ++v1;
            }
            F[] arr_f1 = (F[])Arrays.copyOf(this.F, v1);
            this.F = arr_f1;
            for(int v2 = 0; v2 < arr_f1.length; ++v2) {
                arr_f1[v2].format(p.J);
            }
        }
        if(this.G == null) {
            List list0 = this.c;
            this.G = new F[list0.size()];
            for(int v = 0; v < this.G.length; ++v) {
                F f1 = this.E.track(sparseArray0.size() + 1 + v, 3);
                f1.format(((Format)list0.get(v)));
                this.G[v] = f1;
            }
        }
    }

    public static void c(E e0, int v, z z0) {
        e0.setPosition(v + 8);
        int v1 = D3.c.parseFullAtomFlags(e0.readInt());
        if((v1 & 1) != 0) {
            throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        int v2 = e0.readUnsignedIntToInt();
        if(v2 == 0) {
            Arrays.fill(z0.sampleHasSubsampleEncryptionTable, 0, z0.sampleCount, false);
            return;
        }
        if(v2 == z0.sampleCount) {
            Arrays.fill(z0.sampleHasSubsampleEncryptionTable, 0, v2, (v1 & 2) != 0);
            z0.initEncryptionData(e0.bytesLeft());
            z0.fillEncryptionData(e0);
            return;
        }
        StringBuilder stringBuilder0 = d.f(v2, "Senc sample count ", " is different from fragment sample count");
        stringBuilder0.append(z0.sampleCount);
        throw new ParserException(stringBuilder0.toString());
    }

    public final void d(long v) {
        p p2;
        byte[] arr_b2;
        int v59;
        int v54;
        SparseArray sparseArray4;
        int v53;
        a a7;
        E e3;
        k k2;
        int v52;
        int v51;
        int v50;
        int v49;
        int v48;
        int v47;
        int v46;
        int v40;
        z z3;
        int v39;
        a a6;
        int v32;
        D3.o o2;
        int v30;
        a a5;
        SparseArray sparseArray3;
        int v29;
        List list1;
        int v18;
        p p1;
        a a2;
        p p0 = this;
        while(true) {
            ArrayDeque arrayDeque0 = p0.m;
            if(arrayDeque0.isEmpty() || ((a)arrayDeque0.peek()).endPosition != v) {
                break;
            }
            a a0 = (a)arrayDeque0.pop();
            int v1 = a0.type;
            SparseArray sparseArray0 = p0.d;
            int v2 = p0.a;
            if(v1 == 0x6D6F6F76) {
                j4.a.checkState(p0.b == null, "Unexpected moov box.");
                DrmInitData drmInitData0 = p.a(a0.leafChildren);
                a a1 = a0.getContainerAtomOfType(0x6D766578);
                SparseArray sparseArray1 = new SparseArray();
                int v3 = a1.leafChildren.size();
                long v4 = 0x8000000000000001L;
                int v5 = 0;
                while(v5 < v3) {
                    D3.b b0 = (D3.b)a1.leafChildren.get(v5);
                    int v6 = b0.type;
                    if(v6 == 0x74726578) {
                        b0.data.setPosition(12);
                        a2 = a1;
                        Pair pair0 = Pair.create(b0.data.readInt(), new k(b0.data.readInt() - 1, b0.data.readInt(), b0.data.readInt(), b0.data.readInt()));
                        sparseArray1.put(((int)(((Integer)pair0.first))), pair0.second);
                    }
                    else {
                        a2 = a1;
                        if(v6 == 1835362404) {
                            b0.data.setPosition(8);
                            v4 = D3.c.parseFullAtomVersion(b0.data.readInt()) == 0 ? b0.data.readUnsignedInt() : b0.data.readUnsignedLongToLong();
                        }
                    }
                    ++v5;
                    a1 = a2;
                }
                SparseArray sparseArray2 = new SparseArray();
                int v7 = a0.containerChildren.size();
                for(int v8 = 0; v8 < v7; ++v8) {
                    a a3 = (a)a0.containerChildren.get(v8);
                    if(a3.type == 1953653099) {
                        x x0 = j.parseTrak(a3, a0.getLeafAtomOfType(0x6D766864), v4, drmInitData0, (v2 & 16) != 0, false);
                        if(x0 != null) {
                            sparseArray2.put(x0.id, x0);
                        }
                    }
                }
                int v9 = sparseArray2.size();
                if(sparseArray0.size() == 0) {
                    for(int v10 = 0; v10 < v9; ++v10) {
                        x x1 = (x)sparseArray2.valueAt(v10);
                        D3.o o0 = new D3.o(p0.E.track(v10, x1.type));
                        o0.init(x1, (sparseArray1.size() == 1 ? ((k)sparseArray1.valueAt(0)) : ((k)j4.a.checkNotNull(sparseArray1.get(x1.id)))));
                        sparseArray0.put(x1.id, o0);
                        p0.x = Math.max(p0.x, x1.durationUs);
                    }
                    this.b();
                    p0.E.endTracks();
                }
                else {
                    j4.a.checkState(sparseArray0.size() == v9);
                    for(int v11 = 0; v11 < v9; ++v11) {
                        x x2 = (x)sparseArray2.valueAt(v11);
                        ((D3.o)sparseArray0.get(x2.id)).init(x2, (sparseArray1.size() == 1 ? ((k)sparseArray1.valueAt(0)) : ((k)j4.a.checkNotNull(sparseArray1.get(x2.id)))));
                    }
                }
                p1 = p0;
            }
            else if(v1 == 0x6D6F6F66) {
                int v12 = a0.containerChildren.size();
                int v13 = 0;
                while(v13 < v12) {
                    a a4 = (a)a0.containerChildren.get(v13);
                    if(a4.type == 1953653094) {
                        E e0 = a4.getLeafAtomOfType(0x74666864).data;
                        e0.setPosition(8);
                        int v14 = D3.c.parseFullAtomFlags(e0.readInt());
                        D3.o o1 = sparseArray0.size() == 1 ? ((D3.o)sparseArray0.valueAt(0)) : ((D3.o)sparseArray0.get(e0.readInt()));
                        if(o1 == null) {
                            o1 = null;
                        }
                        else {
                            if((v14 & 1) != 0) {
                                long v15 = e0.readUnsignedLongToLong();
                                o1.fragment.dataPosition = v15;
                                o1.fragment.auxiliaryDataPosition = v15;
                            }
                            k k0 = o1.defaultSampleValues;
                            o1.fragment.header = new k(((v14 & 2) == 0 ? k0.sampleDescriptionIndex : e0.readInt() - 1), ((v14 & 8) == 0 ? k0.duration : e0.readInt()), ((v14 & 16) == 0 ? k0.size : e0.readInt()), ((v14 & 0x20) == 0 ? k0.flags : e0.readInt()));
                        }
                        if(o1 != null) {
                            z z0 = o1.fragment;
                            long v16 = z0.nextFragmentDecodeTime;
                            o1.reset();
                            if(a4.getLeafAtomOfType(0x74666474) != null && (v2 & 2) == 0) {
                                E e1 = a4.getLeafAtomOfType(0x74666474).data;
                                e1.setPosition(8);
                                v16 = D3.c.parseFullAtomVersion(e1.readInt()) == 1 ? e1.readUnsignedLongToLong() : e1.readUnsignedInt();
                            }
                            List list0 = a4.leafChildren;
                            int v17 = list0.size();
                            v18 = v12;
                            int v19 = 0;
                            int v20 = 0;
                            for(int v21 = 0; v21 < v17; ++v21) {
                                D3.b b1 = (D3.b)list0.get(v21);
                                if(b1.type == 0x7472756E) {
                                    b1.data.setPosition(12);
                                    int v22 = b1.data.readUnsignedIntToInt();
                                    if(v22 > 0) {
                                        v20 += v22;
                                        ++v19;
                                    }
                                }
                            }
                            long v23 = v16;
                            o1.currentTrackRunIndex = 0;
                            o1.currentSampleInTrackRun = 0;
                            o1.currentSampleIndex = 0;
                            o1.fragment.initTables(v19, v20);
                            int v24 = 0;
                            int v25 = 0;
                            int v26 = 0;
                            while(true) {
                                long v27 = 0L;
                                if(v24 >= v17) {
                                    break;
                                }
                                D3.b b2 = (D3.b)list0.get(v24);
                                if(b2.type == 0x7472756E) {
                                    E e2 = b2.data;
                                    e2.setPosition(8);
                                    int v28 = D3.c.parseFullAtomFlags(e2.readInt());
                                    list1 = list0;
                                    x x3 = o1.track;
                                    v29 = v17;
                                    z z1 = o1.fragment;
                                    k k1 = z1.header;
                                    sparseArray3 = sparseArray0;
                                    int[] arr_v = z1.trunLength;
                                    arr_v[v25] = e2.readUnsignedIntToInt();
                                    long[] arr_v1 = z1.trunDataPosition;
                                    a5 = a0;
                                    v30 = v13;
                                    long v31 = z1.dataPosition;
                                    arr_v1[v25] = v31;
                                    if((v28 & 1) == 0) {
                                        o2 = o1;
                                        v32 = v2;
                                    }
                                    else {
                                        o2 = o1;
                                        v32 = v2;
                                        arr_v1[v25] = v31 + ((long)e2.readInt());
                                    }
                                    int v33 = (v28 & 4) == 0 ? 0 : 1;
                                    int v34 = v33 == 0 ? k1.flags : e2.readInt();
                                    int v35 = (v28 & 0x100) == 0 ? 0 : 1;
                                    int v36 = (v28 & 0x200) == 0 ? 0 : 1;
                                    boolean z2 = (v28 & 0x400) != 0;
                                    int v37 = (v28 & 0x800) == 0 ? 0 : 1;
                                    long[] arr_v2 = x3.editListDurations;
                                    int v38 = v34;
                                    if(arr_v2 == null) {
                                        a6 = a4;
                                    }
                                    else {
                                        a6 = a4;
                                        if(arr_v2.length == 1 && arr_v2[0] == 0L) {
                                            v39 = v37;
                                            v27 = Y.scaleLargeTimestamp(x3.editListMediaTimes[0], 1000000L, x3.timescale);
                                            goto label_159;
                                        }
                                    }
                                    v39 = v37;
                                label_159:
                                    int[] arr_v3 = z1.sampleSizeTable;
                                    int[] arr_v4 = z1.sampleCompositionTimeOffsetUsTable;
                                    long[] arr_v5 = z1.sampleDecodingTimeUsTable;
                                    z3 = z0;
                                    v40 = v24;
                                    boolean[] arr_z = z1.sampleIsSyncFrameTable;
                                    int v41 = z1.trunLength[v25] + v26;
                                    int v42 = x3.type != 2 || (v32 & 1) == 0 ? 0 : 1;
                                    long v43 = x3.timescale;
                                    long v44 = v25 <= 0 ? v23 : z1.nextFragmentDecodeTime;
                                    int v45 = v26;
                                    while(v45 < v41) {
                                        if(v35 == 0) {
                                            v46 = 0;
                                            v48 = k1.duration;
                                            v47 = v41;
                                        }
                                        else {
                                            v46 = v35;
                                            v47 = v41;
                                            v48 = e2.readInt();
                                        }
                                        if(v48 < 0) {
                                            throw new ParserException("Unexpected negtive value: " + v48);
                                        }
                                        if(v36 == 0) {
                                            v49 = 0;
                                            v50 = k1.size;
                                        }
                                        else {
                                            v49 = v36;
                                            v50 = e2.readInt();
                                        }
                                        if(v50 < 0) {
                                            throw new ParserException("Unexpected negtive value: " + v50);
                                        }
                                        if(z2) {
                                            v51 = e2.readInt();
                                        }
                                        else {
                                            v51 = v45 != 0 || v33 == 0 ? k1.flags : v38;
                                        }
                                        if(v39 == 0) {
                                            v52 = v33;
                                            k2 = k1;
                                            e3 = e2;
                                            arr_v4[v45] = 0;
                                        }
                                        else {
                                            v52 = v33;
                                            k2 = k1;
                                            e3 = e2;
                                            arr_v4[v45] = (int)(((long)e2.readInt()) * 1000000L / v43);
                                        }
                                        arr_v5[v45] = Y.scaleLargeTimestamp(v44, 1000000L, v43) - v27;
                                        arr_v3[v45] = v50;
                                        arr_z[v45] = (v51 >> 16 & 1) == 0 && (v42 == 0 || v45 == 0);
                                        v44 += (long)v48;
                                        ++v45;
                                        v35 = v46;
                                        v41 = v47;
                                        v36 = v49;
                                        v33 = v52;
                                        e2 = e3;
                                        k1 = k2;
                                    }
                                    z1.nextFragmentDecodeTime = v44;
                                    ++v25;
                                    v26 = v41;
                                }
                                else {
                                    a5 = a0;
                                    v30 = v13;
                                    a6 = a4;
                                    sparseArray3 = sparseArray0;
                                    z3 = z0;
                                    list1 = list0;
                                    o2 = o1;
                                    v32 = v2;
                                    v29 = v17;
                                    v40 = v24;
                                }
                                v24 = v40 + 1;
                                list0 = list1;
                                v17 = v29;
                                sparseArray0 = sparseArray3;
                                a0 = a5;
                                v13 = v30;
                                v2 = v32;
                                o1 = o2;
                                a4 = a6;
                                z0 = z3;
                            }
                            a7 = a0;
                            v53 = v13;
                            sparseArray4 = sparseArray0;
                            v54 = v2;
                            z z4 = z0;
                            y y0 = o1.track.getSampleDescriptionEncryptionBox(z4.header.sampleDescriptionIndex);
                            D3.b b3 = a4.getLeafAtomOfType(0x7361697A);
                            if(b3 != null) {
                                E e4 = b3.data;
                                int v55 = y0.perSampleIvSize;
                                e4.setPosition(8);
                                if((D3.c.parseFullAtomFlags(e4.readInt()) & 1) == 1) {
                                    e4.skipBytes(8);
                                }
                                int v56 = e4.readUnsignedByte();
                                int v57 = e4.readUnsignedIntToInt();
                                if(v57 > z4.sampleCount) {
                                    goto label_273;
                                }
                                if(v56 == 0) {
                                    boolean[] arr_z1 = z4.sampleHasSubsampleEncryptionTable;
                                    v59 = 0;
                                    for(int v58 = 0; v58 < v57; ++v58) {
                                        int v60 = e4.readUnsignedByte();
                                        v59 += v60;
                                        arr_z1[v58] = v60 > v55;
                                    }
                                }
                                else {
                                    v59 = v56 * v57;
                                    Arrays.fill(z4.sampleHasSubsampleEncryptionTable, 0, v57, v56 > v55);
                                }
                                Arrays.fill(z4.sampleHasSubsampleEncryptionTable, v57, z4.sampleCount, false);
                                if(v59 > 0) {
                                    z4.initEncryptionData(v59);
                                    goto label_276;
                                label_273:
                                    StringBuilder stringBuilder0 = d.f(v57, "Saiz sample count ", " is greater than fragment sample count");
                                    stringBuilder0.append(z4.sampleCount);
                                    throw new ParserException(stringBuilder0.toString());
                                }
                            }
                        label_276:
                            D3.b b4 = a4.getLeafAtomOfType(0x7361696F);
                            if(b4 != null) {
                                E e5 = b4.data;
                                e5.setPosition(8);
                                int v61 = e5.readInt();
                                if((v61 & 1) == 1) {
                                    e5.skipBytes(8);
                                }
                                int v62 = e5.readUnsignedIntToInt();
                                if(v62 != 1) {
                                    throw new ParserException("Unexpected saio entry count: " + v62);
                                }
                                z4.auxiliaryDataPosition += ((v61 >> 24 & 0xFF) == 0 ? e5.readUnsignedInt() : e5.readUnsignedLongToLong());
                            }
                            D3.b b5 = a4.getLeafAtomOfType(1936027235);
                            if(b5 != null) {
                                p.c(b5.data, 0, z4);
                            }
                            String s = y0 == null ? null : y0.schemeType;
                            E e6 = null;
                            E e7 = null;
                            for(int v63 = 0; v63 < a4.leafChildren.size(); ++v63) {
                                D3.b b6 = (D3.b)a4.leafChildren.get(v63);
                                E e8 = b6.data;
                                int v64 = b6.type;
                                if(v64 == 0x73626770) {
                                    e8.setPosition(12);
                                    if(e8.readInt() == 1936025959) {
                                        e6 = e8;
                                    }
                                }
                                else if(v64 == 0x73677064) {
                                    e8.setPosition(12);
                                    if(e8.readInt() == 1936025959) {
                                        e7 = e8;
                                    }
                                }
                            }
                            if(e6 != null && e7 != null) {
                                e6.setPosition(8);
                                int v65 = D3.c.parseFullAtomVersion(e6.readInt());
                                e6.skipBytes(4);
                                if(v65 == 1) {
                                    e6.skipBytes(4);
                                }
                                if(e6.readInt() != 1) {
                                    throw new ParserException("Entry count in sbgp != 1 (unsupported).");
                                }
                                e7.setPosition(8);
                                int v66 = D3.c.parseFullAtomVersion(e7.readInt());
                                e7.skipBytes(4);
                                if(v66 == 1) {
                                    if(e7.readUnsignedInt() == 0L) {
                                        throw new ParserException("Variable length description in sgpd found (unsupported)");
                                    }
                                }
                                else if(v66 >= 2) {
                                    e7.skipBytes(4);
                                }
                                if(e7.readUnsignedInt() != 1L) {
                                    throw new ParserException("Entry count in sgpd != 1 (unsupported).");
                                }
                                e7.skipBytes(1);
                                int v67 = e7.readUnsignedByte();
                                int v68 = (v67 & 0xF0) >> 4;
                                int v69 = v67 & 15;
                                if(e7.readUnsignedByte() == 1) {
                                    int v70 = e7.readUnsignedByte();
                                    byte[] arr_b = new byte[16];
                                    e7.readBytes(arr_b, 0, 16);
                                    if(v70 == 0) {
                                        int v71 = e7.readUnsignedByte();
                                        byte[] arr_b1 = new byte[v71];
                                        e7.readBytes(arr_b1, 0, v71);
                                        arr_b2 = arr_b1;
                                    }
                                    else {
                                        arr_b2 = null;
                                    }
                                    z4.definesEncryptionData = true;
                                    z4.trackEncryptionBox = new y(true, s, v70, arr_b, v68, v69, arr_b2);
                                }
                            }
                            int v72 = a4.leafChildren.size();
                            for(int v73 = 0; v73 < v72; ++v73) {
                                D3.b b7 = (D3.b)a4.leafChildren.get(v73);
                                if(b7.type == 1970628964) {
                                    E e9 = b7.data;
                                    e9.setPosition(8);
                                    e9.readBytes(this.h, 0, 16);
                                    if(Arrays.equals(this.h, p.I)) {
                                        p.c(e9, 16, z4);
                                    }
                                }
                            }
                            p2 = this;
                        }
                    }
                    else {
                        p2 = p0;
                        v18 = v12;
                        a7 = a0;
                        v53 = v13;
                        sparseArray4 = sparseArray0;
                        v54 = v2;
                    }
                    v13 = v53 + 1;
                    p0 = p2;
                    v12 = v18;
                    sparseArray0 = sparseArray4;
                    a0 = a7;
                    v2 = v54;
                }
                p1 = p0;
                SparseArray sparseArray5 = sparseArray0;
                DrmInitData drmInitData1 = p.a(a0.leafChildren);
                if(drmInitData1 != null) {
                    int v74 = sparseArray5.size();
                    for(int v75 = 0; v75 < v74; ++v75) {
                        ((D3.o)sparseArray5.valueAt(v75)).updateDrmInitData(drmInitData1);
                    }
                }
                SparseArray sparseArray6 = sparseArray5;
                if(p1.w != 0x8000000000000001L) {
                    int v76 = sparseArray6.size();
                    for(int v77 = 0; v77 < v76; ++v77) {
                        ((D3.o)sparseArray6.valueAt(v77)).seek(p1.w);
                    }
                    p1.w = 0x8000000000000001L;
                }
            }
            else {
                p1 = p0;
                if(!arrayDeque0.isEmpty()) {
                    ((a)arrayDeque0.peek()).add(a0);
                }
            }
            p0 = p1;
        }
        p0.p = 0;
        p0.s = 0;
    }

    @Override  // x3.m
    public void init(o o0) {
        this.E = o0;
        x x0 = this.b;
        if(x0 != null) {
            D3.o o1 = new D3.o(o0.track(0, x0.type));
            o1.init(x0, new k(0, 0, 0, 0));
            this.d.put(0, o1);
            this.b();
            this.E.endTracks();
        }
    }

    @Override  // x3.m
    public int read(n n0, x3.z z0) {
        x3.E e3;
        int v27;
        int v22;
        byte[] arr_b1;
        int v21;
        boolean z4;
        E e2;
        long v55;
        long v54;
        String s2;
        long v53;
        String s1;
        long v49;
        long v36;
        long v35;
        while(true) {
            int v = this.p;
            ArrayDeque arrayDeque0 = this.m;
            SparseArray sparseArray0 = this.d;
            if(v != 0) {
                ArrayDeque arrayDeque1 = this.n;
                Q q0 = this.j;
                if(v == 1) {
                    int v30 = ((int)this.r) - this.s;
                    E e4 = this.t;
                    if(e4 == null) {
                        ((x3.j)n0).skipFully(v30);
                    }
                    else {
                        ((x3.j)n0).readFully(e4.data, 8, v30);
                        D3.b b0 = new D3.b(this.q, this.t);
                        long v31 = ((x3.j)n0).getPosition();
                        if(arrayDeque0.isEmpty()) {
                            int v32 = b0.type;
                            if(v32 == 1936286840) {
                                E e5 = b0.data;
                                e5.setPosition(8);
                                int v33 = D3.c.parseFullAtomVersion(e5.readInt());
                                e5.skipBytes(4);
                                long v34 = e5.readUnsignedInt();
                                if(v33 == 0) {
                                    v35 = e5.readUnsignedInt();
                                    v36 = e5.readUnsignedInt();
                                }
                                else {
                                    v35 = e5.readUnsignedLongToLong();
                                    v36 = e5.readUnsignedLongToLong();
                                }
                                long v37 = v35;
                                long v38 = Y.scaleLargeTimestamp(v37, 1000000L, v34);
                                e5.skipBytes(2);
                                int v39 = e5.readUnsignedShort();
                                int[] arr_v = new int[v39];
                                long[] arr_v1 = new long[v39];
                                long[] arr_v2 = new long[v39];
                                long[] arr_v3 = new long[v39];
                                long v40 = v36 + v31;
                                long v41 = v38;
                                int v42 = 0;
                                while(v42 < v39) {
                                    int v43 = e5.readInt();
                                    if((v43 & 0x80000000) != 0) {
                                        throw new ParserException("Unhandled indirect reference");
                                    }
                                    long v44 = e5.readUnsignedInt();
                                    arr_v[v42] = v43 & 0x7FFFFFFF;
                                    arr_v1[v42] = v40;
                                    arr_v3[v42] = v41;
                                    long v45 = v37 + v44;
                                    long v46 = Y.scaleLargeTimestamp(v45, 1000000L, v34);
                                    arr_v2[v42] = v46 - arr_v3[v42];
                                    e5.skipBytes(4);
                                    v40 += (long)arr_v[v42];
                                    ++v42;
                                    v41 = v46;
                                    v37 = v45;
                                }
                                Pair pair0 = Pair.create(v38, new h(arr_v, arr_v1, arr_v2, arr_v3));
                                this.y = (long)(((Long)pair0.first));
                                this.E.seekMap(((x3.C)pair0.second));
                                this.H = true;
                            }
                            else if(v32 == 1701671783) {
                                E e6 = b0.data;
                                if(this.F != null && this.F.length != 0) {
                                    e6.setPosition(8);
                                    int v47 = D3.c.parseFullAtomVersion(e6.readInt());
                                    switch(v47) {
                                        case 0: {
                                            String s = (String)j4.a.checkNotNull(e6.readNullTerminatedString());
                                            Object object0 = j4.a.checkNotNull(e6.readNullTerminatedString());
                                            long v48 = e6.readUnsignedInt();
                                            v49 = Y.scaleLargeTimestamp(e6.readUnsignedInt(), 1000000L, v48);
                                            long v50 = this.y == 0x8000000000000001L ? 0x8000000000000001L : this.y + v49;
                                            long v51 = Y.scaleLargeTimestamp(e6.readUnsignedInt(), 1000L, v48);
                                            long v52 = e6.readUnsignedInt();
                                            s1 = s;
                                            v53 = v51;
                                            s2 = (String)object0;
                                            v54 = v52;
                                            v55 = v50;
                                            break;
                                        }
                                        case 1: {
                                            long v56 = e6.readUnsignedInt();
                                            long v57 = Y.scaleLargeTimestamp(e6.readUnsignedLongToLong(), 1000000L, v56);
                                            long v58 = Y.scaleLargeTimestamp(e6.readUnsignedInt(), 1000L, v56);
                                            long v59 = e6.readUnsignedInt();
                                            s1 = (String)j4.a.checkNotNull(e6.readNullTerminatedString());
                                            v53 = v58;
                                            v54 = v59;
                                            s2 = (String)j4.a.checkNotNull(e6.readNullTerminatedString());
                                            v55 = v57;
                                            v49 = 0x8000000000000001L;
                                            break;
                                        }
                                        default: {
                                            d.g(v47, "Skipping unsupported emsg version: ", "FragmentedMp4Extractor");
                                            goto label_295;
                                        }
                                    }
                                    byte[] arr_b2 = new byte[e6.bytesLeft()];
                                    e6.readBytes(arr_b2, 0, e6.bytesLeft());
                                    EventMessage eventMessage0 = new EventMessage(s1, s2, v53, v54, arr_b2);
                                    E e7 = new E(this.k.encode(eventMessage0));
                                    int v60 = e7.bytesLeft();
                                    F[] arr_f1 = this.F;
                                    for(int v61 = 0; v61 < arr_f1.length; ++v61) {
                                        F f1 = arr_f1[v61];
                                        e7.setPosition(0);
                                        f1.sampleData(e7, v60);
                                    }
                                    if(v55 == 0x8000000000000001L) {
                                        arrayDeque1.addLast(new D3.n(v49, v60));
                                        this.v += v60;
                                    }
                                    else {
                                        if(q0 != null) {
                                            v55 = q0.adjustSampleTimestamp(v55);
                                        }
                                        F[] arr_f2 = this.F;
                                        for(int v62 = 0; v62 < arr_f2.length; ++v62) {
                                            arr_f2[v62].sampleMetadata(v55, 1, v60, 0, null);
                                        }
                                    }
                                }
                            }
                        }
                        else {
                            ((a)arrayDeque0.peek()).add(b0);
                        }
                    }
                label_295:
                    this.d(((x3.j)n0).getPosition());
                    continue;
                }
                else {
                    long v1 = 0x7FFFFFFFFFFFFFFFL;
                    switch(v) {
                        case 2: {
                            int v2 = sparseArray0.size();
                            D3.o o0 = null;
                            for(int v3 = 0; v3 < v2; ++v3) {
                                z z1 = ((D3.o)sparseArray0.valueAt(v3)).fragment;
                                if(z1.sampleEncryptionDataNeedsFill) {
                                    long v4 = z1.auxiliaryDataPosition;
                                    if(v4 < v1) {
                                        o0 = (D3.o)sparseArray0.valueAt(v3);
                                        v1 = v4;
                                    }
                                }
                            }
                            if(o0 == null) {
                                this.p = 3;
                            }
                            else {
                                int v5 = (int)(v1 - ((x3.j)n0).getPosition());
                                if(v5 < 0) {
                                    throw new ParserException("Offset to encryption data was negative.");
                                }
                                ((x3.j)n0).skipFully(v5);
                                o0.fragment.fillEncryptionData(((x3.j)n0));
                            }
                            continue;
                        }
                        case 3: {
                            if(this.z == null) {
                                int v6 = sparseArray0.size();
                                D3.o o1 = null;
                                for(int v7 = 0; v7 < v6; ++v7) {
                                    D3.o o2 = (D3.o)sparseArray0.valueAt(v7);
                                    int v8 = o2.currentTrackRunIndex;
                                    z z2 = o2.fragment;
                                    if(v8 != z2.trunCount) {
                                        long v9 = z2.trunDataPosition[v8];
                                        if(v9 < v1) {
                                            o1 = o2;
                                            v1 = v9;
                                        }
                                    }
                                }
                                if(o1 == null) {
                                    int v10 = (int)(this.u - ((x3.j)n0).getPosition());
                                    if(v10 < 0) {
                                        throw new ParserException("Offset to end of mdat was negative.");
                                    }
                                    ((x3.j)n0).skipFully(v10);
                                    this.p = 0;
                                    this.s = 0;
                                    continue;
                                }
                                else {
                                    int v11 = (int)(o1.fragment.trunDataPosition[o1.currentTrackRunIndex] - ((x3.j)n0).getPosition());
                                    if(v11 < 0) {
                                        j4.v.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                        v11 = 0;
                                    }
                                    ((x3.j)n0).skipFully(v11);
                                    this.z = o1;
                                }
                            }
                            D3.o o3 = this.z;
                            int v12 = o3.currentSampleIndex;
                            int v13 = o3.fragment.sampleSizeTable[v12];
                            this.A = v13;
                            if(v12 < o3.firstSampleToOutputIndex) {
                                ((x3.j)n0).skipFully(v13);
                                D3.o o4 = this.z;
                                y y0 = o4.a();
                                if(y0 != null) {
                                    E e0 = o4.fragment.sampleEncryptionData;
                                    int v14 = y0.perSampleIvSize;
                                    if(v14 != 0) {
                                        e0.skipBytes(v14);
                                    }
                                    if(o4.fragment.sampleHasSubsampleEncryptionTable(o4.currentSampleIndex)) {
                                        e0.skipBytes(e0.readUnsignedShort() * 6);
                                    }
                                }
                                if(!this.z.next()) {
                                    this.z = null;
                                }
                                this.p = 3;
                                return 0;
                            }
                            if(o3.track.sampleTransformation == 1) {
                                this.A = v13 - 8;
                                ((x3.j)n0).skipFully(8);
                            }
                            if("audio/ac4".equals(this.z.track.format.sampleMimeType)) {
                                this.B = this.z.outputSampleEncryptionData(this.A, 7);
                                t3.d.getAc4SampleHeader(this.A, this.i);
                                this.z.output.sampleData(this.i, 7);
                                this.B += 7;
                            }
                            else {
                                this.B = this.z.outputSampleEncryptionData(this.A, 0);
                            }
                            this.A += this.B;
                            this.p = 4;
                            this.C = 0;
                        }
                    }
                    z z3 = this.z.fragment;
                    x x0 = this.z.track;
                    F f0 = this.z.output;
                    int v15 = this.z.currentSampleIndex;
                    long v16 = z3.getSamplePresentationTimeUs(v15);
                    if(q0 != null) {
                        v16 = q0.adjustSampleTimestamp(v16);
                    }
                    int v17 = x0.nalUnitLengthFieldLength;
                    if(v17 == 0) {
                        while(true) {
                            int v24 = this.B;
                            int v25 = this.A;
                            if(v24 >= v25) {
                                break;
                            }
                            int v26 = f0.sampleData(n0, v25 - v24, false);
                            this.B += v26;
                        }
                    }
                    else {
                        E e1 = this.f;
                        byte[] arr_b = e1.data;
                        arr_b[0] = 0;
                        arr_b[1] = 0;
                        arr_b[2] = 0;
                        int v18 = 4 - v17;
                        while(this.B < this.A) {
                            int v19 = this.C;
                            if(v19 == 0) {
                                ((x3.j)n0).readFully(arr_b, v18, v17 + 1);
                                e1.setPosition(0);
                                int v20 = e1.readInt();
                                if(v20 < 1) {
                                    throw new ParserException("Invalid NAL length");
                                }
                                this.C = v20 - 1;
                                this.e.setPosition(0);
                                f0.sampleData(this.e, 4);
                                f0.sampleData(e1, 1);
                                if(this.G.length > 0) {
                                    e2 = e1;
                                    if(C.isNalUnitSei(x0.format.sampleMimeType, arr_b[4])) {
                                        z4 = true;
                                        goto label_125;
                                    }
                                }
                                else {
                                    e2 = e1;
                                }
                                z4 = false;
                            label_125:
                                this.D = z4;
                                this.B += 5;
                                this.A += v18;
                                e1 = e2;
                            }
                            else {
                                if(this.D) {
                                    this.g.reset(v19);
                                    v21 = v18;
                                    arr_b1 = arr_b;
                                    ((x3.j)n0).readFully(this.g.data, 0, this.C);
                                    f0.sampleData(this.g, this.C);
                                    v22 = this.C;
                                    int v23 = C.unescapeStream(this.g.data, this.g.limit());
                                    this.g.setPosition(((int)"video/hevc".equals(x0.format.sampleMimeType)));
                                    this.g.setLimit(v23);
                                    X3.m.consume(v16, this.g, this.G);
                                }
                                else {
                                    v21 = v18;
                                    arr_b1 = arr_b;
                                    v22 = f0.sampleData(n0, v19, false);
                                }
                                this.B += v22;
                                this.C -= v22;
                                v18 = v21;
                                arr_b = arr_b1;
                            }
                        }
                    }
                    boolean z5 = z3.sampleIsSyncFrameTable[v15];
                    y y1 = this.z.a();
                    if(y1 == null) {
                        v27 = z5;
                        e3 = null;
                    }
                    else {
                        v27 = z5 | 0x40000000;
                        e3 = y1.cryptoData;
                    }
                    f0.sampleMetadata(v16, v27, this.A, 0, e3);
                    while(!arrayDeque1.isEmpty()) {
                        D3.n n1 = (D3.n)arrayDeque1.removeFirst();
                        this.v -= n1.size;
                        long v28 = q0 == null ? n1.presentationTimeDeltaUs + v16 : q0.adjustSampleTimestamp(n1.presentationTimeDeltaUs + v16);
                        F[] arr_f = this.F;
                        for(int v29 = 0; v29 < arr_f.length; ++v29) {
                            arr_f[v29].sampleMetadata(v28, 1, n1.size, this.v, null);
                        }
                    }
                    if(!this.z.next()) {
                        this.z = null;
                    }
                    this.p = 3;
                    return 0;
                }
            }
            E e8 = this.l;
            if(this.s == 0) {
                if(!((x3.j)n0).readFully(e8.data, 0, 8, true)) {
                    return -1;
                }
                this.s = 8;
                e8.setPosition(0);
                this.r = e8.readUnsignedInt();
                this.q = e8.readInt();
            }
            long v63 = this.r;
            if(v63 == 1L) {
                ((x3.j)n0).readFully(e8.data, 8, 8);
                this.s += 8;
                this.r = e8.readUnsignedLongToLong();
            }
            else if(v63 == 0L) {
                long v64 = ((x3.j)n0).getLength();
                if(v64 == -1L && !arrayDeque0.isEmpty()) {
                    v64 = ((a)arrayDeque0.peek()).endPosition;
                }
                if(v64 != -1L) {
                    this.r = v64 - ((x3.j)n0).getPosition() + ((long)this.s);
                }
            }
            if(this.r < ((long)this.s)) {
                break;
            }
            long v65 = ((x3.j)n0).getPosition() - ((long)this.s);
            if(this.q == 0x6D6F6F66) {
                int v66 = sparseArray0.size();
                for(int v67 = 0; v67 < v66; ++v67) {
                    z z6 = ((D3.o)sparseArray0.valueAt(v67)).fragment;
                    z6.atomPosition = v65;
                    z6.auxiliaryDataPosition = v65;
                    z6.dataPosition = v65;
                }
            }
            switch(this.q) {
                case 1835295092: {
                    this.z = null;
                    this.u = this.r + v65;
                    if(!this.H) {
                        this.E.seekMap(new B(this.x, v65));
                        this.H = true;
                    }
                    this.p = 2;
                    break;
                }
                case 1701082227: 
                case 0x6D646961: 
                case 1835626086: 
                case 0x6D6F6F66: 
                case 0x6D6F6F76: 
                case 0x6D766578: 
                case 1937007212: 
                case 1953653094: 
                case 1953653099: {
                    long v69 = ((x3.j)n0).getPosition() + this.r - 8L;
                    arrayDeque0.push(new a(this.q, v69));
                    if(this.r == ((long)this.s)) {
                        this.d(v69);
                    }
                    else {
                        goto label_358;
                    }
                    break;
                }
                case 1701606260: 
                case 1701671783: 
                case 0x68646C72: 
                case 0x6D646864: 
                case 1835362404: 
                case 0x6D766864: 
                case 0x70737368: 
                case 0x7361696F: 
                case 0x7361697A: 
                case 0x73626770: 
                case 1936027235: 
                case 0x73677064: 
                case 1936286840: 
                case 1937011556: 
                case 0x74666474: 
                case 0x74666864: 
                case 0x746B6864: 
                case 0x74726578: 
                case 0x7472756E: 
                case 1970628964: {
                    if(this.s != 8) {
                        throw new ParserException("Leaf atom defines extended atom size (unsupported).");
                    }
                    long v68 = this.r;
                    if(v68 > 0x7FFFFFFFL) {
                        throw new ParserException("Leaf atom with length > 2147483647 (unsupported).");
                    }
                    E e9 = new E(((int)v68));
                    this.t = e9;
                    System.arraycopy(e8.data, 0, e9.data, 0, 8);
                    this.p = 1;
                    break;
                }
                default: {
                    if(this.r > 0x7FFFFFFFL) {
                        throw new ParserException("Skipping atom with length > 2147483647 (unsupported).");
                    }
                    this.t = null;
                    this.p = 1;
                    break;
                }
            }
            continue;
        label_358:
            this.p = 0;
            this.s = 0;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    @Override  // x3.m
    public void release() {
    }

    @Override  // x3.m
    public void seek(long v, long v1) {
        SparseArray sparseArray0 = this.d;
        int v2 = sparseArray0.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            ((D3.o)sparseArray0.valueAt(v3)).reset();
        }
        this.n.clear();
        this.v = 0;
        this.w = v1;
        this.m.clear();
        this.p = 0;
        this.s = 0;
    }

    @Override  // x3.m
    public boolean sniff(n n0) {
        return w.sniffFragmented(n0);
    }
}

