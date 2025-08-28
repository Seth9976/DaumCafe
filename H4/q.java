package h4;

import android.net.Uri;
import android.text.TextUtils;
import androidx.compose.animation.j0;
import androidx.glance.session.m;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource.InvalidContentTypeException;
import com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException;
import j4.G;
import j4.Y;
import j4.a;
import j4.v;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

public final class q extends e implements y {
    public static final int DEFAULT_CONNECT_TIMEOUT_MILLIS = 8000;
    public static final int DEFAULT_READ_TIMEOUT_MILLIS = 8000;
    public final boolean e;
    public final int f;
    public final int g;
    public final String h;
    public final x i;
    public final x j;
    public G k;
    public k l;
    public HttpURLConnection m;
    public InputStream n;
    public boolean o;
    public int p;
    public long q;
    public long r;
    public long s;
    public long t;
    public static final Pattern u;
    public static final AtomicReference v;

    static {
        q.u = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
        q.v = new AtomicReference();
    }

    public q(String s) {
        this(s, 8000, 8000);
    }

    public q(String s, int v, int v1) {
        this(s, v, v1, false, null);
    }

    public q(String s, int v, int v1, boolean z, x x0) {
        super(true);
        this.h = a.checkNotEmpty(s);
        this.j = new x();
        this.f = v;
        this.g = v1;
        this.e = z;
        this.i = x0;
    }

    @Deprecated
    public q(String s, G g0) {
        this(s, g0, 8000, 8000);
    }

    @Deprecated
    public q(String s, G g0, int v, int v1) {
        this(s, g0, v, v1, false, null);
    }

    @Deprecated
    public q(String s, G g0, int v, int v1, boolean z, x x0) {
        super(true);
        this.h = a.checkNotEmpty(s);
        this.k = g0;
        this.j = new x();
        this.f = v;
        this.g = v1;
        this.e = z;
        this.i = x0;
    }

    @Override  // h4.y
    public void clearAllRequestProperties() {
        this.j.clear();
    }

    @Override  // h4.y
    public void clearRequestProperty(String s) {
        a.checkNotNull(s);
        this.j.remove(s);
    }

    @Override  // h4.e, h4.y
    public void close() {
        if(this.n != null) {
            try {
                q.i(this.m, (this.r == -1L ? this.r : this.r - this.t));
                try {
                    this.n.close();
                }
                catch(IOException iOException0) {
                    throw new HttpDataSource.HttpDataSourceException(iOException0, this.l, 3);
                }
            }
            catch(Throwable throwable0) {
                this.n = null;
                this.e();
                if(this.o) {
                    this.o = false;
                    this.b();
                }
                throw throwable0;
            }
        }
        this.n = null;
        this.e();
        if(this.o) {
            this.o = false;
            this.b();
        }
    }

    public final void e() {
        HttpURLConnection httpURLConnection0 = this.m;
        if(httpURLConnection0 != null) {
            try {
                httpURLConnection0.disconnect();
            }
            catch(Exception exception0) {
                v.e("DefaultHttpDataSource", "Unexpected error while disconnecting", exception0);
            }
            this.m = null;
        }
    }

    public static URL f(URL uRL0, String s) {
        if(s == null) {
            throw new ProtocolException("Null location redirect");
        }
        URL uRL1 = new URL(uRL0, s);
        String s1 = uRL1.getProtocol();
        if(!"https".equals(s1) && !"http".equals(s1)) {
            throw new ProtocolException("Unsupported protocol redirect: " + s1);
        }
        return uRL1;
    }

    public final HttpURLConnection g(k k0) {
        URL uRL0 = new URL(k0.uri.toString());
        int v = k0.httpMethod;
        byte[] arr_b = k0.httpBody;
        long v1 = k0.position;
        long v2 = k0.length;
        boolean z = k0.isFlagSet(1);
        if(!this.e) {
            return this.h(uRL0, v, arr_b, v1, v2, z, true, k0.httpRequestHeaders);
        }
        int v3 = 0;
        while(v3 <= 20) {
            byte[] arr_b1 = arr_b;
            HttpURLConnection httpURLConnection0 = this.h(uRL0, v, arr_b, v1, v2, z, false, k0.httpRequestHeaders);
            int v4 = httpURLConnection0.getResponseCode();
            String s = httpURLConnection0.getHeaderField("Location");
            if((v == 1 || v == 3) && (v4 == 300 || v4 == 301 || v4 == 302 || v4 == 303 || v4 == 307 || v4 == 308)) {
                httpURLConnection0.disconnect();
                uRL0 = q.f(uRL0, s);
            }
            else {
                if(v == 2 && (v4 == 300 || v4 == 301 || v4 == 302 || v4 == 303)) {
                    httpURLConnection0.disconnect();
                    uRL0 = q.f(uRL0, s);
                    arr_b1 = null;
                    v = 1;
                    goto label_24;
                }
                return httpURLConnection0;
            }
        label_24:
            ++v3;
            arr_b = arr_b1;
        }
        throw new NoRouteToHostException("Too many redirects: " + (v3 + 1));
    }

