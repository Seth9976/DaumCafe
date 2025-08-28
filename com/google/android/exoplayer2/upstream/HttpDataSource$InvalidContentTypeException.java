package com.google.android.exoplayer2.upstream;

import h4.k;

public final class HttpDataSource.InvalidContentTypeException extends HttpDataSource.HttpDataSourceException {
    public final String contentType;

    public HttpDataSource.InvalidContentTypeException(String s, k k0) {
        super("Invalid content type: " + s, k0, 1);
        this.contentType = s;
    }
}

