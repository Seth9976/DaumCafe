package com.google.android.exoplayer2.drm;

import java.io.IOException;

public final class DefaultDrmSession.UnexpectedDrmSessionException extends IOException {
    public DefaultDrmSession.UnexpectedDrmSessionException(Throwable throwable0) {
        super("Unexpected " + throwable0.getClass().getSimpleName() + ": " + throwable0.getMessage(), throwable0);
    }
}