    @Override  // h4.y
    public int getResponseCode() {
        if(this.m != null) {
            return this.p > 0 ? this.p : -1;
        }
        return -1;
    }

    @Override  // h4.e, h4.y
    public Map getResponseHeaders() {
        return this.m == null ? Collections.emptyMap() : this.m.getHeaderFields();
    }

    @Override  // h4.e, h4.y
    public Uri getUri() {
        return this.m == null ? null : Uri.parse(this.m.getURL().toString());
    }

    public final HttpURLConnection h(URL uRL0, int v, byte[] arr_b, long v1, long v2, boolean z, boolean z1, Map map0) {
        HttpURLConnection httpURLConnection0 = (HttpURLConnection)uRL0.openConnection();
        httpURLConnection0.setConnectTimeout(this.f);
        httpURLConnection0.setReadTimeout(this.g);
        HashMap hashMap0 = new HashMap();
        x x0 = this.i;
        if(x0 != null) {
            hashMap0.putAll(x0.getSnapshot());
        }
        hashMap0.putAll(this.j.getSnapshot());
        hashMap0.putAll(map0);
        for(Object object0: hashMap0.entrySet()) {
            httpURLConnection0.setRequestProperty(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue()));
        }
        if(Long.compare(v1, 0L) != 0 || v2 != -1L) {
            String s = androidx.compose.ui.contentcapture.a.j(v1, "bytes=", "-");
            if(v2 != -1L) {
                StringBuilder stringBuilder0 = j0.s(s);
                stringBuilder0.append(v1 + v2 - 1L);
                s = stringBuilder0.toString();
            }
            httpURLConnection0.setRequestProperty("Range", s);
        }
        httpURLConnection0.setRequestProperty("User-Agent", this.h);
        httpURLConnection0.setRequestProperty("Accept-Encoding", (z ? "gzip" : "identity"));
        httpURLConnection0.setInstanceFollowRedirects(z1);
        httpURLConnection0.setDoOutput(arr_b != null);
        httpURLConnection0.setRequestMethod(k.getStringForHttpMethod(v));
        if(arr_b != null) {
            httpURLConnection0.setFixedLengthStreamingMode(arr_b.length);
            httpURLConnection0.connect();
            OutputStream outputStream0 = httpURLConnection0.getOutputStream();
            outputStream0.write(arr_b);
            outputStream0.close();
            return httpURLConnection0;
        }
        httpURLConnection0.connect();
        return httpURLConnection0;
    }

    public static void i(HttpURLConnection httpURLConnection0, long v) {
        if(Y.SDK_INT != 19 && Y.SDK_INT != 20) {
            return;
        }
        try {
            InputStream inputStream0 = httpURLConnection0.getInputStream();
            if(v == -1L) {
                if(inputStream0.read() == -1) {
                    return;
                }
            }
            else if(v <= 0x800L) {
                return;
            }
            String s = inputStream0.getClass().getName();
            if("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(s) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(s)) {
                Method method0 = inputStream0.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", null);
                method0.setAccessible(true);
                method0.invoke(inputStream0, null);
            }
        }
        catch(Exception unused_ex) {
        }
    }

    public final void j() {
        if(this.s == this.q) {
            return;
        }
        AtomicReference atomicReference0 = q.v;
        byte[] arr_b = (byte[])atomicReference0.getAndSet(null);
        if(arr_b == null) {
            arr_b = new byte[0x1000];
        }
        while(true) {
            long v = this.s;
            long v1 = this.q;
            if(v == v1) {
                atomicReference0.set(arr_b);
                return;
            }
            int v2 = this.n.read(arr_b, 0, ((int)Math.min(v1 - v, arr_b.length)));
            if(Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if(v2 == -1) {
                break;
            }
            this.s += (long)v2;
            this.a(v2);
        }
        throw new EOFException();
    }

    @Override  // h4.e, h4.y
    public long open(k k0) {
        long v2;
        long v;
        String s;
        HttpURLConnection httpURLConnection0;
        this.l = k0;
        this.t = 0L;
        this.s = 0L;
        this.c(k0);
        try {
            httpURLConnection0 = this.g(k0);
            this.m = httpURLConnection0;
        }
        catch(IOException iOException0) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect", iOException0, k0, 1);
        }
        try {
            this.p = httpURLConnection0.getResponseCode();
            s = this.m.getResponseMessage();
        }
        catch(IOException iOException1) {
            this.e();
            throw new HttpDataSource.HttpDataSourceException("Unable to connect", iOException1, k0, 1);
        }
        if(this.p >= 200 && this.p <= 299) {
            String s1 = this.m.getContentType();
            if(this.k != null && !((m)this.k).evaluate(s1)) {
                this.e();
                throw new HttpDataSource.InvalidContentTypeException(s1, k0);
            }
            if(this.p == 200) {
                v = k0.position;
                if(v == 0L) {
                    v = 0L;
                }
            }
            else {
                v = 0L;
            }
            this.q = v;
            boolean z = "gzip".equalsIgnoreCase(this.m.getHeaderField("Content-Encoding"));
            if(z) {
                this.r = k0.length;
            }
            else {
                long v1 = k0.length;
                if(v1 == -1L) {
                    HttpURLConnection httpURLConnection1 = this.m;
                    String s2 = httpURLConnection1.getHeaderField("Content-Length");
                    if(TextUtils.isEmpty(s2)) {
                        v2 = -1L;
                    }
                    else {
                        try {
                            v2 = Long.parseLong(s2);
                        }
                        catch(NumberFormatException unused_ex) {
                            v.e("DefaultHttpDataSource", "Unexpected Content-Length [" + s2 + "]");
                            v2 = -1L;
                        }
                    }
                    String s3 = httpURLConnection1.getHeaderField("Content-Range");
                    if(!TextUtils.isEmpty(s3)) {
                        Matcher matcher0 = q.u.matcher(s3);
                        if(matcher0.find()) {
                            try {
                                long v3 = Long.parseLong(matcher0.group(2)) - Long.parseLong(matcher0.group(1)) + 1L;
                                if(v2 < 0L) {
                                    v2 = v3;
                                }
                                else if(v2 != v3) {
                                    v.w("DefaultHttpDataSource", "Inconsistent headers [" + s2 + "] [" + s3 + "]");
                                    v2 = Math.max(v2, v3);
                                }
                            }
                            catch(NumberFormatException unused_ex) {
                                v.e("DefaultHttpDataSource", "Unexpected Content-Range [" + s3 + "]");
                            }
                        }
                    }
                    this.r = v2 == -1L ? -1L : v2 - this.q;
                }
                else {
                    this.r = v1;
                }
            }
            try {
                this.n = this.m.getInputStream();
                if(z) {
                    this.n = new GZIPInputStream(this.n);
                }
            }
            catch(IOException iOException2) {
                this.e();
                throw new HttpDataSource.HttpDataSourceException(iOException2, k0, 1);
            }
            this.o = true;
            this.d(k0);
            return this.r;
        }
        Map map0 = this.m.getHeaderFields();
        this.e();
        HttpDataSource.InvalidResponseCodeException httpDataSource$InvalidResponseCodeException0 = new HttpDataSource.InvalidResponseCodeException(this.p, s, map0, k0);
        if(this.p == 0x1A0) {
            httpDataSource$InvalidResponseCodeException0.initCause(new DataSourceException(0));
        }
        throw httpDataSource$InvalidResponseCodeException0;
    }

    @Override  // h4.e, h4.y
    public int read(byte[] arr_b, int v, int v1) {
        try {
            this.j();
            if(v1 == 0) {
                return 0;
            }
            long v2 = this.r;
            if(Long.compare(v2, -1L) != 0) {
                long v3 = v2 - this.t;
                if(v3 == 0L) {
                    return -1;
                }
                v1 = (int)Math.min(v1, v3);
            }
            int v4 = this.n.read(arr_b, v, v1);
            if(v4 == -1) {
                if(this.r != -1L) {
                    throw new EOFException();
                }
                return -1;
            }
            this.t += (long)v4;
            this.a(v4);
            return v4;
        }
        catch(IOException iOException0) {
            throw new HttpDataSource.HttpDataSourceException(iOException0, this.l, 2);
        }
    }

    public void setContentTypePredicate(G g0) {
        this.k = g0;
    }

    @Override  // h4.y
    public void setRequestProperty(String s, String s1) {
        a.checkNotNull(s);
        a.checkNotNull(s1);
        this.j.set(s, s1);
    }
}

