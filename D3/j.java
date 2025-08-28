package D3;

import B.e;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import com.google.android.exoplayer2.metadata.Metadata;
import j4.E;
import j4.Y;
import j4.a;
import j4.v;
import j4.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.daum.android.cafe.widget.errorlayout.d;
import x3.w;

public abstract class j {
    public static final byte[] a;

    static {
        j.a = Y.getUtf8Bytes("OpusHead");
    }

    public static Pair a(int v, E e0) {
        e0.setPosition(v + 12);
        e0.skipBytes(1);
        j.b(e0);
        e0.skipBytes(2);
        int v1 = e0.readUnsignedByte();
        if((v1 & 0x80) != 0) {
            e0.skipBytes(2);
        }
        if((v1 & 0x40) != 0) {
            e0.skipBytes(e0.readUnsignedShort());
        }
        if((v1 & 0x20) != 0) {
            e0.skipBytes(2);
        }
        e0.skipBytes(1);
        j.b(e0);
        String s = z.getMimeTypeFromMp4ObjectType(e0.readUnsignedByte());
        if(!"audio/mpeg".equals(s) && !"audio/vnd.dts".equals(s) && !"audio/vnd.dts.hd".equals(s)) {
            e0.skipBytes(12);
            e0.skipBytes(1);
            int v2 = j.b(e0);
            byte[] arr_b = new byte[v2];
            e0.readBytes(arr_b, 0, v2);
            return Pair.create(s, arr_b);
        }
        return Pair.create(s, null);
    }

    public static int b(E e0) {
        int v = e0.readUnsignedByte();
        int v1;
        for(v1 = v & 0x7F; (v & 0x80) == 0x80; v1 = v1 << 7 | v & 0x7F) {
            v = e0.readUnsignedByte();
        }
        return v1;
    }

    public static Pair c(E e0, int v, int v1) {
        Pair pair0;
        Object object1;
        Integer integer1;
        byte[] arr_b2;
        int v13;
        int v12;
        int v2 = e0.getPosition();
        while(v2 - v < v1) {
            e0.setPosition(v2);
            int v3 = e0.readInt();
            boolean z = false;
            a.checkArgument(v3 > 0, "childAtomSize should be positive");
            if(e0.readInt() == 0x73696E66) {
                int v4 = v2 + 8;
                int v5 = 0;
                int v6 = -1;
                Object object0 = null;
                Integer integer0 = null;
                while(v4 - v2 < v3) {
                    e0.setPosition(v4);
                    int v7 = e0.readInt();
                    int v8 = e0.readInt();
                    if(v8 == 0x66726D61) {
                        integer0 = e0.readInt();
                    }
                    else {
                        switch(v8) {
                            case 0x73636869: {
                                v6 = v4;
                                v5 = v7;
                                break;
                            }
                            case 0x7363686D: {
                                e0.skipBytes(4);
                                object0 = e0.readString(4);
                            }
                        }
                    }
                    v4 += v7;
                }
                if("cenc".equals(object0) || "cbc1".equals(object0) || "cens".equals(object0) || "cbcs".equals(object0)) {
                    a.checkArgument(integer0 != null, "frma atom is mandatory");
                    a.checkArgument(v6 != -1, "schi atom is mandatory");
                    int v9 = v6 + 8;
                    while(true) {
                        if(v9 - v6 < v5) {
                            e0.setPosition(v9);
                            int v10 = e0.readInt();
                            if(e0.readInt() == 1952804451) {
                                int v11 = c.parseFullAtomVersion(e0.readInt());
                                e0.skipBytes(1);
                                if(v11 == 0) {
                                    e0.skipBytes(1);
                                    v12 = 0;
                                    v13 = 0;
                                }
                                else {
                                    int v14 = e0.readUnsignedByte();
                                    v12 = v14 & 15;
                                    v13 = (v14 & 0xF0) >> 4;
                                }
                                boolean z1 = e0.readUnsignedByte() == 1;
                                int v15 = e0.readUnsignedByte();
                                byte[] arr_b = new byte[16];
                                e0.readBytes(arr_b, 0, 16);
                                if(!z1 || v15 != 0) {
                                    arr_b2 = null;
                                }
                                else {
                                    int v16 = e0.readUnsignedByte();
                                    byte[] arr_b1 = new byte[v16];
                                    e0.readBytes(arr_b1, 0, v16);
                                    arr_b2 = arr_b1;
                                }
                                integer1 = integer0;
                                object1 = new y(z1, ((String)object0), v15, arr_b, v13, v12, arr_b2);
                                break;
                            }
                            else {
                                v9 += v10;
                                continue;
                            }
                        }
                        integer1 = integer0;
                        object1 = null;
                        break;
                    }
                    if(object1 != null) {
                        z = true;
                    }
                    a.checkArgument(z, "tenc atom is mandatory");
                    pair0 = Pair.create(integer1, object1);
                }
                else {
                    pair0 = null;
                }
                if(pair0 != null) {
                    return pair0;
                }
            }
            v2 += v3;
        }
        return null;
    }

