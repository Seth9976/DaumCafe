package okhttp3;

import B.e;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.f;
import kotlin.io.c;
import okio.ByteString;
import okio.n;

public abstract class H0 implements Closeable {
    public static final G0 Companion;
    public E0 b;

    static {
        H0.Companion = new G0(null);
    }

    public H0() {
        super();
    }

    public final InputStream byteStream() {
        return this.source().inputStream();
    }

    public final ByteString byteString() {
        ByteString byteString0;
        long v = this.contentLength();
        if(v > 0x7FFFFFFFL) {
            throw new IOException(e.m(v, "Cannot buffer entire body for content length: "));
        }
        n n0 = this.source();
        try {
            byteString0 = n0.readByteString();
        }
        catch(Throwable throwable0) {
            c.closeFinally(n0, throwable0);
            throw throwable0;
        }
        c.closeFinally(n0, null);
        int v1 = byteString0.size();
        if(v != -1L && v != ((long)v1)) {
            throw new IOException("Content-Length (" + v + ") and stream length (" + v1 + ") disagree");
        }
        return byteString0;
    }

    public final byte[] bytes() {
        byte[] arr_b;
        long v = this.contentLength();
        if(v > 0x7FFFFFFFL) {
            throw new IOException(e.m(v, "Cannot buffer entire body for content length: "));
        }
        n n0 = this.source();
        try {
            arr_b = n0.readByteArray();
        }
        catch(Throwable throwable0) {
            c.closeFinally(n0, throwable0);
            throw throwable0;
        }
        c.closeFinally(n0, null);
        if(v != -1L && v != ((long)arr_b.length)) {
            throw new IOException("Content-Length (" + v + ") and stream length (" + arr_b.length + ") disagree");
        }
        return arr_b;
    }

    public final Reader charStream() {
        Charset charset0;
        E0 e00 = this.b;
        if(e00 == null) {
            n n0 = this.source();
            j0 j00 = this.contentType();
            if(j00 == null) {
                charset0 = kotlin.text.e.UTF_8;
            }
            else {
                charset0 = j00.charset(kotlin.text.e.UTF_8);
                if(charset0 == null) {
                    charset0 = kotlin.text.e.UTF_8;
                }
            }
            e00 = new E0(n0, charset0);
            this.b = e00;
        }
        return e00;
    }

    @Override
    public void close() {
        Zd.c.closeQuietly(this.source());
    }

    public abstract long contentLength();

    public abstract j0 contentType();

    public static final H0 create(String s, j0 j00) {
        return H0.Companion.create(s, j00);
    }

    @f
    public static final H0 create(j0 j00, long v, n n0) {
        return H0.Companion.create(j00, v, n0);
    }

    @f
    public static final H0 create(j0 j00, String s) {
        return H0.Companion.create(j00, s);
    }

    @f
    public static final H0 create(j0 j00, ByteString byteString0) {
        return H0.Companion.create(j00, byteString0);
    }

    @f
    public static final H0 create(j0 j00, byte[] arr_b) {
        return H0.Companion.create(j00, arr_b);
    }

    public static final H0 create(ByteString byteString0, j0 j00) {
        return H0.Companion.create(byteString0, j00);
    }

    public static final H0 create(n n0, j0 j00, long v) {
        return H0.Companion.create(n0, j00, v);
    }

    public static final H0 create(byte[] arr_b, j0 j00) {
        return H0.Companion.create(arr_b, j00);
    }

    public abstract n source();

    public final String string() {
        String s;
        Charset charset0;
        n n0 = this.source();
        try {
            j0 j00 = this.contentType();
            if(j00 == null) {
                charset0 = kotlin.text.e.UTF_8;
            }
            else {
                charset0 = j00.charset(kotlin.text.e.UTF_8);
                if(charset0 == null) {
                    charset0 = kotlin.text.e.UTF_8;
                }
            }
            s = n0.readString(Zd.c.readBomAsCharset(n0, charset0));
        }
        catch(Throwable throwable0) {
            c.closeFinally(n0, throwable0);
            throw throwable0;
        }
        c.closeFinally(n0, null);
        return s;
    }
}

