package com.google.android.exoplayer2.upstream.cache;

import java.io.IOException;

public class Cache.CacheException extends IOException {
    public Cache.CacheException(String s) {
        super(s);
    }

    public Cache.CacheException(String s, Throwable throwable0) {
        super(s, throwable0);
    }

    public Cache.CacheException(Throwable throwable0) {
        super(throwable0);
    }
}

