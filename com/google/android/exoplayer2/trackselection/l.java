package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Format;

public final class l implements Comparable {
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final int f;
    public final int g;
    public final boolean h;
    public final boolean isWithinConstraints;

    public l(Format format0, DefaultTrackSelector.Parameters defaultTrackSelector$Parameters0, int v, String s) {
        super();
        boolean z = false;
        this.b = m.f(v, false);
        int v1 = format0.selectionFlags & ~defaultTrackSelector$Parameters0.disabledTextTrackSelectionFlags;
        boolean z1 = (v1 & 1) != 0;
        this.c = z1;
        boolean z2 = (v1 & 2) != 0;
        int v2 = m.d(format0, defaultTrackSelector$Parameters0.preferredTextLanguage, defaultTrackSelector$Parameters0.selectUndeterminedTextLanguage);
        this.e = v2;
        int v3 = Integer.bitCount(format0.roleFlags & defaultTrackSelector$Parameters0.preferredTextRoleFlags);
        this.f = v3;
        this.h = (format0.roleFlags & 0x440) != 0;
        this.d = v2 > 0 && !z2 || v2 == 0 && z2;
        int v4 = m.d(format0, s, m.i(s) == null);
        this.g = v4;
        if(v2 > 0 || defaultTrackSelector$Parameters0.preferredTextLanguage == null && v3 > 0 || z1 || z2 && v4 > 0) {
            z = true;
        }
        this.isWithinConstraints = z;
    }

    public int compareTo(l l0) {
        boolean z = this.b;
        if(z != l0.b) {
            return z ? 1 : -1;
        }
        int v = this.e;
        int v1 = l0.e;
        if(v != v1) {
            return m.b(v, v1);
        }
        int v2 = this.f;
        int v3 = l0.f;
        if(v2 != v3) {
            return m.b(v2, v3);
        }
        boolean z1 = this.c;
        if(z1 != l0.c) {
            return z1 ? 1 : -1;
        }
        boolean z2 = this.d;
        if(z2 != l0.d) {
            return z2 ? 1 : -1;
        }
        int v4 = this.g;
        int v5 = l0.g;
        if(v4 != v5) {
            return m.b(v4, v5);
        }
        if(v2 == 0) {
            boolean z3 = this.h;
            if(z3 != l0.h) {
                return z3 ? -1 : 1;
            }
        }
        return 0;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((l)object0));
    }
}

