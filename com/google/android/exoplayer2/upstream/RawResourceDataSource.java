package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import h4.e;
import h4.k;
import j4.a;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

public final class RawResourceDataSource extends e {
    public static class RawResourceDataSourceException extends IOException {
        public RawResourceDataSourceException(IOException iOException0) {
            super(iOException0);
        }

        public RawResourceDataSourceException(String s) {
            super(s);
        }
    }

    public static final String RAW_RESOURCE_SCHEME = "rawresource";
    public final Resources e;
    public Uri f;
    public AssetFileDescriptor g;
    public FileInputStream h;
    public long i;
    public boolean j;

    public RawResourceDataSource(Context context0) {
        super(false);
        this.e = context0.getResources();
    }

    public static Uri buildRawResourceUri(int v) {
        return Uri.parse(("rawresource:///" + v));
    }

    @Override  // h4.e
    public void close() {
        try {
            try {
                this.f = null;
                FileInputStream fileInputStream0 = this.h;
                if(fileInputStream0 != null) {
                    fileInputStream0.close();
                }
                goto label_26;
            }
            catch(IOException iOException0) {
            }
            throw new RawResourceDataSourceException(iOException0);
        }
        catch(Throwable throwable0) {
            try {
                try {
                    this.h = null;
                    AssetFileDescriptor assetFileDescriptor0 = this.g;
                    if(assetFileDescriptor0 != null) {
                        assetFileDescriptor0.close();
                    }
                }
                catch(IOException iOException1) {
                    throw new RawResourceDataSourceException(iOException1);
                }
            }
            catch(Throwable throwable1) {
                this.g = null;
                if(this.j) {
                    this.j = false;
                    this.b();
                }
                throw throwable1;
            }
            this.g = null;
            if(this.j) {
                this.j = false;
                this.b();
            }
            throw throwable0;
        }
        try {
            try {
            label_26:
                this.h = null;
                AssetFileDescriptor assetFileDescriptor1 = this.g;
                if(assetFileDescriptor1 != null) {
                    assetFileDescriptor1.close();
                }
            }
            catch(IOException iOException2) {
                throw new RawResourceDataSourceException(iOException2);
            }
        }
        catch(Throwable throwable2) {
            this.g = null;
            if(this.j) {
                this.j = false;
                this.b();
            }
            throw throwable2;
        }
        this.g = null;
        if(this.j) {
            this.j = false;
            this.b();
        }
    }

    @Override  // h4.e
    public Map getResponseHeaders() {
        return super.getResponseHeaders();
    }

    @Override  // h4.e
    public Uri getUri() {
        return this.f;
    }

    @Override  // h4.e
    public long open(k k0) {
        int v;
        try {
            Uri uri0 = k0.uri;
            this.f = uri0;
            if(!TextUtils.equals("rawresource", uri0.getScheme())) {
                throw new RawResourceDataSourceException("URI must use scheme rawresource");
            }
            try {
                v = Integer.parseInt(((String)a.checkNotNull(uri0.getLastPathSegment())));
            }
            catch(NumberFormatException unused_ex) {
                throw new RawResourceDataSourceException("Resource identifier must be an integer.");
            }
            this.c(k0);
            AssetFileDescriptor assetFileDescriptor0 = this.e.openRawResourceFd(v);
            this.g = assetFileDescriptor0;
            if(assetFileDescriptor0 == null) {
                throw new RawResourceDataSourceException("Resource is compressed: " + uri0);
            }
            FileInputStream fileInputStream0 = new FileInputStream(assetFileDescriptor0.getFileDescriptor());
            this.h = fileInputStream0;
            fileInputStream0.skip(assetFileDescriptor0.getStartOffset());
            if(fileInputStream0.skip(k0.position) < k0.position) {
                throw new EOFException();
            }
            long v1 = k0.length;
            long v2 = -1L;
            if(v1 == -1L) {
                long v3 = assetFileDescriptor0.getLength();
                if(v3 != -1L) {
                    v2 = v3 - k0.position;
                }
                this.i = v2;
            }
            else {
                this.i = v1;
            }
        }
        catch(IOException iOException0) {
            throw new RawResourceDataSourceException(iOException0);
        }
        this.j = true;
        this.d(k0);
        return this.i;
    }

    @Override  // h4.e
    public int read(byte[] arr_b, int v, int v1) {
        int v3;
        if(v1 == 0) {
            return 0;
        }
        long v2 = this.i;
        if(Long.compare(v2, 0L) == 0) {
            return -1;
        }
        try {
            if(v2 != -1L) {
                v1 = (int)Math.min(v2, v1);
            }
            v3 = this.h.read(arr_b, v, v1);
        }
        catch(IOException iOException0) {
            throw new RawResourceDataSourceException(iOException0);
        }
        if(v3 == -1) {
            if(this.i != -1L) {
                throw new RawResourceDataSourceException(new EOFException());
            }
            return -1;
        }
        long v4 = this.i;
        if(v4 != -1L) {
            this.i = v4 - ((long)v3);
        }
        this.a(v3);
        return v3;
    }
}

