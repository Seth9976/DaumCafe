package com.kakao.adfit.q;

import android.os.SystemClock;
import com.kakao.adfit.common.volley.AuthFailureError;
import com.kakao.adfit.common.volley.ClientError;
import com.kakao.adfit.common.volley.NetworkError;
import com.kakao.adfit.common.volley.NoConnectionError;
import com.kakao.adfit.common.volley.ServerError;
import com.kakao.adfit.common.volley.TimeoutError;
import com.kakao.adfit.common.volley.VolleyError;
import com.kakao.adfit.common.volley.e;
import com.kakao.adfit.common.volley.h;
import com.kakao.adfit.p.d;
import com.kakao.adfit.p.g;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.List;

abstract class k {
    static abstract class a {
    }

    static class b {
        private final String a;
        private final VolleyError b;

        private b(String s, VolleyError volleyError0) {
            super();
            this.a = s;
            this.b = volleyError0;
        }

        public b(String s, VolleyError volleyError0, a k$a0) {
            this(s, volleyError0);
        }

        public static VolleyError a(b k$b0) {
            return k$b0.b;
        }

        public static String b(b k$b0) {
            return k$b0.a;
        }
    }

    public static d a(e e0, long v, List list0) {
        com.kakao.adfit.common.volley.a.a a$a0 = e0.d();
        if(a$a0 == null) {
            return new d(304, null, true, v, list0);
        }
        List list1 = com.kakao.adfit.q.e.a(list0, a$a0);
        return new d(304, a$a0.a, true, v, list1);
    }

    public static b a(e e0, IOException iOException0, long v, f f0, byte[] arr_b) {
        if(iOException0 instanceof SocketTimeoutException) {
            return new b("socket", new TimeoutError(), null);
        }
        if(iOException0 instanceof MalformedURLException) {
            throw new RuntimeException("Bad URL " + e0.q(), iOException0);
        }
        if(f0 != null) {
            int v1 = f0.d();
            h.c("Unexpected response code %d for %s", new Object[]{v1, e0.q()});
            if(arr_b != null) {
                List list0 = f0.c();
                d d0 = new d(v1, arr_b, false, SystemClock.elapsedRealtime() - v, list0);
                if(v1 != 401 && v1 != 403) {
                    if(v1 >= 400 && v1 <= 0x1F3) {
                        throw new ClientError(d0);
                    }
                    if(v1 < 500 || v1 > 599 || !e0.x()) {
                        throw new ServerError(d0);
                    }
                    return new b("server", new ServerError(d0), null);
                }
                return new b("auth", new AuthFailureError(d0), null);
            }
            return new b("network", new NetworkError(), null);
        }
        if(!e0.w()) {
            throw new NoConnectionError(iOException0);
        }
        return new b("connection", new NoConnectionError(), null);
    }

    public static void a(long v, e e0, byte[] arr_b, int v1) {
        if(h.b || v > 3000L) {
            Long long0 = v;
            Integer integer0 = arr_b == null ? "null" : ((int)arr_b.length);
            h.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", new Object[]{e0, long0, integer0, v1, e0.n().b()});
        }
    }

    public static void a(e e0, b k$b0) {
        g g0 = e0.n();
        int v = e0.o();
        try {
            g0.a(b.a(k$b0));
        }
        catch(VolleyError volleyError0) {
            e0.a(b.b(k$b0) + "-timeout-giveup [timeout=" + v + "]");
            throw volleyError0;
        }
        e0.a(b.b(k$b0) + "-retry [timeout=" + v + "]");
    }

    public static byte[] a(InputStream inputStream0, int v, c c0) {
        byte[] arr_b1;
        byte[] arr_b;
        l l0 = new l(c0, v);
        try {
            arr_b = null;
            arr_b = c0.a(0x400);
            int v1;
            while((v1 = inputStream0.read(arr_b)) != -1) {
                l0.write(arr_b, 0, v1);
            }
            arr_b1 = l0.toByteArray();
        }
        catch(Throwable throwable0) {
            if(inputStream0 != null) {
                try {
                    inputStream0.close();
                }
                catch(IOException unused_ex) {
                    h.d("Error occurred when closing InputStream", new Object[0]);
                }
            }
            c0.a(arr_b);
            l0.close();
            throw throwable0;
        }
        try {
            inputStream0.close();
        }
        catch(IOException unused_ex) {
            h.d("Error occurred when closing InputStream", new Object[0]);
        }
        c0.a(arr_b);
        l0.close();
        return arr_b1;
    }
}

