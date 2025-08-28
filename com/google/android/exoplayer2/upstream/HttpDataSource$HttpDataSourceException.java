package com.google.android.exoplayer2.upstream;

import h4.k;
import java.io.IOException;

public class HttpDataSource.HttpDataSourceException extends IOException {
    public static final int TYPE_CLOSE = 3;
    public static final int TYPE_OPEN = 1;
    public static final int TYPE_READ = 2;
    public final k dataSpec;
    public final int type;

    public HttpDataSource.HttpDataSourceException(k k0, int v) {
        super();
        this.dataSpec = k0;
        this.type = v;
    }

    public HttpDataSource.HttpDataSourceException(IOException iOException0, k k0, int v) {
        super(iOException0);
        this.dataSpec = k0;
        this.type = v;
    }

    public HttpDataSource.HttpDataSourceException(String s, k k0, int v) {
        super(s);
        this.dataSpec = k0;
        this.type = v;
    }

    public HttpDataSource.HttpDataSourceException(String s, IOException iOException0, k k0, int v) {
        super(s, iOException0);
        this.dataSpec = k0;
        this.type = v;
    }
}

