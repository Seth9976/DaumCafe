package V3;

import D3.v;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData.SchemeData;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.VariantInfo;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import h4.J;
import j4.T;
import j4.Y;
import j4.a;
import j4.z;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import r3.k;

public final class m implements J {
    public static final Pattern A;
    public static final Pattern B;
    public static final Pattern C;
    public static final Pattern D;
    public static final Pattern E;
    public static final Pattern F;
    public static final Pattern G;
    public static final Pattern H;
    public static final Pattern I;
    public static final Pattern J;
    public static final Pattern K;
    public final h a;
    public static final Pattern b;
    public static final Pattern c;
    public static final Pattern d;
    public static final Pattern e;
    public static final Pattern f;
    public static final Pattern g;
    public static final Pattern h;
    public static final Pattern i;
    public static final Pattern j;
    public static final Pattern k;
    public static final Pattern l;
    public static final Pattern m;
    public static final Pattern n;
    public static final Pattern o;
    public static final Pattern p;
    public static final Pattern q;
    public static final Pattern r;
    public static final Pattern s;
    public static final Pattern t;
    public static final Pattern u;
    public static final Pattern v;
    public static final Pattern w;
    public static final Pattern x;
    public static final Pattern y;
    public static final Pattern z;

    static {
        m.b = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
        m.c = Pattern.compile("VIDEO=\"(.+?)\"");
        m.d = Pattern.compile("AUDIO=\"(.+?)\"");
        m.e = Pattern.compile("SUBTITLES=\"(.+?)\"");
        m.f = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");
        m.g = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
        m.h = Pattern.compile("CHANNELS=\"(.+?)\"");
        m.i = Pattern.compile("CODECS=\"(.+?)\"");
        m.j = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
        m.k = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
        m.l = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
        m.m = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
        m.n = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
        m.o = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
        m.p = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
        m.q = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
        m.r = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
        m.s = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
        m.t = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
        m.u = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
        m.v = Pattern.compile("KEYFORMAT=\"(.+?)\"");
        m.w = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
        m.x = Pattern.compile("URI=\"(.+?)\"");
        m.y = Pattern.compile("IV=([^,.*]+)");
        m.z = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
        m.A = Pattern.compile("LANGUAGE=\"(.+?)\"");
        m.B = Pattern.compile("NAME=\"(.+?)\"");
        m.C = Pattern.compile("GROUP-ID=\"(.+?)\"");
        m.D = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
        m.E = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
        m.F = m.a("AUTOSELECT");
        m.G = m.a("DEFAULT");
        m.H = m.a("FORCED");
        m.I = Pattern.compile("VALUE=\"(.+?)\"");
        m.J = Pattern.compile("IMPORT=\"(.+?)\"");
        m.K = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");
    }

    public m() {
        this(h.EMPTY);
    }

    public m(h h0) {
        super();
        this.a = h0;
    }

    public static Pattern a(String s) {
        return Pattern.compile((s + "=(NO|YES)"));
    }

    public static SchemeData b(String s, String s1, HashMap hashMap0) {
        String s2 = m.f(s, m.w, "1", hashMap0);
        Pattern pattern0 = m.x;
        if("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(s1)) {
            String s3 = m.g(s, pattern0, hashMap0);
            byte[] arr_b = Base64.decode(s3.substring(s3.indexOf(44)), 0);
            return new SchemeData(k.WIDEVINE_UUID, "video/mp4", arr_b);
        }
        if("com.widevine".equals(s1)) {
            byte[] arr_b1 = Y.getUtf8Bytes(s);
            return new SchemeData(k.WIDEVINE_UUID, "hls", arr_b1);
        }
        if("com.microsoft.playready".equals(s1) && "1".equals(s2)) {
            String s4 = m.g(s, pattern0, hashMap0);
            byte[] arr_b2 = Base64.decode(s4.substring(s4.indexOf(44)), 0);
            byte[] arr_b3 = v.buildPsshAtom(k.PLAYREADY_UUID, arr_b2);
            return new SchemeData(k.PLAYREADY_UUID, "video/mp4", arr_b3);
        }
        return null;
    }

