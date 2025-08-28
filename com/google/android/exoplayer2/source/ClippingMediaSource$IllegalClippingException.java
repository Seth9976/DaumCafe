package com.google.android.exoplayer2.source;

import java.io.IOException;

public final class ClippingMediaSource.IllegalClippingException extends IOException {
    public static final int REASON_INVALID_PERIOD_COUNT = 0;
    public static final int REASON_NOT_SEEKABLE_TO_START = 1;
    public static final int REASON_START_EXCEEDS_END = 2;
    public final int reason;

    public ClippingMediaSource.IllegalClippingException(int v) {
        super("Illegal clipping: " + ClippingMediaSource.IllegalClippingException.getReasonDescription(v));
        this.reason = v;
    }

    private static String getReasonDescription(int v) {
        switch(v) {
            case 0: {
                return "invalid period count";
            }
            case 1: {
                return "not seekable to start";
            }
            case 2: {
                return "start exceeds end";
            }
            default: {
                return "unknown";
            }
        }
    }
}

