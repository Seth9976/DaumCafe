package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Format;
import j4.Y;

public final class h implements Comparable {
    public final String b;
    public final DefaultTrackSelector.Parameters c;
    public final boolean d;
    public final int e;
    public final int f;
    public final int g;
    public final boolean h;
    public final int i;
    public final boolean isWithinConstraints;
    public final int j;
    public final int k;

    public h(Format format0, DefaultTrackSelector.Parameters defaultTrackSelector$Parameters0, int v) {
        super();
        this.c = defaultTrackSelector$Parameters0;
        this.b = m.i(format0.language);
        int v1 = 0;
        this.d = m.f(v, false);
        this.e = m.d(format0, defaultTrackSelector$Parameters0.preferredAudioLanguage, false);
        boolean z = true;
        this.h = (format0.selectionFlags & 1) != 0;
        this.i = format0.channelCount;
        this.j = format0.sampleRate;
        this.k = format0.bitrate;
        if(format0.bitrate != -1 && format0.bitrate > defaultTrackSelector$Parameters0.maxAudioBitrate || format0.channelCount != -1 && format0.channelCount > defaultTrackSelector$Parameters0.maxAudioChannelCount) {
            z = false;
        }
        this.isWithinConstraints = z;
        String[] arr_s = Y.getSystemLanguageCodes();
        int v2;
        for(v2 = 0; true; ++v2) {
            if(v2 >= arr_s.length) {
                v2 = 0x7FFFFFFF;
                break;
            }
            int v3 = m.d(format0, arr_s[v2], false);
            if(v3 > 0) {
                v1 = v3;
                break;
            }
        }
        this.f = v2;
        this.g = v1;
    }

    public int compareTo(h h0) {
        int v = -1;
        boolean z = this.d;
        if(z != h0.d) {
            return z ? 1 : -1;
        }
        int v1 = this.e;
        int v2 = h0.e;
        if(v1 != v2) {
            return m.b(v1, v2);
        }
        boolean z1 = this.isWithinConstraints;
        if(z1 != h0.isWithinConstraints) {
            return z1 ? 1 : -1;
        }
        int v3 = this.k;
        int v4 = h0.k;
        if(this.c.forceLowestBitrate) {
            int v5 = m.c(v3, v4);
            if(v5 != 0) {
                return v5 > 0 ? -1 : 1;
            }
        }
        boolean z2 = this.h;
        if(z2 != h0.h) {
            return z2 ? 1 : -1;
        }
        int v6 = this.f;
        int v7 = h0.f;
        if(v6 != v7) {
            return -m.b(v6, v7);
        }
        int v8 = this.g;
        int v9 = h0.g;
        if(v8 != v9) {
            return m.b(v8, v9);
        }
        if(this.isWithinConstraints && z) {
            v = 1;
        }
        int v10 = this.i;
        int v11 = h0.i;
        if(v10 != v11) {
            return m.b(v10, v11) * v;
        }
        int v12 = this.j;
        int v13 = h0.j;
        if(v12 != v13) {
            return m.b(v12, v13) * v;
        }
        return Y.areEqual(this.b, h0.b) ? m.b(v3, v4) * v : 0;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((h)object0));
    }
}

