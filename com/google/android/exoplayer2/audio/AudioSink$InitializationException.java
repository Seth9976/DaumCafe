package com.google.android.exoplayer2.audio;

import B.e;

public final class AudioSink.InitializationException extends Exception {
    public final int audioTrackState;

    public AudioSink.InitializationException(int v, int v1, int v2, int v3) {
        StringBuilder stringBuilder0 = e.t(v, v1, "AudioTrack init failed: ", ", Config(", ", ");
        stringBuilder0.append(v2);
        stringBuilder0.append(", ");
        stringBuilder0.append(v3);
        stringBuilder0.append(")");
        super(stringBuilder0.toString());
        this.audioTrackState = v;
    }
}

