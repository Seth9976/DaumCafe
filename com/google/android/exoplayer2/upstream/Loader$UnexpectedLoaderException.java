package com.google.android.exoplayer2.upstream;

import java.io.IOException;

public final class Loader.UnexpectedLoaderException extends IOException {
    public Loader.UnexpectedLoaderException(Throwable throwable0) {
        super("Unexpected " + throwable0.getClass().getSimpleName() + ": " + throwable0.getMessage(), throwable0);
    }
}

