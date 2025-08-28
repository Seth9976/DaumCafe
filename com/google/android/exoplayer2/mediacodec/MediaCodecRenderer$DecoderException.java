package com.google.android.exoplayer2.mediacodec;

import I3.a;
import android.annotation.TargetApi;
import android.media.MediaCodec.CodecException;
import j4.Y;

public class MediaCodecRenderer.DecoderException extends Exception {
    public final a codecInfo;
    public final String diagnosticInfo;

    public MediaCodecRenderer.DecoderException(Throwable throwable0, a a0) {
        String s = null;
        super("Decoder failed: " + (a0 == null ? null : a0.name), throwable0);
        this.codecInfo = a0;
        if(Y.SDK_INT >= 21) {
            s = MediaCodecRenderer.DecoderException.getDiagnosticInfoV21(throwable0);
        }
        this.diagnosticInfo = s;
    }

    // 去混淆评级： 低(20)
    @TargetApi(21)
    private static String getDiagnosticInfoV21(Throwable throwable0) {
        return throwable0 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException)throwable0).getDiagnosticInfo() : null;
    }
}

