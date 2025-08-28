package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Format;
import java.util.Comparator;

public final class e implements Comparator {
    public int compare(Format format0, Format format1) {
        return format1.bitrate - format0.bitrate;
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((Format)object0), ((Format)object1));
    }
}

