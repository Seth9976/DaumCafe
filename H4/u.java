package h4;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.FileDataSource.FileDataSourceException;
import j4.a;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;

public final class u extends e {
    public RandomAccessFile e;
    public Uri f;
    public long g;
    public boolean h;

    public u() {
        super(false);
    }

    @Override  // h4.e
    public void close() {
        try {
            try {
                this.f = null;
                RandomAccessFile randomAccessFile0 = this.e;
                if(randomAccessFile0 != null) {
                    randomAccessFile0.close();
                }
            }
            catch(IOException iOException0) {
                throw new FileDataSource.FileDataSourceException(iOException0);
            }
        }
        catch(Throwable throwable0) {
            this.e = null;
            if(this.h) {
                this.h = false;
                this.b();
            }
            throw throwable0;
        }
        this.e = null;
        if(this.h) {
            this.h = false;
            this.b();
        }
    }

    public static RandomAccessFile e(Uri uri0) {
        try {
            return new RandomAccessFile(((String)a.checkNotNull(uri0.getPath())), "r");
        }
        catch(FileNotFoundException fileNotFoundException0) {
            if(TextUtils.isEmpty(uri0.getQuery()) && TextUtils.isEmpty(uri0.getFragment())) {
                throw new FileDataSource.FileDataSourceException(fileNotFoundException0);
            }
            String s = uri0.getPath();
            String s1 = uri0.getQuery();
            String s2 = uri0.getFragment();
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing \'?\' or \'#\'? Use Uri.fromFile(new File(path)) to avoid this. path=", s, ",query=", s1, ",fragment=");
            stringBuilder0.append(s2);
            throw new FileDataSource.FileDataSourceException(stringBuilder0.toString(), fileNotFoundException0);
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
        try {
            this.f = k0.uri;
            this.c(k0);
            RandomAccessFile randomAccessFile0 = u.e(k0.uri);
            this.e = randomAccessFile0;
            randomAccessFile0.seek(k0.position);
            long v = k0.length == -1L ? this.e.length() - k0.position : k0.length;
            this.g = v;
            if(v < 0L) {
                throw new EOFException();
            }
        }
        catch(IOException iOException0) {
            throw new FileDataSource.FileDataSourceException(iOException0);
        }
        this.h = true;
        this.d(k0);
        return this.g;
    }

    @Override  // h4.e
    public int read(byte[] arr_b, int v, int v1) {
        int v2;
        if(v1 == 0) {
            return 0;
        }
        if(this.g == 0L) {
            return -1;
        }
        try {
            v2 = this.e.read(arr_b, v, ((int)Math.min(this.g, v1)));
        }
        catch(IOException iOException0) {
            throw new FileDataSource.FileDataSourceException(iOException0);
        }
        if(v2 > 0) {
            this.g -= (long)v2;
            this.a(v2);
        }
        return v2;
    }
}

