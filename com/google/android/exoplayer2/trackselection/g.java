package com.google.android.exoplayer2.trackselection;

import android.text.TextUtils;

public final class g {
    public final int channelCount;
    public final String mimeType;
    public final int sampleRate;

    public g(int v, int v1, String s) {
        super();
        this.channelCount = v;
        this.sampleRate = v1;
        this.mimeType = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return g.class == class0 && (this.channelCount == ((g)object0).channelCount && this.sampleRate == ((g)object0).sampleRate && TextUtils.equals(this.mimeType, ((g)object0).mimeType));
        }
        return false;
    }

    @Override
    public int hashCode() {
        int v = (this.channelCount * 0x1F + this.sampleRate) * 0x1F;
        return this.mimeType == null ? v : v + this.mimeType.hashCode();
    }
}

