package com.google.android.exoplayer2.upstream;

import java.io.IOException;

public class FileDataSource.FileDataSourceException extends IOException {
    public FileDataSource.FileDataSourceException(IOException iOException0) {
        super(iOException0);
    }

    public FileDataSource.FileDataSourceException(String s, IOException iOException0) {
        super(s, iOException0);
    }
}

