package com.kakao.adfit.q;

import com.kakao.adfit.common.volley.e;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

public class g extends a {
    static class com.kakao.adfit.q.g.a extends FilterInputStream {
        private final HttpURLConnection a;

        public com.kakao.adfit.q.g.a(HttpURLConnection httpURLConnection0) {
            super(g.b(httpURLConnection0));
            this.a = httpURLConnection0;
        }

        @Override
        public void close() {
            super.close();
            this.a.disconnect();
        }
    }

    public interface b {
    }

    private final SSLSocketFactory a;

    public g() {
        this(null);
    }

    public g(b g$b0) {
        this(g$b0, null);
    }

    public g(b g$b0, SSLSocketFactory sSLSocketFactory0) {
        super();
        this.a = sSLSocketFactory0;
    }

    private HttpURLConnection a(URL uRL0, e e0) {
        HttpURLConnection httpURLConnection0 = this.a(uRL0);
        int v = e0.o();
        httpURLConnection0.setConnectTimeout(v);
        httpURLConnection0.setReadTimeout(v);
        httpURLConnection0.setUseCaches(false);
        httpURLConnection0.setDoInput(true);
        if("https".equals(uRL0.getProtocol())) {
            SSLSocketFactory sSLSocketFactory0 = this.a;
            if(sSLSocketFactory0 != null) {
                ((HttpsURLConnection)httpURLConnection0).setSSLSocketFactory(sSLSocketFactory0);
            }
        }
        return httpURLConnection0;
    }

    public static List a(Map map0) {
        List list0 = new ArrayList(map0.size());
        for(Object object0: map0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(map$Entry0.getKey() != null) {
                for(Object object1: ((List)map$Entry0.getValue())) {
                    ((ArrayList)list0).add(new com.kakao.adfit.p.b(((String)map$Entry0.getKey()), ((String)object1)));
                }
            }
        }
        return list0;
    }

    private void a(HttpURLConnection httpURLConnection0, e e0) {
        byte[] arr_b = e0.b();
        if(arr_b != null) {
            this.a(httpURLConnection0, e0, arr_b);
        }
    }

    private void a(HttpURLConnection httpURLConnection0, e e0, byte[] arr_b) {
        httpURLConnection0.setDoOutput(true);
        if(!httpURLConnection0.getRequestProperties().containsKey("Content-Type")) {
            httpURLConnection0.setRequestProperty("Content-Type", e0.c());
        }
        DataOutputStream dataOutputStream0 = new DataOutputStream(this.a(e0, httpURLConnection0, arr_b.length));
        dataOutputStream0.write(arr_b);
        dataOutputStream0.close();
    }

    private static boolean a(int v, int v1) {
        return v != 4 && (100 > v1 || v1 >= 200) && (v1 != 204 && v1 != 304);
    }

    @Override  // com.kakao.adfit.q.a
    public f a(e e0, Map map0) {
        f f0;
        HashMap hashMap0 = new HashMap();
        hashMap0.putAll(map0);
        hashMap0.putAll(e0.f());
        HttpURLConnection httpURLConnection0 = this.a(new URL(e0.q()), e0);
        boolean z = false;
        try {
            for(Object object0: hashMap0.keySet()) {
                httpURLConnection0.setRequestProperty(((String)object0), ((String)hashMap0.get(((String)object0))));
            }
            this.b(httpURLConnection0, e0);
            int v = httpURLConnection0.getResponseCode();
            if(v == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if(g.a(e0.g(), v)) {
                z = true;
                return new f(v, g.a(httpURLConnection0.getHeaderFields()), httpURLConnection0.getContentLength(), this.a(e0, httpURLConnection0));
            }
            f0 = new f(v, g.a(httpURLConnection0.getHeaderFields()));
            goto label_23;
        label_20:
            if(z) {
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            goto label_20;
        }
        httpURLConnection0.disconnect();
        throw throwable0;
    label_23:
        httpURLConnection0.disconnect();
        return f0;
    }

    public InputStream a(e e0, HttpURLConnection httpURLConnection0) {
        return new com.kakao.adfit.q.g.a(httpURLConnection0);
    }

    public OutputStream a(e e0, HttpURLConnection httpURLConnection0, int v) {
        return httpURLConnection0.getOutputStream();
    }

    public HttpURLConnection a(URL uRL0) {
        HttpURLConnection httpURLConnection0 = (HttpURLConnection)uRL0.openConnection();
        httpURLConnection0.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return httpURLConnection0;
    }

    private static InputStream b(HttpURLConnection httpURLConnection0) {
        try {
            return httpURLConnection0.getInputStream();
        }
        catch(IOException unused_ex) {
            return httpURLConnection0.getErrorStream();
        }
    }

    public void b(HttpURLConnection httpURLConnection0, e e0) {
        switch(e0.g()) {
            case -1: {
                byte[] arr_b = e0.j();
                if(arr_b != null) {
                    httpURLConnection0.setRequestMethod("POST");
                    this.a(httpURLConnection0, e0, arr_b);
                }
                return;
            }
            case 0: {
                httpURLConnection0.setRequestMethod("GET");
                return;
            }
            case 1: {
                httpURLConnection0.setRequestMethod("POST");
                this.a(httpURLConnection0, e0);
                return;
            }
            case 2: {
                httpURLConnection0.setRequestMethod("PUT");
                this.a(httpURLConnection0, e0);
                return;
            }
            case 3: {
                httpURLConnection0.setRequestMethod("DELETE");
                return;
            }
            case 4: {
                httpURLConnection0.setRequestMethod("HEAD");
                return;
            }
            case 5: {
                httpURLConnection0.setRequestMethod("OPTIONS");
                return;
            }
            case 6: {
                httpURLConnection0.setRequestMethod("TRACE");
                return;
            }
            case 7: {
                httpURLConnection0.setRequestMethod("PATCH");
                this.a(httpURLConnection0, e0);
                return;
            }
            default: {
                throw new IllegalStateException("Unknown method type.");
            }
        }
    }
}

