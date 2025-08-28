package com.google.android.exoplayer2.source.hls;

import D3.p;
import G3.K;
import G3.a;
import G3.e;
import G3.g;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import com.google.android.exoplayer2.metadata.Metadata;
import j4.Q;
import j4.z;
import java.io.EOFException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import x3.m;
import x3.n;

public final class c implements k {
    public static final String AAC_FILE_EXTENSION = ".aac";
    public static final String AC3_FILE_EXTENSION = ".ac3";
    public static final String AC4_FILE_EXTENSION = ".ac4";
    public static final String CMF_FILE_EXTENSION_PREFIX = ".cmf";
    public static final String EC3_FILE_EXTENSION = ".ec3";
    public static final String M4_FILE_EXTENSION_PREFIX = ".m4";
    public static final String MP3_FILE_EXTENSION = ".mp3";
    public static final String MP4_FILE_EXTENSION = ".mp4";
    public static final String MP4_FILE_EXTENSION_PREFIX = ".mp4";
    public static final String VTT_FILE_EXTENSION = ".vtt";
    public static final String WEBVTT_FILE_EXTENSION = ".webvtt";
    public final int a;
    public final boolean b;

    public c() {
        this(0, true);
    }

    public c(int v, boolean z) {
        super();
        this.a = v;
        this.b = z;
    }

    // 去混淆评级： 中等(60)
    public static j a(m m0) {
        return new j(m0, m0 instanceof e || m0 instanceof a || m0 instanceof G3.c || m0 instanceof C3.c, m0 instanceof K || m0 instanceof p);
    }

    public static p b(Q q0, Format format0, List list0) {
        int v = 0;
        Metadata metadata0 = format0.metadata;
        int v1 = 0;
        if(metadata0 != null) {
            for(int v2 = 0; v2 < metadata0.length(); ++v2) {
                Entry metadata$Entry0 = metadata0.get(v2);
                if(metadata$Entry0 instanceof HlsTrackMetadataEntry) {
                    v = !((HlsTrackMetadataEntry)metadata$Entry0).variantInfos.isEmpty();
                    break;
                }
            }
        }
        if(v != 0) {
            v1 = 4;
        }
        if(list0 == null) {
            list0 = Collections.emptyList();
        }
        return new p(v1, q0, null, list0);
    }

    public static K c(int v, boolean z, Format format0, List list0, Q q0) {
        int v1 = v | 16;
        if(list0 == null) {
            list0 = z ? Collections.singletonList(Format.createTextSampleFormat(null, "application/cea-608", 0, null)) : Collections.emptyList();
        }
        else {
            v1 = v | 0x30;
        }
        String s = format0.codecs;
        if(!TextUtils.isEmpty(s)) {
            if(!"audio/mp4a-latm".equals(z.getAudioMediaMimeType(s))) {
                v1 |= 2;
            }
            if(!"video/avc".equals(z.getVideoMediaMimeType(s))) {
                v1 |= 4;
            }
        }
        return new K(2, q0, new g(v1, list0));
    }

    @Override  // com.google.android.exoplayer2.source.hls.k
    public j createExtractor(m m0, Uri uri0, Format format0, List list0, Q q0, Map map0, n n0) {
        y y0;
        j j0;
        if(m0 != null) {
            if(m0 instanceof K || m0 instanceof p) {
                return c.a(m0);
            }
            if(m0 instanceof y) {
                j0 = c.a(new y(format0.language, q0));
            }
            else if(m0 instanceof e) {
                j0 = c.a(new e());
            }
            else if(m0 instanceof a) {
                j0 = c.a(new a());
            }
            else if(m0 instanceof G3.c) {
                j0 = c.a(new G3.c());
            }
            else {
                j0 = m0 instanceof C3.c ? c.a(new C3.c()) : null;
            }
            if(j0 == null) {
                throw new IllegalArgumentException("Unexpected previousExtractor type: " + m0.getClass().getSimpleName());
            }
        }
        String s = uri0.getLastPathSegment();
        if(s == null) {
            s = "";
        }
        boolean z = this.b;
        int v = this.a;
        if("text/vtt".equals(format0.sampleMimeType) || s.endsWith(".webvtt") || s.endsWith(".vtt")) {
            y0 = new y(format0.language, q0);
        }
        else if(s.endsWith(".aac")) {
            y0 = new e();
        }
        else if(s.endsWith(".ac3") || s.endsWith(".ec3")) {
            y0 = new a();
        }
        else if(s.endsWith(".ac4")) {
            y0 = new G3.c();
        }
        else if(s.endsWith(".mp3")) {
            y0 = new C3.c(0, 0L);
        }
        else if(s.endsWith(".mp4") || s.startsWith(".m4", s.length() - 4) || s.startsWith(".mp4", s.length() - 5) || s.startsWith(".cmf", s.length() - 5)) {
            y0 = c.b(q0, format0, list0);
        }
        else {
            y0 = c.c(v, z, format0, list0, q0);
        }
        ((x3.j)n0).resetPeekPosition();
        if(c.d(y0, ((x3.j)n0))) {
            return c.a(y0);
        }
        if(!(y0 instanceof y)) {
            y y1 = new y(format0.language, q0);
            if(c.d(y1, ((x3.j)n0))) {
                return c.a(y1);
            }
        }
        if(!(y0 instanceof e)) {
            e e0 = new e();
            if(c.d(e0, ((x3.j)n0))) {
                return c.a(e0);
            }
        }
        if(!(y0 instanceof a)) {
            a a0 = new a();
            if(c.d(a0, ((x3.j)n0))) {
                return c.a(a0);
            }
        }
        if(!(y0 instanceof G3.c)) {
            G3.c c0 = new G3.c();
            if(c.d(c0, ((x3.j)n0))) {
                return c.a(c0);
            }
        }
        if(!(y0 instanceof C3.c)) {
            C3.c c1 = new C3.c(0, 0L);
            if(c.d(c1, ((x3.j)n0))) {
                return c.a(c1);
            }
        }
        if(!(y0 instanceof p)) {
            p p0 = c.b(q0, format0, list0);
            if(c.d(p0, ((x3.j)n0))) {
                return c.a(p0);
            }
        }
        if(!(y0 instanceof K)) {
            K k0 = c.c(v, z, format0, list0, q0);
            return c.d(k0, ((x3.j)n0)) ? c.a(k0) : c.a(y0);
        }
        return c.a(y0);
    }

    public static boolean d(m m0, n n0) {
        boolean z;
        try {
            z = m0.sniff(n0);
        }
        catch(EOFException unused_ex) {
            ((x3.j)n0).resetPeekPosition();
            return false;
        }
        catch(Throwable throwable0) {
            ((x3.j)n0).resetPeekPosition();
            throw throwable0;
        }
        ((x3.j)n0).resetPeekPosition();
        return z;
    }
}

