package com.google.android.exoplayer2.trackselection;

import Q3.D;
import com.google.android.exoplayer2.source.TrackGroupArray;
import h4.d;
import r3.Y;
import r3.j0;

public abstract class x {
    public w a;
    public d b;

    public x() {
        super();
    }

    public final void init(w w0, d d0) {
        this.a = w0;
        this.b = d0;
    }

    public abstract void onSelectionActivated(Object arg1);

    public abstract y selectTracks(Y[] arg1, TrackGroupArray arg2, D arg3, j0 arg4);
}

