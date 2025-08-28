package h4;

import B.e;
import android.net.Uri;
import j4.a;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class k {
    public static final int FLAG_ALLOW_CACHE_FRAGMENTATION = 4;
    public static final int FLAG_ALLOW_GZIP = 1;
    public static final int FLAG_DONT_CACHE_IF_LENGTH_UNKNOWN = 2;
    public static final int HTTP_METHOD_GET = 1;
    public static final int HTTP_METHOD_HEAD = 3;
    public static final int HTTP_METHOD_POST = 2;
    public final long absoluteStreamPosition;
    public final int flags;
    public final byte[] httpBody;
    public final int httpMethod;
    public final Map httpRequestHeaders;
    public final String key;
    public final long length;
    public final long position;
    public final Uri uri;

    public k(Uri uri0) {
        this(uri0, 0);
    }

    public k(Uri uri0, int v) {
        this(uri0, 0L, -1L, null, v);
    }

    public k(Uri uri0, int v, byte[] arr_b, long v1, long v2, long v3, String s, int v4) {
        this(uri0, v, arr_b, v1, v2, v3, s, v4, Collections.emptyMap());
    }

    public k(Uri uri0, int v, byte[] arr_b, long v1, long v2, long v3, String s, int v4, Map map0) {
        super();
        boolean z = false;
        a.checkArgument(Long.compare(v1, 0L) >= 0);
        a.checkArgument(v2 >= 0L);
        if(v3 > 0L || v3 == -1L) {
            z = true;
        }
        a.checkArgument(z);
        this.uri = uri0;
        this.httpMethod = v;
        if(arr_b == null || arr_b.length == 0) {
            arr_b = null;
        }
        this.httpBody = arr_b;
        this.absoluteStreamPosition = v1;
        this.position = v2;
        this.length = v3;
        this.key = s;
        this.flags = v4;
        this.httpRequestHeaders = Collections.unmodifiableMap(new HashMap(map0));
    }

    public k(Uri uri0, long v, long v1, long v2, String s, int v3) {
        this(uri0, null, v, v1, v2, s, v3);
    }

    public k(Uri uri0, long v, long v1, String s) {
        this(uri0, v, v, v1, s, 0);
    }

    public k(Uri uri0, long v, long v1, String s, int v2) {
        this(uri0, v, v, v1, s, v2);
    }

    public k(Uri uri0, long v, long v1, String s, int v2, Map map0) {
        this(uri0, 1, null, v, v, v1, s, v2, map0);
    }

    public k(Uri uri0, byte[] arr_b, long v, long v1, long v2, String s, int v3) {
        this(uri0, (arr_b == null ? 1 : 2), arr_b, v, v1, v2, s, v3);
    }

    public final String getHttpMethodString() {
        return k.getStringForHttpMethod(this.httpMethod);
    }

    public static String getStringForHttpMethod(int v) {
        switch(v) {
            case 1: {
                return "GET";
            }
            case 2: {
                return "POST";
            }
            case 3: {
                return "HEAD";
            }
            default: {
                throw new AssertionError(v);
            }
        }
    }

    public boolean isFlagSet(int v) {
        return (this.flags & v) == v;
    }

    public k subrange(long v) {
        return this.subrange(v, (this.length == -1L ? -1L : this.length - v));
    }

    public k subrange(long v, long v1) {
        return v != 0L || this.length != v1 ? new k(this.uri, this.httpMethod, this.httpBody, this.absoluteStreamPosition + v, this.position + v, v1, this.key, this.flags, this.httpRequestHeaders) : this;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("DataSpec[");
        stringBuilder0.append(this.getHttpMethodString());
        stringBuilder0.append(" ");
        stringBuilder0.append(this.uri);
        stringBuilder0.append(", ");
        stringBuilder0.append(Arrays.toString(this.httpBody));
        stringBuilder0.append(", ");
        stringBuilder0.append(this.absoluteStreamPosition);
        stringBuilder0.append(", ");
        stringBuilder0.append(this.position);
        stringBuilder0.append(", ");
        stringBuilder0.append(this.length);
        stringBuilder0.append(", ");
        stringBuilder0.append(this.key);
        stringBuilder0.append(", ");
        return e.l(this.flags, "]", stringBuilder0);
    }

    public k withAdditionalHeaders(Map map0) {
        HashMap hashMap0 = new HashMap(this.httpRequestHeaders);
        hashMap0.putAll(map0);
        return new k(this.uri, this.httpMethod, this.httpBody, this.absoluteStreamPosition, this.position, this.length, this.key, this.flags, hashMap0);
    }

    public k withRequestHeaders(Map map0) {
        return new k(this.uri, this.httpMethod, this.httpBody, this.absoluteStreamPosition, this.position, this.length, this.key, this.flags, map0);
    }

    public k withUri(Uri uri0) {
        return new k(uri0, this.httpMethod, this.httpBody, this.absoluteStreamPosition, this.position, this.length, this.key, this.flags, this.httpRequestHeaders);
    }
}

