package com.google.android.exoplayer2.mediacodec;

import I3.f;

public class MediaCodecUtil.DecoderQueryException extends Exception {
    private MediaCodecUtil.DecoderQueryException(Throwable throwable0) {
        super("Failed to query underlying media codecs", throwable0);
    }

    public MediaCodecUtil.DecoderQueryException(Throwable throwable0, f f0) {
        this(throwable0);
    }
}

