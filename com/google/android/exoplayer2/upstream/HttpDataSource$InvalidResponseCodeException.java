package com.google.android.exoplayer2.upstream;

import h4.k;
import java.util.Map;

public final class HttpDataSource.InvalidResponseCodeException extends HttpDataSource.HttpDataSourceException {
    public final Map headerFields;
    public final int responseCode;
    public final String responseMessage;

    public HttpDataSource.InvalidResponseCodeException(int v, String s, Map map0, k k0) {
        super("Response code: " + v, k0, 1);
        this.responseCode = v;
        this.responseMessage = s;
        this.headerFields = map0;
    }

    @Deprecated
    public HttpDataSource.InvalidResponseCodeException(int v, Map map0, k k0) {
        this(v, null, map0, k0);
    }
}

