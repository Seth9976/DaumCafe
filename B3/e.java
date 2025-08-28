package B3;

import android.util.SparseArray;
import androidx.compose.ui.contentcapture.a;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData.SchemeData;
import com.google.android.exoplayer2.drm.DrmInitData;
import j4.E;
import j4.v;
import j4.w;
import java.util.Arrays;
import r3.k;
import x3.B;
import x3.j;
import x3.n;
import x3.o;

public final class e implements c {
    public final h a;

    public e(h h0) {
        super();
        this.a = h0;
    }

    @Override  // B3.c
    public void binaryElement(int v, int v1, n n0) {
        int v12;
        int v9;
        int v7;
        h h0 = this.a;
        SparseArray sparseArray0 = h0.c;
        int v2 = 4;
        if(v == 0xA1 || v == 0xA3) {
            E e0 = h0.g;
            if(h0.G == 0) {
                h0.M = (int)h0.b.readUnsignedVarint(n0, false, true, 8);
                h0.N = h0.b.getLastLength();
                h0.I = 0x8000000000000001L;
                h0.G = 1;
                e0.reset();
            }
            Object object0 = sparseArray0.get(h0.M);
            if(((f)object0) == null) {
                ((j)n0).skipFully(v1 - h0.N);
                h0.G = 0;
                return;
            }
            if(h0.G == 1) {
                h0.c(n0, 3);
                int v3 = (e0.data[2] & 6) >> 1;
                if(v3 == 0) {
                    h0.K = 1;
                    int[] arr_v = h0.L;
                    if(arr_v == null) {
                        arr_v = new int[1];
                    }
                    else if(arr_v.length < 1) {
                        arr_v = new int[Math.max(arr_v.length * 2, 1)];
                    }
                    h0.L = arr_v;
                    arr_v[0] = v1 - h0.N - 3;
                    goto label_140;
                }
                else {
                    h0.c(n0, 4);
                    int v4 = (e0.data[3] & 0xFF) + 1;
                    h0.K = v4;
                    int[] arr_v1 = h0.L;
                    if(arr_v1 == null) {
                        arr_v1 = new int[v4];
                    }
                    else if(arr_v1.length < v4) {
                        arr_v1 = new int[Math.max(arr_v1.length * 2, v4)];
                    }
                    h0.L = arr_v1;
                    if(v3 == 2) {
                        Arrays.fill(arr_v1, 0, h0.K, (v1 - h0.N - 4) / h0.K);
                        goto label_140;
                    }
                    else if(v3 == 1) {
                        int v5 = 0;
                        int v6 = 0;
                        while(true) {
                            v7 = h0.K - 1;
                            if(v5 >= v7) {
                                break;
                            }
                            h0.L[v5] = 0;
                            while(true) {
                                h0.c(n0, v2 + 1);
                                int v8 = e0.data[v2] & 0xFF;
                                int[] arr_v2 = h0.L;
                                v9 = arr_v2[v5] + v8;
                                arr_v2[v5] = v9;
                                if(v8 != 0xFF) {
                                    break;
                                }
                                ++v2;
                            }
                            v6 += v9;
                            ++v5;
                            ++v2;
                        }
                        h0.L[v7] = v1 - h0.N - v2 - v6;
                        goto label_140;
                    }
                    else {
                        if(v3 != 3) {
                            throw new ParserException("Unexpected lacing value: " + v3);
                        }
                        int v10 = 0;
                        int v11 = 0;
                        while(true) {
                            v12 = h0.K - 1;
                            if(v10 >= v12) {
                                goto label_139;
                            }
                            h0.L[v10] = 0;
                            h0.c(n0, v2 + 1);
                            if(e0.data[v2] == 0) {
                                throw new ParserException("No valid varint length mask found");
                            }
                            int v13 = 0;
                            while(true) {
                                if(v13 < 8) {
                                    int v14 = 1 << 7 - v13;
                                    if((e0.data[v2] & v14) == 0) {
                                        ++v13;
                                        continue;
                                    }
                                    else {
                                        int v15 = v2 + 1 + v13;
                                        h0.c(n0, v15);
                                        int v16 = v2 + 1;
                                        long v17;
                                        for(v17 = (long)(e0.data[v2] & 0xFF & ~v14); v16 < v15; v17 = v17 << 8 | ((long)v18)) {
                                            int v18 = e0.data[v16] & 0xFF;
                                            ++v16;
                                        }
                                        if(v10 > 0) {
                                            v17 -= (1L << v13 * 7 + 6) - 1L;
                                        }
                                        v2 = v15;
                                        break;
                                    }
                                }
                                v17 = 0L;
                                ++v2;
                                break;
                            }
                            if(v17 < 0xFFFFFFFF80000000L || v17 > 0x7FFFFFFFL) {
                                break;
                            }
                            int v19 = (int)v17;
                            int[] arr_v3 = h0.L;
                            if(v10 != 0) {
                                v19 += arr_v3[v10 - 1];
                            }
                            arr_v3[v10] = v19;
                            v11 += v19;
                            ++v10;
                        }
                        throw new ParserException("EBML lacing sample size out of range.");
                    label_139:
                        h0.L[v12] = v1 - h0.N - v2 - v11;
                    label_140:
                        long v20 = h0.B;
                        h0.H = h0.e(((long)(e0.data[1] & 0xFF | e0.data[0] << 8))) + v20;
                        int v21 = e0.data[2];
                        h0.O = (((f)object0).type == 2 || v == 0xA3 && (v21 & 0x80) == 0x80 ? 1 : 0) | ((v21 & 8) == 8 ? 0 : 0x80000000);
                        h0.G = 2;
                        h0.J = 0;
                    }
                }
            }
            if(v == 0xA3) {
                int v22;
                while((v22 = h0.J) < h0.K) {
                    int v23 = h0.f(n0, ((f)object0), h0.L[v22]);
                    h0.a(((f)object0), h0.H + ((long)(h0.J * ((f)object0).defaultSampleDurationNs / 1000)), h0.O, v23, 0);
                    ++h0.J;
                }
                h0.G = 0;
                return;
            }
            int v24;
            while((v24 = h0.J) < h0.K) {
                int[] arr_v4 = h0.L;
                arr_v4[v24] = h0.f(n0, ((f)object0), arr_v4[v24]);
                ++h0.J;
            }
        }
        else {
            switch(v) {
                case 0xA5: {
                    goto label_31;
                }
                case 0x4255: {
                    goto label_26;
                }
                case 18402: {
                    goto label_21;
                }
                case 0x53AB: {
                    goto label_16;
                }
                case 25506: {
                    goto label_11;
                }
                case 30322: {
                    goto label_6;
                }
            }
            throw new ParserException("Unexpected id: " + v);
        label_6:
            f f0 = h0.u;
            byte[] arr_b = new byte[v1];
            f0.projectionData = arr_b;
            ((j)n0).readFully(arr_b, 0, v1);
            return;
        label_11:
            f f1 = h0.u;
            byte[] arr_b1 = new byte[v1];
            f1.codecPrivate = arr_b1;
            ((j)n0).readFully(arr_b1, 0, v1);
            return;
        label_16:
            Arrays.fill(h0.i.data, 0);
            ((j)n0).readFully(h0.i.data, 4 - v1, v1);
            h0.i.setPosition(0);
            h0.w = (int)h0.i.readUnsignedInt();
            return;
        label_21:
            byte[] arr_b2 = new byte[v1];
            ((j)n0).readFully(arr_b2, 0, v1);
            f f2 = h0.u;
            f2.cryptoData = new x3.E(1, arr_b2, 0, 0);
            return;
        label_26:
            f f3 = h0.u;
            byte[] arr_b3 = new byte[v1];
            f3.sampleStrippedBytes = arr_b3;
            ((j)n0).readFully(arr_b3, 0, v1);
            return;
        label_31:
            if(h0.G == 2) {
                f f4 = (f)sparseArray0.get(h0.M);
                if(h0.P == 4 && "V_VP9".equals(f4.codecId)) {
                    h0.n.reset(v1);
                    ((j)n0).readFully(h0.n.data, 0, v1);
                    return;
                }
                ((j)n0).skipFully(v1);
            }
        }
    }