    public static Metadata parseMdtaFromMeta(D3.a a0) {
        b b0 = a0.getLeafAtomOfType(0x68646C72);
        b b1 = a0.getLeafAtomOfType(1801812339);
        b b2 = a0.getLeafAtomOfType(0x696C7374);
        if(b0 != null && b1 != null && b2 != null) {
            b0.data.setPosition(16);
            if(b0.data.readInt() == 0x6D647461) {
                E e0 = b1.data;
                e0.setPosition(12);
                int v = e0.readInt();
                String[] arr_s = new String[v];
                for(int v1 = 0; v1 < v; ++v1) {
                    int v2 = e0.readInt();
                    e0.skipBytes(4);
                    arr_s[v1] = e0.readString(v2 - 8);
                }
                E e1 = b2.data;
                e1.setPosition(8);
                ArrayList arrayList0 = new ArrayList();
                while(e1.bytesLeft() > 8) {
                    int v3 = e1.getPosition();
                    int v4 = e1.readInt();
                    int v5 = e1.readInt() - 1;
                    if(v5 < 0 || v5 >= v) {
                        d.g(v5, "Skipped metadata with unknown key index: ", "AtomParsers");
                    }
                    else {
                        MdtaMetadataEntry mdtaMetadataEntry0 = r.parseMdtaMetadataEntryFromIlst(e1, v3 + v4, arr_s[v5]);
                        if(mdtaMetadataEntry0 != null) {
                            arrayList0.add(mdtaMetadataEntry0);
                        }
                    }
                    e1.setPosition(v3 + v4);
                }
                return arrayList0.isEmpty() ? null : new Metadata(arrayList0);
            }
        }
        return null;
    }