    public static h c(l l0, String s) {
        ArrayList arrayList15;
        ArrayList arrayList14;
        int v17;
        int v16;
        String s27;
        float f1;
        g g5;
        String s19;
        String s18;
        g g1;
        Format format2;
        String s21;
        int v11;
        int v14;
        String s25;
        g g3;
        int v9;
        int v8;
        Format format1;
        HashSet hashSet1;
        ArrayList arrayList10;
        ArrayList arrayList9;
        int v4;
        int v3;
        Pattern pattern0;
        HashMap hashMap0 = new HashMap();
        HashMap hashMap1 = new HashMap();
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        boolean z = false;
        boolean z1 = false;
        while(true) {
            boolean z2 = l0.hasNext();
            float f = -1.0f;
            pattern0 = m.B;
            if(!z2) {
                break;
            }
            String s1 = l0.next();
            if(s1.startsWith("#EXT")) {
                arrayList7.add(s1);
            }
            if(s1.startsWith("#EXT-X-DEFINE")) {
                hashMap1.put(m.g(s1, pattern0, hashMap1), m.g(s1, m.I, hashMap1));
            }
            else if(s1.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                z = true;
                continue;
            }
            else if(s1.startsWith("#EXT-X-MEDIA")) {
                arrayList5.add(s1);
            }
            else if(s1.startsWith("#EXT-X-SESSION-KEY")) {
                SchemeData drmInitData$SchemeData0 = m.b(s1, m.f(s1, m.v, "identity", hashMap1), hashMap1);
                if(drmInitData$SchemeData0 != null) {
                    String s2 = m.g(s1, m.u, hashMap1);
                    arrayList6.add(new DrmInitData(("SAMPLE-AES-CENC".equals(s2) || "SAMPLE-AES-CTR".equals(s2) ? "cenc" : "cbcs"), new SchemeData[]{drmInitData$SchemeData0}));
                }
            }
            else if(s1.startsWith("#EXT-X-STREAM-INF")) {
                z1 |= s1.contains("CLOSED-CAPTIONS=NONE");
                Map map0 = Collections.emptyMap();
                int v = Integer.parseInt(m.g(s1, m.g, map0));
                Matcher matcher0 = m.b.matcher(s1);
                if(matcher0.find()) {
                    Integer.parseInt(matcher0.group(1));
                }
                String s3 = m.f(s1, m.i, null, hashMap1);
                String s4 = m.f(s1, m.j, null, hashMap1);
                if(s4 == null) {
                    v4 = -1;
                    v3 = -1;
                }
                else {
                    String[] arr_s = s4.split("x");
                    int v1 = Integer.parseInt(arr_s[0]);
                    int v2 = Integer.parseInt(arr_s[1]);
                    if(v1 <= 0 || v2 <= 0) {
                        v2 = -1;
                        v1 = -1;
                    }
                    v3 = v2;
                    v4 = v1;
                }
                String s5 = m.f(s1, m.k, null, hashMap1);
                if(s5 != null) {
                    f = Float.parseFloat(s5);
                }
                String s6 = m.f(s1, m.c, null, hashMap1);
                String s7 = m.f(s1, m.d, null, hashMap1);
                String s8 = m.f(s1, m.e, null, hashMap1);
                String s9 = m.f(s1, m.f, null, hashMap1);
                if(!l0.hasNext()) {
                    throw new ParserException("#EXT-X-STREAM-INF tag must be followed by another line");
                }
                Uri uri0 = T.resolveToUri(s, m.h(l0.next(), hashMap1));
                arrayList0.add(new g(uri0, Format.createVideoContainerFormat(Integer.toString(arrayList0.size()), null, "application/x-mpegURL", null, s3, null, v, v4, v3, f, null, 0, 0), s6, s7, s8, s9));
                ArrayList arrayList8 = (ArrayList)hashMap0.get(uri0);
                if(arrayList8 == null) {
                    arrayList8 = new ArrayList();
                    hashMap0.put(uri0, arrayList8);
                }
                arrayList9 = arrayList2;
                arrayList10 = arrayList3;
                arrayList8.add(new VariantInfo(((long)v), s6, s7, s8, s9));
                goto label_76;
            }
            arrayList9 = arrayList2;
            arrayList10 = arrayList3;
        label_76:
            arrayList2 = arrayList9;
            arrayList3 = arrayList10;
        }
        ArrayList arrayList11 = arrayList2;
        ArrayList arrayList12 = arrayList3;
        ArrayList arrayList13 = new ArrayList();
        HashSet hashSet0 = new HashSet();
        int v5 = 0;
        while(v5 < arrayList0.size()) {
            g g0 = (g)arrayList0.get(v5);
            if(hashSet0.add(g0.url)) {
                a.checkState(g0.format.metadata == null);
                hashSet1 = hashSet0;
                Metadata metadata0 = new Metadata(new Entry[]{new HlsTrackMetadataEntry(null, null, ((List)a.checkNotNull(hashMap0.get(g0.url))))});
                arrayList13.add(g0.copyWithFormat(g0.format.copyWithMetadata(metadata0)));
            }
            else {
                hashSet1 = hashSet0;
            }
            ++v5;
            hashSet0 = hashSet1;
        }
        List list0 = null;
        Format format0 = null;
        int v6 = 0;
        while(v6 < arrayList5.size()) {
            String s10 = (String)arrayList5.get(v6);
            String s11 = m.g(s10, m.C, hashMap1);
            String s12 = m.g(s10, pattern0, hashMap1);
            String s13 = m.f(s10, m.x, null, hashMap1);
            Uri uri1 = s13 == null ? null : T.resolveToUri(s, s13);
            String s14 = m.f(s10, m.A, null, hashMap1);
            boolean z3 = m.e(s10, m.G);
            if(m.e(s10, m.H)) {
                z3 |= 2;
            }
            int v7 = m.e(s10, m.F) ? z3 | 4 : z3;
            String s15 = m.f(s10, m.D, null, hashMap1);
            if(TextUtils.isEmpty(s15)) {
                format1 = format0;
                v8 = 0;
            }
            else {
                String[] arr_s1 = Y.split(s15, ",");
                if(Y.contains(arr_s1, "public.accessibility.describes-video")) {
                    v9 = 0x200;
                    format1 = format0;
                }
                else {
                    format1 = format0;
                    v9 = 0;
                }
                if(Y.contains(arr_s1, "public.accessibility.transcribes-spoken-dialog")) {
                    v9 |= 0x1000;
                }
                if(Y.contains(arr_s1, "public.accessibility.describes-music-and-sound")) {
                    v9 |= 0x400;
                }
                v8 = Y.contains(arr_s1, "public.easy-to-read") ? v9 | 0x2000 : v9;
            }
            String s16 = s11 + ":" + s12;
            Metadata metadata1 = new Metadata(new Entry[]{new HlsTrackMetadataEntry(s11, s12, Collections.emptyList())});
            switch(m.g(s10, m.z, hashMap1)) {
                case "AUDIO": {
                    int v12 = 0;
                    while(true) {
                        g3 = null;
                        if(v12 < arrayList0.size()) {
                            g g4 = (g)arrayList0.get(v12);
                            if(s11.equals(g4.audioGroupId)) {
                                g3 = g4;
                            }
                            else {
                                ++v12;
                                continue;
                            }
                        }
                        break;
                    }
                    String s22 = g3 == null ? null : Y.getCodecsOfType(g3.format.codecs, 1);
                    String s23 = s22 == null ? null : z.getMediaMimeType(s22);
                    String s24 = m.f(s10, m.h, null, hashMap1);
                    if(s24 == null) {
                        s25 = s23;
                        v14 = -1;
                    }
                    else {
                        int v13 = Integer.parseInt(Y.splitAtFirst(s24, "/")[0]);
                        if("audio/eac3".equals(s23) && s24.endsWith("/JOC")) {
                            s23 = "audio/eac3-joc";
                        }
                        s25 = s23;
                        v14 = v13;
                    }
                    format2 = Format.createAudioContainerFormat(s16, s12, "application/x-mpegURL", s25, s22, null, -1, v14, -1, null, v7, v8, s14);
                    if(uri1 == null) {
                        arrayList14 = arrayList11;
                        arrayList15 = arrayList12;
                        break;
                    }
                    else {
                        arrayList14 = arrayList11;
                        arrayList14.add(new f(uri1, format2.copyWithMetadata(metadata1), s11, s12));
                        arrayList15 = arrayList12;
                    }
                    format2 = format1;
                    break;
                }
                case "CLOSED-CAPTIONS": {
                    arrayList14 = arrayList11;
                    String s20 = m.g(s10, m.E, hashMap1);
                    if(s20.startsWith("CC")) {
                        v11 = Integer.parseInt(s20.substring(2));
                        s21 = "application/cea-608";
                    }
                    else {
                        v11 = Integer.parseInt(s20.substring(7));
                        s21 = "application/cea-708";
                    }
                    if(list0 == null) {
                        list0 = new ArrayList();
                    }
                    list0.add(Format.createTextContainerFormat(s16, s12, null, s21, null, -1, v7, v8, s14, v11));
                    format2 = format1;
                    arrayList15 = arrayList12;
                    break;
                }
                case "SUBTITLES": {
                    arrayList14 = arrayList11;
                    int v10 = 0;
                    while(true) {
                        g1 = null;
                        if(v10 < arrayList0.size()) {
                            g g2 = (g)arrayList0.get(v10);
                            if(s11.equals(g2.subtitleGroupId)) {
                                g1 = g2;
                            }
                            else {
                                ++v10;
                                continue;
                            }
                        }
                        break;
                    }
                    if(g1 == null) {
                        s18 = null;
                        s19 = null;
                    }
                    else {
                        String s17 = Y.getCodecsOfType(g1.format.codecs, 3);
                        s18 = z.getMediaMimeType(s17);
                        s19 = s17;
                    }
                    arrayList15 = arrayList12;
                    arrayList15.add(new f(uri1, Format.createTextContainerFormat(s16, s12, "application/x-mpegURL", (s18 == null ? "text/vtt" : s18), s19, -1, v7, v8, s14).copyWithMetadata(metadata1), s11, s12));
                    format2 = format1;
                    break;
                }
                case "VIDEO": {
                    int v15 = 0;
                    while(true) {
                        g5 = null;
                        if(v15 < arrayList0.size()) {
                            g g6 = (g)arrayList0.get(v15);
                            if(s11.equals(g6.videoGroupId)) {
                                g5 = g6;
                            }
                            else {
                                ++v15;
                                continue;
                            }
                        }
                        break;
                    }
                    if(g5 == null) {
                        f1 = -1.0f;
                        s27 = null;
                        v16 = -1;
                        v17 = -1;
                    }
                    else {
                        String s26 = Y.getCodecsOfType(g5.format.codecs, 2);
                        f1 = g5.format.frameRate;
                        s27 = s26;
                        v16 = g5.format.width;
                        v17 = g5.format.height;
                    }
                    Format format3 = Format.createVideoContainerFormat(s16, s12, "application/x-mpegURL", (s27 == null ? null : z.getMediaMimeType(s27)), s27, null, -1, v16, v17, f1, null, v7, v8).copyWithMetadata(metadata1);
                    if(uri1 != null) {
                        arrayList1.add(new f(uri1, format3, s11, s12));
                    }
                    arrayList14 = arrayList11;
                    arrayList15 = arrayList12;
                    format2 = format1;
                    break;
                }
                default: {
                    arrayList14 = arrayList11;
                    arrayList15 = arrayList12;
                    format2 = format1;
                    break;
                }
            }
            ++v6;
            arrayList12 = arrayList15;
            arrayList11 = arrayList14;
            format0 = format2;
        }
        if(z1) {
            list0 = Collections.emptyList();
        }
        return new h(s, arrayList7, arrayList13, arrayList1, arrayList11, arrayList12, arrayList4, format0, list0, z, hashMap1, arrayList6);
    }

