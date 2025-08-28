package com.google.android.exoplayer2.drm;

import java.util.UUID;
import w3.h;

public final class DefaultDrmSessionManager.MissingSchemeDataException extends Exception {
    private DefaultDrmSessionManager.MissingSchemeDataException(UUID uUID0) {
        super("Media does not support uuid: " + uUID0);
    }

    public DefaultDrmSessionManager.MissingSchemeDataException(UUID uUID0, h h0) {
        this(uUID0);
    }
}

