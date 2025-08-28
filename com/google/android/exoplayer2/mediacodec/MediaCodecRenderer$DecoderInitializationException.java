package com.google.android.exoplayer2.mediacodec;

import I3.a;
import android.annotation.TargetApi;
import android.media.MediaCodec.CodecException;
import com.google.android.exoplayer2.Format;
import j4.Y;

public class MediaCodecRenderer.DecoderInitializationException extends Exception {
    private static final int CUSTOM_ERROR_CODE_BASE = -50000;
    private static final int DECODER_QUERY_ERROR = 0xFFFF3CB2;
    private static final int NO_SUITABLE_DECODER_ERROR = 0xFFFF3CB1;
    public final a codecInfo;
    public final String diagnosticInfo;
    public final MediaCodecRenderer.DecoderInitializationException fallbackDecoderInitializationException;
    public final String mimeType;
    public final boolean secureDecoderRequired;

    public MediaCodecRenderer.DecoderInitializationException(Format format0, Throwable throwable0, boolean z, int v) {
        String s = MediaCodecRenderer.DecoderInitializationException.buildCustomDiagnosticInfo(v);
        this("Decoder init failed: [" + v + "], " + format0, throwable0, format0.sampleMimeType, z, null, s, null);
    }

    public MediaCodecRenderer.DecoderInitializationException(Format format0, Throwable throwable0, boolean z, a a0) {
        String s = Y.SDK_INT < 21 ? null : MediaCodecRenderer.DecoderInitializationException.getDiagnosticInfoV21(throwable0);
        this("Decoder init failed: " + a0.name + ", " + format0, throwable0, format0.sampleMimeType, z, a0, s, null);
    }

    private MediaCodecRenderer.DecoderInitializationException(String s, Throwable throwable0, String s1, boolean z, a a0, String s2, MediaCodecRenderer.DecoderInitializationException mediaCodecRenderer$DecoderInitializationException0) {
        super(s, throwable0);
        this.mimeType = s1;
        this.secureDecoderRequired = z;
        this.codecInfo = a0;
        this.diagnosticInfo = s2;
        this.fallbackDecoderInitializationException = mediaCodecRenderer$DecoderInitializationException0;
    }

    public static MediaCodecRenderer.DecoderInitializationException access$000(MediaCodecRenderer.DecoderInitializationException mediaCodecRenderer$DecoderInitializationException0, MediaCodecRenderer.DecoderInitializationException mediaCodecRenderer$DecoderInitializationException1) {
        return mediaCodecRenderer$DecoderInitializationException0.copyWithFallbackException(mediaCodecRenderer$DecoderInitializationException1);
    }

    private static String buildCustomDiagnosticInfo(int v) {
        return v >= 0 ? "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_" + Math.abs(v) : "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_neg_" + Math.abs(v);
    }

    private MediaCodecRenderer.DecoderInitializationException copyWithFallbackException(MediaCodecRenderer.DecoderInitializationException mediaCodecRenderer$DecoderInitializationException0) {
        return new MediaCodecRenderer.DecoderInitializationException(this.getMessage(), this.getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, mediaCodecRenderer$DecoderInitializationException0);
    }

    // 去混淆评级： 低(20)
    @TargetApi(21)
    private static String getDiagnosticInfoV21(Throwable throwable0) {
        return throwable0 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException)throwable0).getDiagnosticInfo() : null;
    }
}