    public static A parseStbl(x x0, D3.a a0, w w0) {
        int[] arr_v21;
        long[] arr_v20;
        int v52;
        int v51;
        int v50;
        int v48;
        int v39;
        long v32;
        int[] arr_v7;
        int v31;
        int[] arr_v6;
        long[] arr_v5;
        long[] arr_v4;
        int v30;
        int v29;
        boolean z3;
        int v23;
        int v22;
        int v27;
        int v26;
        int v21;
        int v7;
        boolean z1;
        int v6;
        int v4;
        boolean z;
        g g0;
        b b0 = a0.getLeafAtomOfType(1937011578);
        if(b0 == null) {
            b b1 = a0.getLeafAtomOfType(1937013298);
            if(b1 == null) {
                throw new ParserException("Track has no sample table size information");
            }
            g0 = new h(b1);
        }
        else {
            g0 = new g(b0);
        }
        int v = g0.getSampleCount();
        if(v == 0) {
            return new A(x0, new long[0], new int[0], 0, new long[0], new int[0], 0x8000000000000001L);
        }
        b b2 = a0.getLeafAtomOfType(1937007471);
        if(b2 == null) {
            b2 = a0.getLeafAtomOfType(0x636F3634);
            z = true;
        }
        else {
            z = false;
        }
        E e0 = a0.getLeafAtomOfType(1937011555).data;
        E e1 = a0.getLeafAtomOfType(1937011827).data;
        b b3 = a0.getLeafAtomOfType(1937011571);
        E e2 = null;
        E e3 = b3 == null ? null : b3.data;
        b b4 = a0.getLeafAtomOfType(0x63747473);
        E e4 = b4 == null ? null : b4.data;
        D3.d d0 = new D3.d(e0, b2.data, z);
        e1.setPosition(12);
        int v1 = e1.readUnsignedIntToInt();
        int v2 = e1.readUnsignedIntToInt();
        int v3 = e1.readUnsignedIntToInt();
        if(e4 == null) {
            v4 = 0;
        }
        else {
            e4.setPosition(12);
            v4 = e4.readUnsignedIntToInt();
        }
        int v5 = -1;
        if(e3 == null) {
            v6 = 0;
        }
        else {
            e3.setPosition(12);
            v6 = e3.readUnsignedIntToInt();
            if(v6 > 0) {
                v5 = e3.readUnsignedIntToInt() - 1;
                e2 = e3;
            }
        }
        if(!g0.isFixedSampleSize() || !"audio/raw".equals(x0.format.sampleMimeType) || v1 - 1 != 0 || v4 != 0 || v6 != 0) {
            v7 = v1 - 1;
            z1 = false;
        }
        else {
            z1 = true;
            v7 = 0;
        }
        if(z1) {
            long[] arr_v8 = new long[d0.length];
            int[] arr_v9 = new int[d0.length];
            while(d0.moveNext()) {
                int v33 = d0.index;
                arr_v8[v33] = d0.offset;
                arr_v9[v33] = d0.numSamples;
            }
            l l0 = m.rechunk(Y.getPcmFrameSize(x0.format.pcmEncoding, x0.format.channelCount), arr_v8, arr_v9, ((long)v3));
            v32 = l0.duration;
            v30 = v;
            arr_v6 = l0.flags;
            arr_v5 = l0.timestamps;
            v31 = l0.maximumSize;
            arr_v7 = l0.sizes;
            arr_v4 = l0.offsets;
        }
        else {
            long[] arr_v = new long[v];
            int[] arr_v1 = new int[v];
            long[] arr_v2 = new long[v];
            int[] arr_v3 = new int[v];
            int v8 = v5;
            int v9 = 0;
            int v10 = 0;
            int v11 = 0;
            int v12 = 0;
            int v13 = 0;
            long v14 = 0L;
            long v15 = 0L;
            int v16 = v4;
            int v17 = v3;
            int v18 = v2;
            while(true) {
                if(v9 >= v) {
                    goto label_121;
                }
                long v19 = v15;
                int v20 = v12;
                boolean z2 = true;
                while(v20 == 0) {
                    z2 = d0.moveNext();
                    if(!z2) {
                        break;
                    }
                    v20 = d0.numSamples;
                    v19 = d0.offset;
                }
                v21 = v18;
                if(z2) {
                    if(e4 != null) {
                        while(v13 == 0 && v16 > 0) {
                            v13 = e4.readUnsignedIntToInt();
                            v11 = e4.readInt();
                            --v16;
                        }
                        --v13;
                    }
                    arr_v[v9] = v19;
                    int v24 = g0.readNextSampleSize();
                    arr_v1[v9] = v24;
                    if(v24 > v10) {
                        v10 = v24;
                    }
                    arr_v2[v9] = v14 + ((long)v11);
                    arr_v3[v9] = e2 == null ? 1 : 0;
                    if(v9 == v8) {
                        arr_v3[v9] = 1;
                        --v6;
                        if(v6 > 0) {
                            v8 = e2.readUnsignedIntToInt() - 1;
                        }
                    }
                    v14 += (long)v17;
                    int v25 = v21 - 1;
                    if(v25 != 0 || v7 <= 0) {
                        v26 = v17;
                        v27 = v7;
                    }
                    else {
                        v25 = e1.readUnsignedIntToInt();
                        v26 = e1.readInt();
                        v27 = v7 - 1;
                    }
                    long v28 = v19 + ((long)arr_v1[v9]);
                    v12 = v20 - 1;
                    ++v9;
                    v15 = v28;
                    v17 = v26;
                    v18 = v25;
                    v7 = v27;
                    continue;
                label_121:
                    v21 = v18;
                    v22 = v11;
                    v23 = v12;
                }
                else {
                    v.w("AtomParsers", "Unexpected end of chunk data");
                    arr_v = Arrays.copyOf(arr_v, v9);
                    arr_v1 = Arrays.copyOf(arr_v1, v9);
                    arr_v2 = Arrays.copyOf(arr_v2, v9);
                    arr_v3 = Arrays.copyOf(arr_v3, v9);
                    v = v9;
                    v22 = v11;
                    v23 = v20;
                }
                break;
            }
            while(true) {
                z3 = true;
                if(v16 <= 0) {
                    break;
                }
                if(e4.readUnsignedIntToInt() != 0) {
                    z3 = false;
                    break;
                }
                e4.readInt();
                --v16;
            }
            if(v6 != 0 || v21 != 0 || v23 != 0 || v7 != 0) {
                v29 = v13;
            label_139:
                StringBuilder stringBuilder0 = new StringBuilder("Inconsistent stbl box for track ");
                e.D(stringBuilder0, x0.id, ": remainingSynchronizationSamples ", v6, ", remainingSamplesAtTimestampDelta ");
                e.D(stringBuilder0, v21, ", remainingSamplesInChunk ", v23, ", remainingTimestampDeltaChanges ");
                stringBuilder0.append(v7);
                stringBuilder0.append(", remainingSamplesAtTimestampOffset ");
                stringBuilder0.append(v29);
                stringBuilder0.append((z3 ? "" : ", ctts invalid"));
                v.w("AtomParsers", stringBuilder0.toString());
            }
            else {
                v29 = v13;
                if(v29 != 0 || !z3) {
                    goto label_139;
                }
            }
            v30 = v;
            arr_v4 = arr_v;
            arr_v5 = arr_v2;
            arr_v6 = arr_v3;
            v31 = v10;
            arr_v7 = arr_v1;
            v32 = v14 + ((long)v22);
        }
        long v34 = Y.scaleLargeTimestamp(v32, 1000000L, x0.timescale);
        long[] arr_v10 = x0.editListDurations;
        if(arr_v10 == null) {
            Y.scaleLargeTimestampsInPlace(arr_v5, 1000000L, x0.timescale);
            return new A(x0, arr_v4, arr_v7, v31, arr_v5, arr_v6, v34);
        }
        if(arr_v10.length != 1 || x0.type != 1 || arr_v5.length < 2) {
            v39 = v30;
        }
        else {
            long v35 = x0.editListMediaTimes[0];
            long v36 = Y.scaleLargeTimestamp(arr_v10[0], x0.timescale, x0.movieTimescale) + v35;
            long v37 = arr_v5[0];
            if(v37 > v35 || v35 >= arr_v5[Y.constrainValue(4, 0, arr_v5.length - 1)] || arr_v5[Y.constrainValue(arr_v5.length - 4, 0, arr_v5.length - 1)] >= v36 || v36 > v32) {
                v39 = v30;
            }
            else {
                long v38 = Y.scaleLargeTimestamp(v35 - v37, x0.format.sampleRate, x0.timescale);
                v39 = v30;
                long v40 = Y.scaleLargeTimestamp(v32 - v36, x0.format.sampleRate, x0.timescale);
                if((v38 != 0L || v40 != 0L) && v38 <= 0x7FFFFFFFL && v40 <= 0x7FFFFFFFL) {
                    w0.encoderDelay = (int)v38;
                    w0.encoderPadding = (int)v40;
                    Y.scaleLargeTimestampsInPlace(arr_v5, 1000000L, x0.timescale);
                    return new A(x0, arr_v4, arr_v7, v31, arr_v5, arr_v6, Y.scaleLargeTimestamp(x0.editListDurations[0], 1000000L, x0.movieTimescale));
                }
            }
        }
        long[] arr_v11 = x0.editListDurations;
        if(arr_v11.length == 1 && arr_v11[0] == 0L) {
            long v41 = x0.editListMediaTimes[0];
            for(int v42 = 0; v42 < arr_v5.length; ++v42) {
                arr_v5[v42] = Y.scaleLargeTimestamp(arr_v5[v42] - v41, 1000000L, x0.timescale);
            }
            return new A(x0, arr_v4, arr_v7, v31, arr_v5, arr_v6, Y.scaleLargeTimestamp(v32 - v41, 1000000L, x0.timescale));
        }
        boolean z4 = x0.type == 1;
        int[] arr_v12 = new int[arr_v11.length];
        int[] arr_v13 = new int[arr_v11.length];
        int v43 = 0;
        int v44 = 0;
        int v45 = 0;
        int v46 = 0;
        while(true) {
            long[] arr_v14 = x0.editListDurations;
            if(v45 >= arr_v14.length) {
                break;
            }
            long v47 = x0.editListMediaTimes[v45];
            if(v47 == -1L) {
                v48 = v39;
                v52 = v43;
            }
            else {
                v48 = v39;
                long v49 = Y.scaleLargeTimestamp(arr_v14[v45], x0.timescale, x0.movieTimescale);
                arr_v12[v45] = Y.binarySearchFloor(arr_v5, v47, true, true);
                arr_v13[v45] = Y.binarySearchCeil(arr_v5, v47 + v49, z4, false);
                while(true) {
                    v50 = arr_v12[v45];
                    v51 = arr_v13[v45];
                    if(v50 >= v51 || (arr_v6[v50] & 1) != 0) {
                        break;
                    }
                    arr_v12[v45] = v50 + 1;
                }
                v44 = v51 - v50 + v44;
                v52 = v43 | (v46 == v50 ? 0 : 1);
                v46 = v51;
            }
            ++v45;
            v43 = v52;
            v39 = v48;
        }
        int[] arr_v15 = arr_v7;
        int v53 = v31;
        int v54 = 0;
        int v55 = v43 | (v44 == v39 ? 0 : 1);
        long[] arr_v16 = v55 == 0 ? arr_v4 : new long[v44];
        int[] arr_v17 = v55 == 0 ? arr_v15 : new int[v44];
        if(v55 != 0) {
            v53 = 0;
        }
        int[] arr_v18 = v55 == 0 ? arr_v6 : new int[v44];
        long[] arr_v19 = new long[v44];
        int v56 = 0;
        long v57 = 0L;
        while(v54 < x0.editListDurations.length) {
            long v58 = x0.editListMediaTimes[v54];
            int v59 = arr_v12[v54];
            int v60 = arr_v13[v54];
            if(v55 == 0) {
                arr_v20 = arr_v4;
                arr_v21 = arr_v15;
            }
            else {
                int v61 = v60 - v59;
                System.arraycopy(arr_v4, v59, arr_v16, v56, v61);
                arr_v20 = arr_v4;
                arr_v21 = arr_v15;
                System.arraycopy(arr_v21, v59, arr_v17, v56, v61);
                System.arraycopy(arr_v6, v59, arr_v18, v56, v61);
            }
            int v62 = v53;
            while(v59 < v60) {
                arr_v19[v56] = Y.scaleLargeTimestamp(v57, 1000000L, x0.movieTimescale) + Y.scaleLargeTimestamp(Math.max(0L, arr_v5[v59] - v58), 1000000L, x0.timescale);
                if(v55 != 0 && arr_v17[v56] > v62) {
                    v62 = arr_v21[v59];
                }
                ++v56;
                ++v59;
            }
            v57 += x0.editListDurations[v54];
            ++v54;
            v53 = v62;
            arr_v15 = arr_v21;
            arr_v4 = arr_v20;
        }
        return new A(x0, arr_v16, arr_v17, v53, arr_v19, arr_v18, Y.scaleLargeTimestamp(v57, 1000000L, x0.movieTimescale));
    }

