package com.google.android.exoplayer2.video;

import I3.a;
import android.view.Surface;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderException;

public final class MediaCodecVideoRenderer.VideoDecoderException extends MediaCodecRenderer.DecoderException {
    public final boolean isSurfaceValid;
    public final int surfaceIdentityHashCode;

    public MediaCodecVideoRenderer.VideoDecoderException(Throwable throwable0, a a0, Surface surface0) {
        super(throwable0, a0);
        this.surfaceIdentityHashCode = System.identityHashCode(surface0);
        this.isSurfaceValid = surface0 == null || surface0.isValid();
    }
}