    @Override  // B3.c
    public void endMasterElement(int v) {
        B b0;
        h h0 = this.a;
        SparseArray sparseArray0 = h0.c;
        switch(v) {
            case 0xA0: {
                if(h0.G == 2) {
                    int v3 = 0;
                    for(int v2 = 0; v2 < h0.K; ++v2) {
                        v3 += h0.L[v2];
                    }
                    f f0 = (f)sparseArray0.get(h0.M);
                    int v4 = 0;
                    while(v4 < h0.K) {
                        long v5 = h0.H + ((long)(f0.defaultSampleDurationNs * v4 / 1000));
                        int v6 = v4 != 0 || h0.Q ? h0.O : h0.O | 1;
                        int v7 = h0.L[v4];
                        int v8 = v3 - v7;
                        h0.a(f0, v5, v6, v7, v8);
                        ++v4;
                        v3 = v8;
                    }
                    h0.G = 0;
                    return;
                }
                break;
            }
            case 0xAE: {
                String s = h0.u.codecId;
                if("V_VP8".equals(s) || "V_VP9".equals(s) || "V_AV1".equals(s) || "V_MPEG2".equals(s) || "V_MPEG4/ISO/SP".equals(s) || "V_MPEG4/ISO/ASP".equals(s) || "V_MPEG4/ISO/AP".equals(s) || "V_MPEG4/ISO/AVC".equals(s) || "V_MPEGH/ISO/HEVC".equals(s) || "V_MS/VFW/FOURCC".equals(s) || "V_THEORA".equals(s) || "A_OPUS".equals(s) || "A_VORBIS".equals(s) || "A_AAC".equals(s) || "A_MPEG/L2".equals(s) || "A_MPEG/L3".equals(s) || "A_AC3".equals(s) || "A_EAC3".equals(s) || "A_TRUEHD".equals(s) || "A_DTS".equals(s) || "A_DTS/EXPRESS".equals(s) || "A_DTS/LOSSLESS".equals(s) || "A_FLAC".equals(s) || "A_MS/ACM".equals(s) || "A_PCM/INT/LIT".equals(s) || "S_TEXT/UTF8".equals(s) || "S_TEXT/ASS".equals(s) || "S_VOBSUB".equals(s) || "S_HDMV/PGS".equals(s) || "S_DVBSUB".equals(s)) {
                    h0.u.initializeOutput(h0.a0, h0.u.number);
                    sparseArray0.put(h0.u.number, h0.u);
                }
                h0.u = null;
                return;
            }
            case 0x4DBB: {
                int v9 = h0.w;
                if(v9 == -1) {
                    throw new ParserException("Mandatory element SeekID or SeekPosition not found");
                }
                long v10 = h0.x;
                if(v10 == -1L) {
                    throw new ParserException("Mandatory element SeekID or SeekPosition not found");
                }
                if(v9 == 0x1C53BB6B) {
                    h0.z = v10;
                    return;
                }
                break;
            }
            case 0x6240: {
                f f1 = h0.u;
                if(f1.hasContentEncryption) {
                    x3.E e0 = f1.cryptoData;
                    if(e0 == null) {
                        throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                    }
                    f1.drmInitData = new DrmInitData(new SchemeData[]{new SchemeData(k.UUID_NIL, "video/webm", e0.encryptionKey)});
                    return;
                }
                break;
            }
            case 0x6D80: {
                if(h0.u.hasContentEncryption && h0.u.sampleStrippedBytes != null) {
                    throw new ParserException("Combining encryption and compression is not supported");
                }
                break;
            }
            case 357149030: {
                if(h0.r == 0x8000000000000001L) {
                    h0.r = 1000000L;
                }
                long v11 = h0.s;
                if(v11 != 0x8000000000000001L) {
                    h0.t = h0.e(v11);
                    return;
                }
                break;
            }
            case 0x1654AE6B: {
                if(sparseArray0.size() == 0) {
                    throw new ParserException("No valid tracks were found");
                }
                h0.a0.endTracks();
                return;
            }
            case 0x1C53BB6B: {
                if(!h0.v) {
                    o o0 = h0.a0;
                    if(Long.compare(h0.q, -1L) == 0 || h0.t == 0x8000000000000001L || (h0.C == null || h0.C.size() == 0) || (h0.D == null || h0.D.size() != h0.C.size())) {
                        h0.C = null;
                        h0.D = null;
                        b0 = new B(h0.t);
                    }
                    else {
                        int v12 = h0.C.size();
                        int[] arr_v = new int[v12];
                        long[] arr_v1 = new long[v12];
                        long[] arr_v2 = new long[v12];
                        long[] arr_v3 = new long[v12];
                        for(int v13 = 0; v13 < v12; ++v13) {
                            arr_v3[v13] = h0.C.get(v13);
                            long v14 = h0.q;
                            arr_v1[v13] = h0.D.get(v13) + v14;
                        }
                        for(int v1 = 0; v1 < v12 - 1; ++v1) {
                            arr_v[v1] = (int)(arr_v1[v1 + 1] - arr_v1[v1]);
                            arr_v2[v1] = arr_v3[v1 + 1] - arr_v3[v1];
                        }
                        arr_v[v12 - 1] = (int)(h0.q + h0.p - arr_v1[v12 - 1]);
                        long v15 = h0.t - arr_v3[v12 - 1];
                        arr_v2[v12 - 1] = v15;
                        if(v15 <= 0L) {
                            v.w("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + v15);
                            arr_v = Arrays.copyOf(arr_v, v12 - 1);
                            arr_v1 = Arrays.copyOf(arr_v1, v12 - 1);
                            arr_v2 = Arrays.copyOf(arr_v2, v12 - 1);
                            arr_v3 = Arrays.copyOf(arr_v3, v12 - 1);
                        }
                        h0.C = null;
                        h0.D = null;
                        b0 = new x3.h(arr_v, arr_v1, arr_v2, arr_v3);
                    }
                    o0.seekMap(b0);
                    h0.v = true;
                    return;
                }
                break;
            }
        }
    }

    @Override  // B3.c
    public void floatElement(int v, double f) {
        h h0 = this.a;
        switch(v) {
            case 0xB5: {
                h0.u.sampleRate = (int)f;
                return;
            }
            case 0x4489: {
                h0.s = (long)f;
                return;
            }
            case 0x55D1: {
                h0.u.primaryRChromaticityX = (float)f;
                return;
            }
            case 21970: {
                h0.u.primaryRChromaticityY = (float)f;
                return;
            }
            case 0x55D3: {
                h0.u.primaryGChromaticityX = (float)f;
                return;
            }
            case 0x55D4: {
                h0.u.primaryGChromaticityY = (float)f;
                return;
            }
            case 0x55D5: {
                h0.u.primaryBChromaticityX = (float)f;
                return;
            }
            case 0x55D6: {
                h0.u.primaryBChromaticityY = (float)f;
                return;
            }
            case 0x55D7: {
                h0.u.whitePointChromaticityX = (float)f;
                return;
            }
            case 0x55D8: {
                h0.u.whitePointChromaticityY = (float)f;
                return;
            }
            case 0x55D9: {
                h0.u.maxMasteringLuminance = (float)f;
                return;
            }
            case 0x55DA: {
                h0.u.minMasteringLuminance = (float)f;
                return;
            }
            case 30323: {
                h0.u.projectionPoseYaw = (float)f;
                return;
            }
            case 30324: {
                h0.u.projectionPosePitch = (float)f;
                return;
            }
            case 30325: {
                h0.u.projectionPoseRoll = (float)f;
                return;
            }
            default: {
                h0.getClass();
            }
        }
    }

    @Override  // B3.c
    public int getElementType(int v) {
        this.a.getClass();
        switch(v) {
            case 0xA1: 
            case 0xA3: 
            case 0xA5: 
            case 0x4255: 
            case 18402: 
            case 0x53AB: 
            case 25506: 
            case 30322: {
                return 4;
            }
            case 0xB5: 
            case 0x4489: 
            case 0x55D1: 
            case 21970: 
            case 0x55D3: 
            case 0x55D4: 
            case 0x55D5: 
            case 0x55D6: 
            case 0x55D7: 
            case 0x55D8: 
            case 0x55D9: 
            case 0x55DA: 
            case 30323: 
            case 30324: 
            case 30325: {
                return 5;
            }
            case 0x86: 
            case 17026: 
            case 0x536E: 
            case 0x22B59C: {
                return 3;
            }
            case 0x83: 
            case 0x88: 
            case 0x9B: 
            case 0x9F: 
            case 0xB0: 
            case 0xB3: 
            case 0xBA: 
            case 0xD7: 
            case 0xE7: 
            case 0xEE: 
            case 0xF1: 
            case 0xFB: 
            case 16980: 
            case 17029: 
            case 0x42F7: 
            case 18401: 
            case 18408: 
            case 0x5031: 
            case 20530: 
            case 21420: 
            case 0x53B8: 
            case 0x54B0: 
            case 0x54B2: 
            case 21690: 
            case 21930: 
            case 0x55B9: 
            case 0x55BA: 
            case 0x55BB: 
            case 0x55BC: 
            case 0x55BD: 
            case 0x55EE: 
            case 0x56AA: 
            case 22203: 
            case 0x6264: 
            case 30321: 
            case 2352003: 
            case 2807729: {
                return 2;
            }
            case 0xA0: 
            case 0xA6: 
            case 0xAE: 
            case 0xB7: 
            case 0xBB: 
            case 0xE0: 
            case 0xE1: 
            case 18407: 
            case 0x4DBB: 
            case 0x5034: 
            case 0x5035: 
            case 0x55B0: 
            case 0x55D0: 
            case 0x6240: 
            case 0x6D80: 
            case 30113: 
            case 30320: 
            case 290298740: 
            case 357149030: 
            case 0x1654AE6B: 
            case 0x18538067: 
            case 0x1A45DFA3: 
            case 0x1C53BB6B: 
            case 0x1F43B675: {
                return 1;
            }
            default: {
                return 0;
            }
        }
    }

    @Override  // B3.c
    public void integerElement(int v, long v1) {
        h h0 = this.a;
        h0.getClass();
        switch(v) {
            case 0x5031: {
                if(v1 != 0L) {
                    throw new ParserException(a.j(v1, "ContentEncodingOrder ", " not supported"));
                }
                break;
            }
            case 20530: {
                if(v1 != 1L) {
                    throw new ParserException(a.j(v1, "ContentEncodingScope ", " not supported"));
                }
                break;
            }
            default: {
                boolean z = false;
            alab1:
                switch(v) {
                    case 0x83: {
                        h0.u.type = (int)v1;
                        return;
                    }
                    case 0x88: {
                        f f0 = h0.u;
                        if(v1 == 1L) {
                            z = true;
                        }
                        f0.flagDefault = z;
                        return;
                    }
                    case 0x9B: {
                        h0.I = h0.e(v1);
                        return;
                    }
                    case 0x9F: {
                        h0.u.channelCount = (int)v1;
                        return;
                    }
                    case 0xB0: {
                        h0.u.width = (int)v1;
                        return;
                    }
                    case 0xB3: {
                        h0.C.add(h0.e(v1));
                        return;
                    }
                    case 0xBA: {
                        h0.u.height = (int)v1;
                        return;
                    }
                    case 0xD7: {
                        h0.u.number = (int)v1;
                        return;
                    }
                    case 0xE7: {
                        h0.B = h0.e(v1);
                        return;
                    }
                    case 0xEE: {
                        h0.P = (int)v1;
                        return;
                    }
                    case 0xF1: {
                        if(!h0.E) {
                            h0.D.add(v1);
                            h0.E = true;
                            return;
                        }
                        break;
                    }
                    case 0xFB: {
                        h0.Q = true;
                        return;
                    }
                    case 16980: {
                        if(v1 != 3L) {
                            throw new ParserException(a.j(v1, "ContentCompAlgo ", " not supported"));
                        }
                        break;
                    }
                    case 17029: {
                        if(v1 < 1L || v1 > 2L) {
                            throw new ParserException(a.j(v1, "DocTypeReadVersion ", " not supported"));
                        }
                        break;
                    }
                    case 0x42F7: {
                        if(v1 != 1L) {
                            throw new ParserException(a.j(v1, "EBMLReadVersion ", " not supported"));
                        }
                        break;
                    }
                    case 18401: {
                        if(v1 != 5L) {
                            throw new ParserException(a.j(v1, "ContentEncAlgo ", " not supported"));
                        }
                        break;
                    }
                    case 18408: {
                        if(v1 != 1L) {
                            throw new ParserException(a.j(v1, "AESSettingsCipherMode ", " not supported"));
                        }
                        break;
                    }
                    case 21420: {
                        h0.x = v1 + h0.q;
                        return;
                    }
                    case 0x53B8: {
                        switch(((int)v1)) {
                            case 0: {
                                h0.u.stereoMode = 0;
                                return;
                            }
                            case 1: {
                                h0.u.stereoMode = 2;
                                return;
                            }
                            case 3: {
                                h0.u.stereoMode = 1;
                                return;
                            }
                        }
                        if(((int)v1) == 15) {
                            h0.u.stereoMode = 3;
                            return;
                        }
                        break;
                    }
                    case 0x54B0: {
                        h0.u.displayWidth = (int)v1;
                        return;
                    }
                    case 0x54B2: {
                        h0.u.displayUnit = (int)v1;
                        return;
                    }
                    case 21690: {
                        h0.u.displayHeight = (int)v1;
                        return;
                    }
                    case 21930: {
                        f f1 = h0.u;
                        if(v1 == 1L) {
                            z = true;
                        }
                        f1.flagForced = z;
                        return;
                    }
                    case 0x55B9: {
                        switch(((int)v1)) {
                            case 1: {
                                h0.u.colorRange = 2;
                                return;
                            }
                            case 2: {
                                h0.u.colorRange = 1;
                                return;
                            }
                            default: {
                                return;
                            }
                        }
                    }
                    case 0x55BA: {
                        switch(((int)v1)) {
                            case 1: {
                                h0.u.colorTransfer = 3;
                                return;
                            }
                            case 16: {
                                h0.u.colorTransfer = 6;
                                return;
                            label_54:
                                switch(((int)v1)) {
                                    case 6: 
                                    case 7: {
                                        h0.u.colorTransfer = 3;
                                        return;
                                    }
                                    case 18: {
                                        h0.u.colorTransfer = 7;
                                        return;
                                    }
                                    default: {
                                        return;
                                    }
                                }
                            }
                            default: {
                                goto label_54;
                            }
                        }
                    }
                    case 0x55BB: {
                        f f2 = h0.u;
                        f2.hasColorInfo = true;
                        switch(((int)v1)) {
                            case 1: {
                                f2.colorSpace = 1;
                                return;
                            }
                            case 4: {
                                break;
                            }
                            case 9: {
                                f2.colorSpace = 6;
                                return;
                            label_119:
                                if(((int)v1) == 5 || ((int)v1) == 6 || ((int)v1) == 7) {
                                    break;
                                }
                                break alab1;
                            }
                            default: {
                                goto label_119;
                            }
                        }
                        f2.colorSpace = 2;
                        return;
                    }
                    case 0x55BC: {
                        h0.u.maxContentLuminance = (int)v1;
                        return;
                    }
                    case 0x55BD: {
                        h0.u.maxFrameAverageLuminance = (int)v1;
                        return;
                    }
                    case 0x55EE: {
                        h0.u.maxBlockAdditionId = (int)v1;
                        return;
                    }
                    case 0x56AA: {
                        h0.u.codecDelayNs = v1;
                        return;
                    }
                    case 22203: {
                        h0.u.seekPreRollNs = v1;
                        return;
                    }
                    case 0x6264: {
                        h0.u.audioBitDepth = (int)v1;
                        return;
                    }
                    case 30321: {
                        switch(((int)v1)) {
                            case 0: {
                                h0.u.projectionType = 0;
                                return;
                            }
                            case 1: {
                                h0.u.projectionType = 1;
                                return;
                            }
                            case 2: {
                                h0.u.projectionType = 2;
                                return;
                            }
                            case 3: {
                                h0.u.projectionType = 3;
                                return;
                            }
                            default: {
                                return;
                            }
                        }
                    }
                    case 2352003: {
                        h0.u.defaultSampleDurationNs = (int)v1;
                        return;
                    }
                    case 2807729: {
                        h0.r = v1;
                    }
                }
            }
        }
    }

    @Override  // B3.c
    public boolean isLevel1Element(int v) {
        this.a.getClass();
        return v == 357149030 || v == 0x1654AE6B || v == 0x1C53BB6B || v == 0x1F43B675;
    }

    @Override  // B3.c
    public void startMasterElement(int v, long v1, long v2) {
        h h0 = this.a;
        h0.getClass();
        switch(v) {
            case 0xA0: {
                h0.Q = false;
                break;
            }
            case 0xAE: {
                f f0 = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
                f0.width = -1;
                f0.height = -1;
                f0.displayWidth = -1;
                f0.displayHeight = -1;
                f0.displayUnit = 0;
                f0.projectionType = -1;
                f0.projectionPoseYaw = 0.0f;
                f0.projectionPosePitch = 0.0f;
                f0.projectionPoseRoll = 0.0f;
                f0.projectionData = null;
                f0.stereoMode = -1;
                f0.hasColorInfo = false;
                f0.colorSpace = -1;
                f0.colorTransfer = -1;
                f0.colorRange = -1;
                f0.maxContentLuminance = 1000;
                f0.maxFrameAverageLuminance = 200;
                f0.primaryRChromaticityX = -1.0f;
                f0.primaryRChromaticityY = -1.0f;
                f0.primaryGChromaticityX = -1.0f;
                f0.primaryGChromaticityY = -1.0f;
                f0.primaryBChromaticityX = -1.0f;
                f0.primaryBChromaticityY = -1.0f;
                f0.whitePointChromaticityX = -1.0f;
                f0.whitePointChromaticityY = -1.0f;
                f0.maxMasteringLuminance = -1.0f;
                f0.minMasteringLuminance = -1.0f;
                f0.channelCount = 1;
                f0.audioBitDepth = -1;
                f0.sampleRate = 8000;
                f0.codecDelayNs = 0L;
                f0.seekPreRollNs = 0L;
                f0.flagDefault = true;
                f0.a = "eng";
                h0.u = f0;
                return;
            }
            case 0xBB: {
                h0.E = false;
                return;
            }
            case 0x4DBB: {
                h0.w = -1;
                h0.x = -1L;
                return;
            }
            case 0x5035: {
                h0.u.hasContentEncryption = true;
                return;
            }
            case 0x55D0: {
                h0.u.hasColorInfo = true;
                return;
            }
            case 0x18538067: {
                if(h0.q != -1L && h0.q != v1) {
                    throw new ParserException("Multiple Segment elements not supported");
                }
                h0.q = v1;
                h0.p = v2;
                return;
            }
            case 0x1C53BB6B: {
                h0.C = new w();
                h0.D = new w();
                return;
            }
            case 0x1F43B675: {
                if(!h0.v) {
                    if(h0.d && h0.z != -1L) {
                        h0.y = true;
                        return;
                    }
                    h0.a0.seekMap(new B(h0.t));
                    h0.v = true;
                    return;
                }
                break;
            }
        }
    }

    @Override  // B3.c
    public void stringElement(int v, String s) {
        h h0 = this.a;
        h0.getClass();
        switch(v) {
            case 0x86: {
                h0.u.codecId = s;
                return;
            }
            case 17026: {
                if(!"webm".equals(s) && !"matroska".equals(s)) {
                    throw new ParserException("DocType " + s + " not supported");
                }
                return;
            }
            case 0x536E: {
                h0.u.name = s;
                return;
            }
            case 0x22B59C: {
                h0.u.a = s;
            }
        }
    }
}