    public static j d(h h0, l l0, String s) {
        long v18;
        DrmInitData drmInitData2;
        TreeMap treeMap2;
        String s14;
        TreeMap treeMap1;
        long v15;
        long v14;
        HashMap hashMap0 = new HashMap();
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        TreeMap treeMap0 = new TreeMap();
        long v = 0x8000000000000001L;
        boolean z = h0.hasIndependentSegments;
        long v1 = 0x8000000000000001L;
        String s1 = null;
        DrmInitData drmInitData0 = null;
        DrmInitData drmInitData1 = null;
        String s2 = null;
        String s3 = null;
        i i0 = null;
        String s4 = "";
        int v2 = 0;
        int v3 = 0;
        long v4 = 0L;
        boolean z1 = false;
        int v5 = 0;
        long v6 = 0L;
        int v7 = 1;
        boolean z2 = false;
        long v8 = 0L;
        long v9 = 0L;
        boolean z3 = false;
        long v10 = -1L;
        long v11 = 0L;
        while(true) {
            long v12 = 0L;
        label_28:
            if(!l0.hasNext()) {
                return v4 == 0L ? new j(v2, s, arrayList1, v, 0L, z1, v5, v6, v7, v1, z, z2, false, drmInitData0, arrayList0) : new j(v2, s, arrayList1, v, v4, z1, v5, v6, v7, v1, z, z2, true, drmInitData0, arrayList0);
            }
            String s5 = l0.next();
            if(s5.startsWith("#EXT")) {
                arrayList1.add(s5);
            }
            if(s5.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String s6 = m.g(s5, m.n, hashMap0);
                if("VOD".equals(s6)) {
                    v2 = 1;
                }
                else {
                    if(!"EVENT".equals(s6)) {
                        goto label_28;
                    }
                    v2 = 2;
                }
                goto label_28;
            }
            if(s5.startsWith("#EXT-X-START")) {
                Map map0 = Collections.emptyMap();
                v = (long)(Double.parseDouble(m.g(s5, m.r, map0)) * 1000000.0);
                goto label_28;
            }
            Pattern pattern0 = m.x;
            if(s5.startsWith("#EXT-X-MAP")) {
                String s7 = m.g(s5, pattern0, hashMap0);
                String s8 = m.f(s5, m.t, null, hashMap0);
                if(s8 == null) {
                    v15 = v8;
                    v14 = v10;
                }
                else {
                    String[] arr_s = s8.split("@");
                    long v13 = Long.parseLong(arr_s[0]);
                    if(arr_s.length > 1) {
                        v14 = v13;
                        v15 = Long.parseLong(arr_s[1]);
                    }
                    else {
                        v14 = v13;
                        v15 = v8;
                    }
                }
                if(s2 != null && s3 == null) {
                    throw new ParserException("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                }
                i0 = new i(s7, v15, v14, s2, s3);
                v8 = 0L;
                v10 = -1L;
                goto label_28;
            }
            if(s5.startsWith("#EXT-X-TARGETDURATION")) {
                Map map1 = Collections.emptyMap();
                v1 = ((long)Integer.parseInt(m.g(s5, m.l, map1))) * 1000000L;
                goto label_28;
            }
            if(s5.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                Map map2 = Collections.emptyMap();
                v9 = Long.parseLong(m.g(s5, m.o, map2));
                v6 = v9;
                goto label_28;
            }
            if(s5.startsWith("#EXT-X-VERSION")) {
                Map map3 = Collections.emptyMap();
                v7 = Integer.parseInt(m.g(s5, m.m, map3));
                goto label_28;
            }
            if(s5.startsWith("#EXT-X-DEFINE")) {
                String s9 = m.f(s5, m.J, null, hashMap0);
                if(s9 == null) {
                    hashMap0.put(m.g(s5, m.B, hashMap0), m.g(s5, m.I, hashMap0));
                }
                else {
                    String s10 = (String)h0.variableDefinitions.get(s9);
                    if(s10 != null) {
                        hashMap0.put(s9, s10);
                    }
                }
                treeMap1 = treeMap0;
                treeMap0 = treeMap1;
                goto label_28;
            }
            if(s5.startsWith("#EXTINF")) {
                Map map4 = Collections.emptyMap();
                double f = Double.parseDouble(m.g(s5, m.p, map4));
                s4 = m.f(s5, m.q, "", hashMap0);
                v12 = (long)(f * 1000000.0);
                goto label_28;
            }
            if(s5.startsWith("#EXT-X-KEY")) {
                String s11 = m.g(s5, m.u, hashMap0);
                String s12 = m.f(s5, m.v, "identity", hashMap0);
                if("NONE".equals(s11)) {
                    treeMap0.clear();
                    drmInitData1 = null;
                    s2 = null;
                    s3 = null;
                }
                else {
                    String s13 = m.f(s5, m.y, null, hashMap0);
                    if(!"identity".equals(s12)) {
                        if(s1 == null) {
                            s1 = "SAMPLE-AES-CENC".equals(s11) || "SAMPLE-AES-CTR".equals(s11) ? "cenc" : "cbcs";
                        }
                        SchemeData drmInitData$SchemeData0 = m.b(s5, s12, hashMap0);
                        if(drmInitData$SchemeData0 != null) {
                            treeMap0.put(s12, drmInitData$SchemeData0);
                            s3 = s13;
                            drmInitData1 = null;
                        }
                    }
                    else if("AES-128".equals(s11)) {
                        s3 = s13;
                        s2 = m.g(s5, pattern0, hashMap0);
                        goto label_28;
                    }
                    else {
                        s3 = s13;
                    }
                    s2 = null;
                }
                goto label_28;
            }
            if(s5.startsWith("#EXT-X-BYTERANGE")) {
                String[] arr_s1 = m.g(s5, m.s, hashMap0).split("@");
                v10 = Long.parseLong(arr_s1[0]);
                if(arr_s1.length <= 1) {
                    goto label_28;
                }
                v8 = Long.parseLong(arr_s1[1]);
                goto label_28;
            }
            if(s5.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                v5 = Integer.parseInt(s5.substring(s5.indexOf(58) + 1));
                z1 = true;
                goto label_28;
            }
            if(s5.equals("#EXT-X-DISCONTINUITY")) {
                ++v3;
                goto label_28;
            }
            if(s5.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                if(v4 == 0L) {
                    v4 = k.msToUs(Y.parseXsDateTime(s5.substring(s5.indexOf(58) + 1))) - v11;
                    goto label_28;
                }
                else {
                    break;
                }
            }
            if(s5.equals("#EXT-X-GAP")) {
                z3 = true;
                goto label_28;
            }
            if(s5.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                z = true;
                goto label_28;
            }
            if(s5.equals("#EXT-X-ENDLIST")) {
                z2 = true;
                goto label_28;
            }
            if(s5.startsWith("#")) {
                break;
            }
            if(s2 == null) {
                s14 = null;
            }
            else {
                s14 = s3 == null ? Long.toHexString(v9) : s3;
            }
            int v16 = Long.compare(v10, -1L);
            long v17 = v16 == 0 ? 0L : v8;
            if(drmInitData1 != null || treeMap0.isEmpty()) {
                treeMap2 = treeMap0;
                v18 = v9 + 1L;
                drmInitData2 = drmInitData1;
            }
            else {
                treeMap2 = treeMap0;
                SchemeData[] arr_drmInitData$SchemeData = (SchemeData[])treeMap0.values().toArray(new SchemeData[0]);
                drmInitData2 = new DrmInitData(s1, arr_drmInitData$SchemeData);
                if(drmInitData0 == null) {
                    SchemeData[] arr_drmInitData$SchemeData1 = new SchemeData[arr_drmInitData$SchemeData.length];
                    v18 = v9 + 1L;
                    for(int v19 = 0; v19 < arr_drmInitData$SchemeData.length; ++v19) {
                        arr_drmInitData$SchemeData1[v19] = arr_drmInitData$SchemeData[v19].copyWithData(null);
                    }
                    drmInitData0 = new DrmInitData(s1, arr_drmInitData$SchemeData1);
                }
                else {
                    v18 = v9 + 1L;
                }
            }
            arrayList0.add(new i(m.h(s5, hashMap0), i0, s4, v12, v3, v11, drmInitData2, s2, s14, v17, v10, z3));
            v11 += v12;
            if(v16 != 0) {
                v17 += v10;
            }
            v8 = v17;
            drmInitData1 = drmInitData2;
            v10 = -1L;
            treeMap0 = treeMap2;
            s4 = "";
            v9 = v18;
            z3 = false;
        }
        treeMap1 = treeMap0;
        treeMap0 = treeMap1;
        goto label_28;
    }

    public static boolean e(String s, Pattern pattern0) {
        Matcher matcher0 = pattern0.matcher(s);
        return matcher0.find() ? matcher0.group(1).equals("YES") : false;
    }

    public static String f(String s, Pattern pattern0, String s1, Map map0) {
        Matcher matcher0 = pattern0.matcher(s);
        if(matcher0.find()) {
            s1 = matcher0.group(1);
        }
        return map0.isEmpty() || s1 == null ? s1 : m.h(s1, map0);
    }

    public static String g(String s, Pattern pattern0, Map map0) {
        String s1 = m.f(s, pattern0, null, map0);
        if(s1 == null) {
            throw new ParserException("Couldn\'t match " + pattern0.pattern() + " in " + s);
        }
        return s1;
    }

    public static String h(String s, Map map0) {
        Matcher matcher0 = m.K.matcher(s);
        StringBuffer stringBuffer0 = new StringBuffer();
        while(matcher0.find()) {
            String s1 = matcher0.group(1);
            if(map0.containsKey(s1)) {
                matcher0.appendReplacement(stringBuffer0, Matcher.quoteReplacement(((String)map0.get(s1))));
            }
        }
        matcher0.appendTail(stringBuffer0);
        return stringBuffer0.toString();
    }

    public V3.k parse(Uri uri0, InputStream inputStream0) {
        V3.k k1;
        V3.k k0;
        String s1;
        BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0));
        ArrayDeque arrayDeque0 = new ArrayDeque();
        try {
            int v = bufferedReader0.read();
            boolean z = false;
            if(v != 0xEF) {
            label_7:
                while(v != -1 && Character.isWhitespace(v)) {
                    v = bufferedReader0.read();
                }
                for(int v1 = 0; true; ++v1) {
                    if(v1 >= 7) {
                        while(v != -1 && Character.isWhitespace(v) && !Y.isLinebreak(v)) {
                            v = bufferedReader0.read();
                        }
                        z = Y.isLinebreak(v);
                        break;
                    }
                    if(v != "#EXTM3U".charAt(v1)) {
                        break;
                    }
                    v = bufferedReader0.read();
                }
            label_21:
                if(!z) {
                    throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri0);
                }
            }
            else if(bufferedReader0.read() == 0xBB && bufferedReader0.read() == 0xBF) {
                v = bufferedReader0.read();
                goto label_7;
            }
            else {
                goto label_21;
            }
            while(true) {
                String s = bufferedReader0.readLine();
                if(s == null) {
                    goto label_44;
                }
                s1 = s.trim();
                if(!s1.isEmpty()) {
                    if(s1.startsWith("#EXT-X-STREAM-INF")) {
                        goto label_36;
                    }
                    if(s1.startsWith("#EXT-X-TARGETDURATION") || s1.startsWith("#EXT-X-MEDIA-SEQUENCE") || s1.startsWith("#EXTINF") || s1.startsWith("#EXT-X-KEY") || s1.startsWith("#EXT-X-BYTERANGE") || s1.equals("#EXT-X-DISCONTINUITY") || s1.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || s1.equals("#EXT-X-ENDLIST")) {
                        break;
                    }
                    arrayDeque0.add(s1);
                }
            }
            arrayDeque0.add(s1);
            l l0 = new l(arrayDeque0, bufferedReader0);
            k0 = m.d(this.a, l0, uri0.toString());
        }
        catch(Throwable throwable0) {
            Y.closeQuietly(bufferedReader0);
            throw throwable0;
        }
        Y.closeQuietly(bufferedReader0);
        return k0;
        try {
        label_36:
            arrayDeque0.add(s1);
            k1 = m.c(new l(arrayDeque0, bufferedReader0), uri0.toString());
        }
        catch(Throwable throwable0) {
            Y.closeQuietly(bufferedReader0);
            throw throwable0;
        }
        Y.closeQuietly(bufferedReader0);
        return k1;
    label_44:
        Y.closeQuietly(bufferedReader0);
        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
    }

    @Override  // h4.J
    public Object parse(Uri uri0, InputStream inputStream0) {
        return this.parse(uri0, inputStream0);
    }
}

