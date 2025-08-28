package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import e4.k;
import j4.E;
import j4.Q;
import j4.a;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import x3.B;
import x3.F;
import x3.j;
import x3.m;
import x3.n;
import x3.o;
import x3.z;

public final class y implements m {
    public final String a;
    public final Q b;
    public final E c;
    public o d;
    public byte[] e;
    public int f;
    public static final Pattern g;
    public static final Pattern h;

    static {
        y.g = Pattern.compile("LOCAL:([^,]+)");
        y.h = Pattern.compile("MPEGTS:(-?\\d+)");
    }

    public y(String s, Q q0) {
        super();
        this.a = s;
        this.b = q0;
        this.c = new E();
        this.e = new byte[0x400];
    }

    @Override  // x3.m
    public void init(o o0) {
        this.d = o0;
        o0.seekMap(new B(0x8000000000000001L));
    }

    @Override  // x3.m
    public int read(n n0, z z0) {
        a.checkNotNull(this.d);
        int v = (int)((j)n0).getLength();
        byte[] arr_b = this.e;
        if(this.f == arr_b.length) {
            this.e = Arrays.copyOf(arr_b, (v == -1 ? arr_b.length : v) * 3 / 2);
        }
        int v1 = ((j)n0).read(this.e, this.f, this.e.length - this.f);
        if(v1 != -1) {
            int v2 = this.f + v1;
            this.f = v2;
            if(v == -1 || v2 != v) {
                return 0;
            }
        }
        E e0 = new E(this.e);
        k.validateWebvttHeaderLine(e0);
        String s = e0.readLine();
        long v3 = 0L;
        long v4 = 0L;
        while(!TextUtils.isEmpty(s)) {
            if(s.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher0 = y.g.matcher(s);
                if(!matcher0.find()) {
                    throw new ParserException("X-TIMESTAMP-MAP doesn\'t contain local timestamp: " + s);
                }
                Matcher matcher1 = y.h.matcher(s);
                if(!matcher1.find()) {
                    throw new ParserException("X-TIMESTAMP-MAP doesn\'t contain media timestamp: " + s);
                }
                v4 = k.parseTimestampUs(matcher0.group(1));
                v3 = Q.ptsToUs(Long.parseLong(matcher1.group(1)));
            }
            s = e0.readLine();
        }
        Matcher matcher2 = k.findNextCueHeader(e0);
        if(matcher2 == null) {
            this.d.track(0, 3).format(Format.createTextSampleFormat(null, "text/vtt", null, -1, 0, this.a, null, 0L));
            this.d.endTracks();
            return -1;
        }
        long v5 = k.parseTimestampUs(matcher2.group(1));
        long v6 = this.b.adjustTsTimestamp((v3 + v5 - v4) * 90000L / 1000000L);
        F f0 = this.d.track(0, 3);
        f0.format(Format.createTextSampleFormat(null, "text/vtt", null, -1, 0, this.a, null, v6 - v5));
        this.d.endTracks();
        this.c.reset(this.e, this.f);
        f0.sampleData(this.c, this.f);
        f0.sampleMetadata(v6, 1, this.f, 0, null);
        return -1;
    }

    @Override  // x3.m
    public void release() {
    }

    @Override  // x3.m
    public void seek(long v, long v1) {
        throw new IllegalStateException();
    }

    @Override  // x3.m
    public boolean sniff(n n0) {
        ((j)n0).peekFully(this.e, 0, 6, false);
        E e0 = this.c;
        e0.reset(this.e, 6);
        if(k.isWebvttHeaderLine(e0)) {
            return true;
        }
        ((j)n0).peekFully(this.e, 6, 3, false);
        e0.reset(this.e, 9);
        return k.isWebvttHeaderLine(e0);
    }
}