    public static x parseTrak(D3.a a0, b b0, long v, DrmInitData drmInitData0, boolean z, boolean z1) {
        Pair pair8;
        int v43;
        i i3;
        int v44;
        String s3;
        int v39;
        DrmInitData drmInitData4;
        int v38;
        DrmInitData drmInitData3;
        i i2;
        int v34;
        int v33;
        int v31;
        int v29;
        int v28;
        i i1;
        Pair pair1;
        DrmInitData drmInitData2;
        String s2;
        String s1;
        List list0;
        long v27;
        int v53;
        byte[] arr_b6;
        String s8;
        DrmInitData drmInitData6;
        DrmInitData drmInitData5;
        int v14;
        long v9;
        long v7;
        int v1;
        DrmInitData drmInitData1 = drmInitData0;
        D3.a a1 = a0.getContainerAtomOfType(0x6D646961);
        b b1 = a1.getLeafAtomOfType(0x68646C72);
        b1.data.setPosition(16);
        switch(b1.data.readInt()) {
            case 0x6D657461: {
                v1 = 4;
                break;
            }
            case 0x736F756E: {
                v1 = 1;
                break;
            }
            case 0x636C6370: 
            case 0x7362746C: 
            case 1937072756: 
            case 1952807028: {
                v1 = 3;
                break;
            }
            case 0x76696465: {
                v1 = 2;
                break;
            }
            default: {
                v1 = -1;
            }
        }
        if(v1 == -1) {
            return null;
        }
        E e0 = a0.getLeafAtomOfType(0x746B6864).data;
        e0.setPosition(8);
        int v2 = c.parseFullAtomVersion(e0.readInt());
        e0.skipBytes((v2 == 0 ? 8 : 16));
        int v3 = e0.readInt();
        e0.skipBytes(4);
        int v4 = e0.getPosition();
        int v5 = v2 == 0 ? 4 : 8;
        int v6 = 0;
        while(true) {
            v7 = 0x8000000000000001L;
            if(v6 >= v5) {
                break;
            }
            if(e0.data[v4 + v6] != -1) {
                long v8 = v2 == 0 ? e0.readUnsignedInt() : e0.readUnsignedLongToLong();
                if(v8 == 0L) {
                    goto label_35;
                }
                v9 = v8;
                goto label_36;
            }
            ++v6;
        }
        e0.skipBytes(v5);
    label_35:
        v9 = 0x8000000000000001L;
    label_36:
        e0.skipBytes(16);
        int v10 = e0.readInt();
        int v11 = e0.readInt();
        e0.skipBytes(4);
        int v12 = e0.readInt();
        int v13 = e0.readInt();
        if(v10 == 0 && v11 == 0x10000 && v12 == 0xFFFF0000 && v13 == 0) {
            v14 = 90;
        }
        else if(v10 != 0 || v11 != 0xFFFF0000 || v12 != 0x10000 || v13 != 0) {
            v14 = v10 != 0xFFFF0000 || v11 != 0 || v12 != 0 || v13 != 0xFFFF0000 ? 0 : 180;
        }
        else {
            v14 = 270;
        }
        i i0 = new i(v3, v9, v14);
        long v15 = v == 0x8000000000000001L ? i0.b : v;
        b0.data.setPosition(8);
        int v16 = c.parseFullAtomVersion(b0.data.readInt()) == 0 ? 8 : 16;
        b0.data.skipBytes(v16);
        long v17 = b0.data.readUnsignedInt();
        if(v15 != 0x8000000000000001L) {
            v7 = Y.scaleLargeTimestamp(v15, 1000000L, v17);
        }
        D3.a a2 = a1.getContainerAtomOfType(1835626086).getContainerAtomOfType(1937007212);
        E e1 = a1.getLeafAtomOfType(0x6D646864).data;
        e1.setPosition(8);
        int v18 = c.parseFullAtomVersion(e1.readInt());
        e1.skipBytes((v18 == 0 ? 8 : 16));
        long v19 = e1.readUnsignedInt();
        e1.skipBytes((v18 == 0 ? 4 : 8));
        int v20 = e1.readUnsignedShort();
        Pair pair0 = Pair.create(v19, "" + ((char)((v20 >> 10 & 0x1F) + 0x60)) + ((char)((v20 >> 5 & 0x1F) + 0x60)) + ((char)((v20 & 0x1F) + 0x60)));
        E e2 = a2.getLeafAtomOfType(1937011556).data;
        String s = (String)pair0.second;
        e2.setPosition(12);
        int v21 = e2.readInt();
        f f0 = new f(v21);
        int v22 = 0;
        while(v22 < v21) {
            int v23 = e2.getPosition();
            int v24 = e2.readInt();
            a.checkArgument(v24 > 0, "childAtomSize should be positive");
            int v25 = e2.readInt();
            int v26 = i0.a;
        alab1:
            switch(v25) {
                case 0x61763031: 
                case 0x61766331: 
                case 0x61766333: 
                case 0x64766131: 
                case 0x64766176: 
                case 0x64766831: 
                case 0x64766865: 
                case 1701733238: 
                case 0x68657631: 
                case 1752589105: 
                case 1836070006: 
                case 1932670515: 
                case 0x76703038: 
                case 0x76703039: {
                    pair1 = pair0;
                    v28 = v1;
                    v29 = v22;
                    e2.setPosition(v23 + 16);
                    e2.skipBytes(16);
                    int v46 = e2.readUnsignedShort();
                    int v47 = e2.readUnsignedShort();
                    e2.skipBytes(50);
                    int v48 = e2.getPosition();
                    if(v25 == 1701733238) {
                        Pair pair6 = j.c(e2, v23, v24);
                        if(pair6 == null) {
                            drmInitData2 = drmInitData0;
                            drmInitData5 = drmInitData2;
                        }
                        else {
                            v25 = (int)(((Integer)pair6.first));
                            drmInitData2 = drmInitData0;
                            drmInitData5 = drmInitData2 == null ? null : drmInitData2.copyWithSchemeType(((y)pair6.second).schemeType);
                            f0.trackEncryptionBoxes[v29] = (y)pair6.second;
                        }
                        e2.setPosition(v48);
                        drmInitData6 = drmInitData5;
                    }
                    else {
                        drmInitData2 = drmInitData0;
                        drmInitData6 = drmInitData2;
                    }
                    int v49 = -1;
                    float f2 = 1.0f;
                    String s6 = null;
                    String s7 = null;
                    List list1 = null;
                    byte[] arr_b5 = null;
                    while(v48 - v23 < v24) {
                        e2.setPosition(v48);
                        int v50 = e2.getPosition();
                        int v51 = e2.readInt();
                        if(v51 == 0 && e2.getPosition() - v23 == v24) {
                            break;
                        }
                        a.checkArgument(v51 > 0, "childAtomSize should be positive");
                        int v52 = e2.readInt();
                        switch(v52) {
                            case 0x61763143: {
                                a.checkState(s6 == null);
                                s8 = "video/av01";
                                s6 = s8;
                                v48 += v51;
                                continue;
                            }
                            case 1681012275: {
                                a.checkState(s6 == null);
                                s8 = "video/3gpp";
                                s6 = s8;
                                v48 += v51;
                                continue;
                            }
                            case 1685480259: 
                            case 0x64767643: {
                                v53 = v25;
                                k4.c c0 = k4.c.parse(e2);
                                if(c0 != null) {
                                    s6 = "video/dolby-vision";
                                    s7 = c0.codecs;
                                }
                                v48 += v51;
                                v25 = v53;
                                continue;
                            }
                            case 1702061171: {
                                a.checkState(s6 == null);
                                Pair pair7 = j.a(v50, e2);
                                String s9 = (String)pair7.first;
                                list1 = Collections.singletonList(pair7.second);
                                v53 = v25;
                                s6 = s9;
                                v48 += v51;
                                v25 = v53;
                                continue;
                            }
                            case 0x68766343: {
                                a.checkState(s6 == null);
                                e2.setPosition(v50 + 8);
                                k4.e e3 = k4.e.parse(e2);
                                f0.nalUnitLengthFieldLength = e3.nalUnitLengthFieldLength;
                                s6 = "video/hevc";
                                list1 = e3.initializationData;
                                v48 += v51;
                                continue;
                            }
                            case 0x70617370: {
                                e2.setPosition(v50 + 8);
                                f2 = ((float)e2.readUnsignedIntToInt()) / ((float)e2.readUnsignedIntToInt());
                                v53 = v25;
                                v48 += v51;
                                v25 = v53;
                                continue;
                            }
                            case 0x73763364: {
                                int v55 = v50 + 8;
                                while(true) {
                                    if(v55 - v50 < v51) {
                                        e2.setPosition(v55);
                                        int v56 = e2.readInt();
                                        v53 = v25;
                                        if(e2.readInt() == 0x70726F6A) {
                                            arr_b6 = Arrays.copyOfRange(e2.data, v55, v56 + v55);
                                            break;
                                        }
                                        else {
                                            v55 += v56;
                                            v25 = v53;
                                            continue;
                                        }
                                    }
                                    v53 = v25;
                                    arr_b6 = null;
                                    break;
                                }
                                arr_b5 = arr_b6;
                                v48 += v51;
                                v25 = v53;
                                continue;
                            }
                            case 0x76706343: {
                                break;
                            }
                            default: {
                                v53 = v25;
                                if(v52 == 0x73743364) {
                                    int v54 = e2.readUnsignedByte();
                                    e2.skipBytes(3);
                                    if(v54 == 0) {
                                        switch(e2.readUnsignedByte()) {
                                            case 0: {
                                                v49 = 0;
                                                break;
                                            }
                                            case 1: {
                                                v49 = 1;
                                                break;
                                            }
                                            case 2: {
                                                v49 = 2;
                                                break;
                                            }
                                            case 3: {
                                                v49 = 3;
                                            }
                                        }
                                    }
                                }
                                v48 += v51;
                                v25 = v53;
                                continue;
                            }
                        }
                        a.checkState(s6 == null);
                        s6 = v25 == 0x76703038 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                        v48 += v51;
                    }
                    if(s6 == null) {
                        i1 = i0;
                    }
                    else {
                        i1 = i0;
                        f0.format = Format.createVideoSampleFormat(Integer.toString(v26), s6, s7, -1, -1, v46, v47, -1.0f, list1, i1.c, f2, arr_b5, v49, null, drmInitData6);
                    }
                    break;
                }
                default: {
                    if(v25 != 1701733217 && v25 != 0x6D703461) {
                        switch(v25) {
                            case 0x2E6D7033: 
                            case 0x4F707573: 
                            case 0x61632D33: 
                            case 0x61632D34: 
                            case 0x616C6163: 
                            case 0x616C6177: 
                            case 0x64747363: 
                            case 0x64747365: 
                            case 1685353320: 
                            case 0x6474736C: 
                            case 1700998451: 
                            case 0x664C6143: 
                            case 0x6C70636D: 
                            case 1935764850: 
                            case 0x73617762: 
                            case 0x736F7774: 
                            case 0x74776F73: 
                            case 1970037111: {
                                break;
                            }
                            default: {
                                if(v25 != 1414810956 && v25 != 1954034535 && v25 != 2004251764) {
                                    switch(v25) {
                                        case 0x63616D6D: {
                                            f0.format = Format.createSampleFormat(Integer.toString(v26), "application/x-camera-motion", null, -1, null);
                                            break;
                                        }
                                        case 0x63363038: 
                                        case 1937010800: {
                                            goto label_86;
                                        }
                                    }
                                }
                                else {
                                label_86:
                                    e2.setPosition(v23 + 16);
                                    switch(v25) {
                                        case 1414810956: {
                                            v27 = 0x7FFFFFFFFFFFFFFFL;
                                            list0 = null;
                                            s1 = "application/ttml+xml";
                                            break;
                                        }
                                        case 0x63363038: {
                                            f0.requiredSampleTransformation = 1;
                                            s2 = "application/x-mp4-cea-608";
                                            v27 = 0x7FFFFFFFFFFFFFFFL;
                                            list0 = null;
                                            s1 = s2;
                                            break;
                                        }
                                        case 1937010800: {
                                            s1 = "application/ttml+xml";
                                            v27 = 0L;
                                            list0 = null;
                                            break;
                                        }
                                        case 1954034535: {
                                            byte[] arr_b = new byte[v24 - 16];
                                            e2.readBytes(arr_b, 0, v24 - 16);
                                            list0 = Collections.singletonList(arr_b);
                                            v27 = 0x7FFFFFFFFFFFFFFFL;
                                            s1 = "application/x-quicktime-tx3g";
                                            break;
                                        }
                                        case 2004251764: {
                                            s2 = "application/x-mp4-vtt";
                                            v27 = 0x7FFFFFFFFFFFFFFFL;
                                            list0 = null;
                                            s1 = s2;
                                            break;
                                        }
                                        default: {
                                            throw new IllegalStateException();
                                        }
                                    }
                                    f0.format = Format.createTextSampleFormat(Integer.toString(v26), s1, null, -1, 0, s, -1, null, v27, list0);
                                }
                                drmInitData2 = drmInitData1;
                                pair1 = pair0;
                                i1 = i0;
                                v28 = v1;
                                v29 = v22;
                                break alab1;
                            }
                        }
                    }
                    e2.setPosition(v23 + 16);
                    if(z1) {
                        int v30 = e2.readUnsignedShort();
                        e2.skipBytes(6);
                        v31 = v30;
                    }
                    else {
                        e2.skipBytes(8);
                        v31 = 0;
                    }
                    switch(v31) {
                        case 0: 
                        case 1: {
                            int v32 = e2.readUnsignedShort();
                            e2.skipBytes(6);
                            v33 = e2.readUnsignedFixedPoint1616();
                            if(v31 == 1) {
                                e2.skipBytes(16);
                            }
                            v34 = v32;
                            break;
                        }
                        case 2: {
                            e2.skipBytes(16);
                            double f1 = e2.readDouble();
                            v34 = e2.readUnsignedIntToInt();
                            v33 = (int)Math.round(f1);
                            e2.skipBytes(20);
                            break;
                        }
                        default: {
                            pair1 = pair0;
                            i2 = i0;
                            v28 = v1;
                            v29 = v22;
                            goto label_290;
                        }
                    }
                    int v35 = e2.getPosition();
                    int v36 = v34;
                    if(v25 == 1701733217) {
                        Pair pair2 = j.c(e2, v23, v24);
                        if(pair2 == null) {
                            drmInitData3 = drmInitData1;
                        }
                        else {
                            int v37 = (int)(((Integer)pair2.first));
                            drmInitData3 = drmInitData1 == null ? null : drmInitData1.copyWithSchemeType(((y)pair2.second).schemeType);
                            f0.trackEncryptionBoxes[v22] = (y)pair2.second;
                            v25 = v37;
                        }
                        e2.setPosition(v35);
                        v38 = v35;
                        drmInitData4 = drmInitData3;
                    }
                    else {
                        drmInitData4 = drmInitData1;
                        v38 = v35;
                    }
                    switch(v25) {
                        case 0x2E6D7033: {
                            s3 = "audio/mpeg";
                            v39 = -1;
                            break;
                        }
                        case 0x4F707573: {
                            s3 = "audio/opus";
                            v39 = -1;
                            break;
                        }
                        case 0x61632D33: {
                            s3 = "audio/ac3";
                            v39 = -1;
                            break;
                        }
                        case 0x61632D34: {
                            s3 = "audio/ac4";
                            v39 = -1;
                            break;
                        }
                        case 0x616C6163: {
                            s3 = "audio/alac";
                            v39 = -1;
                            break;
                        }
                        case 0x616C6177: {
                            s3 = "audio/g711-alaw";
                            v39 = -1;
                            break;
                        }
                        case 0x64747363: {
                            s3 = "audio/vnd.dts";
                            v39 = -1;
                            break;
                        }
                        case 0x64747365: {
                            s3 = "audio/vnd.dts.hd;profile=lbr";
                            v39 = -1;
                            break;
                        }
                        case 1685353320: 
                        case 0x6474736C: {
                            s3 = "audio/vnd.dts.hd";
                            v39 = -1;
                            break;
                        }
                        case 1700998451: {
                            s3 = "audio/eac3";
                            v39 = -1;
                            break;
                        }
                        case 0x664C6143: {
                            s3 = "audio/flac";
                            v39 = -1;
                            break;
                        }
                        case 1935764850: {
                            s3 = "audio/3gpp";
                            v39 = -1;
                            break;
                        }
                        case 0x73617762: {
                            s3 = "audio/amr-wb";
                            v39 = -1;
                            break;
                        }
                        case 0x6C70636D: 
                        case 0x736F7774: {
                            s3 = "audio/raw";
                            v39 = 2;
                            break;
                        }
                        case 0x74776F73: {
                            v39 = 0x10000000;
                            s3 = "audio/raw";
                            break;
                        }
                        case 1970037111: {
                            s3 = "audio/g711-mlaw";
                            v39 = -1;
                            break;
                        }
                        default: {
                            s3 = null;
                            v39 = -1;
                            break;
                        }
                    }
                    String s4 = s3;
                    v28 = v1;
                    int v40 = v38;
                    byte[] arr_b1 = null;
                    while(v40 - v23 < v24) {
                        e2.setPosition(v40);
                        int v41 = e2.readInt();
                        a.checkArgument(v41 > 0, "childAtomSize should be positive");
                        int v42 = e2.readInt();
                        if(v42 == 1702061171) {
                            i3 = i0;
                            v43 = v22;
                        label_259:
                            if(v42 == 1702061171) {
                                v44 = v40;
                            }
                            else {
                                v44 = e2.getPosition();
                                while(true) {
                                    if(v44 - v40 < v41) {
                                        e2.setPosition(v44);
                                        int v45 = e2.readInt();
                                        a.checkArgument(v45 > 0, "childAtomSize should be positive");
                                        if(e2.readInt() == 1702061171) {
                                            break;
                                        }
                                        else {
                                            v44 += v45;
                                            continue;
                                        }
                                    }
                                    v44 = -1;
                                    break;
                                }
                            }
                            if(v44 != -1) {
                                Pair pair4 = j.a(v44, e2);
                                String s5 = (String)pair4.first;
                                arr_b1 = (byte[])pair4.second;
                                if("audio/mp4a-latm".equals(s5)) {
                                    Pair pair5 = j4.e.parseAacAudioSpecificConfig(arr_b1);
                                    v33 = (int)(((Integer)pair5.first));
                                    v36 = (int)(((Integer)pair5.second));
                                }
                                s4 = s5;
                            }
                        }
                        else {
                            if(z1) {
                                switch(v42) {
                                    case 0x644F7073: {
                                        goto label_249;
                                    }
                                    case 1684103987: {
                                        e2.setPosition(v40 + 8);
                                        f0.format = t3.b.parseAc3AnnexFFormat(e2, Integer.toString(v26), s, drmInitData4);
                                        i3 = i0;
                                        v43 = v22;
                                        goto label_281;
                                    }
                                    case 1684103988: {
                                        goto label_242;
                                    }
                                    case 1684305011: {
                                        f0.format = Format.createAudioSampleFormat(Integer.toString(v26), s4, null, -1, -1, v36, v33, null, drmInitData4, 0, s);
                                        i3 = i0;
                                        v43 = v22;
                                        goto label_281;
                                    }
                                    case 0x64656333: {
                                        goto label_239;
                                    }
                                    case 2002876005: {
                                        i3 = i0;
                                        v43 = v22;
                                        goto label_259;
                                    }
                                }
                            }
                            else {
                                switch(v42) {
                                    case 0x644F7073: {
                                        goto label_249;
                                    }
                                    case 1684103987: {
                                        e2.setPosition(v40 + 8);
                                        f0.format = t3.b.parseAc3AnnexFFormat(e2, Integer.toString(v26), s, drmInitData4);
                                        i3 = i0;
                                        v43 = v22;
                                        goto label_281;
                                    }
                                    case 1684103988: {
                                        goto label_242;
                                    }
                                    case 1684305011: {
                                        f0.format = Format.createAudioSampleFormat(Integer.toString(v26), s4, null, -1, -1, v36, v33, null, drmInitData4, 0, s);
                                        i3 = i0;
                                        v43 = v22;
                                        goto label_281;
                                    }
                                    case 0x64656333: {
                                        goto label_239;
                                    }
                                }
                            }
                            i3 = i0;
                            v43 = v22;
                            if(v42 == 0x64664C61) {
                                byte[] arr_b2 = new byte[v41 - 8];
                                arr_b2[0] = 102;
                                arr_b2[1] = 76;
                                arr_b2[2] = 97;
                                arr_b2[3] = 67;
                                e2.setPosition(v40 + 12);
                                e2.readBytes(arr_b2, 4, v41 - 12);
                                arr_b1 = arr_b2;
                            }
                            else if(v42 == 0x616C6163) {
                                byte[] arr_b3 = new byte[v41 - 12];
                                e2.setPosition(v40 + 12);
                                e2.readBytes(arr_b3, 0, v41 - 12);
                                Pair pair3 = j4.e.parseAlacAudioSpecificConfig(arr_b3);
                                v33 = (int)(((Integer)pair3.first));
                                v36 = (int)(((Integer)pair3.second));
                                arr_b1 = arr_b3;
                                goto label_281;
                            label_239:
                                e2.setPosition(v40 + 8);
                                f0.format = t3.b.parseEAc3AnnexFFormat(e2, Integer.toString(v26), s, drmInitData4);
                                i3 = i0;
                                v43 = v22;
                                goto label_281;
                            label_242:
                                e2.setPosition(v40 + 8);
                                f0.format = t3.d.parseAc4AnnexEFormat(e2, Integer.toString(v26), s, drmInitData4);
                                i3 = i0;
                                v43 = v22;
                                goto label_281;
                            label_249:
                                i3 = i0;
                                byte[] arr_b4 = new byte[j.a.length + (v41 - 8)];
                                v43 = v22;
                                System.arraycopy(j.a, 0, arr_b4, 0, j.a.length);
                                e2.setPosition(v40 + 8);
                                e2.readBytes(arr_b4, j.a.length, v41 - 8);
                                arr_b1 = arr_b4;
                            }
                        }
                    label_281:
                        v40 += v41;
                        i0 = i3;
                        v22 = v43;
                    }
                    pair1 = pair0;
                    i2 = i0;
                    v29 = v22;
                    if(f0.format == null && s4 != null) {
                        f0.format = Format.createAudioSampleFormat(Integer.toString(v26), s4, null, -1, -1, v36, v33, v39, (arr_b1 == null ? null : Collections.singletonList(arr_b1)), drmInitData4, 0, s);
                    }
                label_290:
                    drmInitData2 = drmInitData0;
                    i1 = i2;
                }
            }
            e2.setPosition(v23 + v24);
            v22 = v29 + 1;
            i0 = i1;
            drmInitData1 = drmInitData2;
            v1 = v28;
            pair0 = pair1;
        }
        if(!z) {
            D3.a a3 = a0.getContainerAtomOfType(1701082227);
            if(a3 != null) {
                b b2 = a3.getLeafAtomOfType(1701606260);
                if(b2 != null) {
                    E e4 = b2.data;
                    e4.setPosition(8);
                    int v57 = c.parseFullAtomVersion(e4.readInt());
                    int v58 = e4.readUnsignedIntToInt();
                    long[] arr_v = new long[v58];
                    long[] arr_v1 = new long[v58];
                    for(int v59 = 0; v59 < v58; ++v59) {
                        arr_v[v59] = v57 == 1 ? e4.readUnsignedLongToLong() : e4.readUnsignedInt();
                        arr_v1[v59] = v57 == 1 ? e4.readLong() : ((long)e4.readInt());
                        if(e4.readShort() != 1) {
                            throw new IllegalArgumentException("Unsupported media rate.");
                        }
                        e4.skipBytes(2);
                    }
                    pair8 = Pair.create(arr_v, arr_v1);
                    return f0.format == null ? null : new x(i0.a, v1, ((long)(((Long)pair0.first))), v17, v7, f0.format, f0.requiredSampleTransformation, f0.trackEncryptionBoxes, f0.nalUnitLengthFieldLength, ((long[])pair8.first), ((long[])pair8.second));
                }
            }
            pair8 = Pair.create(null, null);
            return f0.format == null ? null : new x(i0.a, v1, ((long)(((Long)pair0.first))), v17, v7, f0.format, f0.requiredSampleTransformation, f0.trackEncryptionBoxes, f0.nalUnitLengthFieldLength, ((long[])pair8.first), ((long[])pair8.second));
        }
        return f0.format == null ? null : new x(i0.a, v1, ((long)(((Long)pair0.first))), v17, v7, f0.format, f0.requiredSampleTransformation, f0.trackEncryptionBoxes, f0.nalUnitLengthFieldLength, null, null);
    }

    public static Metadata parseUdta(b b0, boolean z) {
        if(z) {
            return null;
        }
        E e0 = b0.data;
        e0.setPosition(8);
        while(e0.bytesLeft() >= 8) {
            int v = e0.getPosition();
            int v1 = e0.readInt();
            if(e0.readInt() == 0x6D657461) {
                e0.setPosition(v);
                e0.skipBytes(12);
                while(e0.getPosition() < v + v1) {
                    int v2 = e0.getPosition();
                    int v3 = e0.readInt();
                    if(e0.readInt() == 0x696C7374) {
                        e0.setPosition(v2);
                        e0.skipBytes(8);
                        ArrayList arrayList0 = new ArrayList();
                        while(e0.getPosition() < v2 + v3) {
                            Entry metadata$Entry0 = r.parseIlstElement(e0);
                            if(metadata$Entry0 != null) {
                                arrayList0.add(metadata$Entry0);
                            }
                        }
                        return arrayList0.isEmpty() ? null : new Metadata(arrayList0);
                    }
                    e0.setPosition(v2 + v3);
                }
                return null;
            }
            e0.setPosition(v + v1);
        }
        return null;
    }
}

