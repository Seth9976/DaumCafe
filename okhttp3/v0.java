package okhttp3;

import Zd.c;
import ce.h;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class v0 {
    public d0 a;
    public String b;
    public X c;
    public B0 d;
    public Map e;

    public v0() {
        super();
        this.e = new LinkedHashMap();
        this.b = "GET";
        this.c = new X();
    }

    public v0(w0 w00) {
        A.checkNotNullParameter(w00, "request");
        super();
        this.e = new LinkedHashMap();
        this.a = w00.url();
        this.b = w00.method();
        this.d = w00.body();
        Map map0 = w00.getTags$okhttp().isEmpty() ? new LinkedHashMap() : G0.toMutableMap(w00.getTags$okhttp());
        this.e = map0;
        this.c = w00.headers().newBuilder();
    }

    public v0 addHeader(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "value");
        this.c.add(s, s1);
        return this;
    }

    public w0 build() {
        d0 d00 = this.a;
        if(d00 == null) {
            throw new IllegalStateException("url == null");
        }
        return new w0(d00, this.b, this.c.build(), this.d, c.toImmutableMap(this.e));
    }

    public v0 cacheControl(p p0) {
        A.checkNotNullParameter(p0, "cacheControl");
        String s = p0.toString();
        return s.length() == 0 ? this.removeHeader("Cache-Control") : this.header("Cache-Control", s);
    }

    public final v0 delete() {
        return v0.delete$default(this, null, 1, null);
    }

    public v0 delete(B0 b00) {
        return this.method("DELETE", b00);
    }

    public static v0 delete$default(v0 v00, B0 b00, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        if((v & 1) != 0) {
            b00 = c.EMPTY_REQUEST;
        }
        return v00.delete(b00);
    }

    public v0 get() {
        return this.method("GET", null);
    }

    public final B0 getBody$okhttp() {
        return this.d;
    }

    public final X getHeaders$okhttp() {
        return this.c;
    }

    public final String getMethod$okhttp() {
        return this.b;
    }

    public final Map getTags$okhttp() {
        return this.e;
    }

    public final d0 getUrl$okhttp() {
        return this.a;
    }

    public v0 head() {
        return this.method("HEAD", null);
    }

    public v0 header(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "value");
        this.c.set(s, s1);
        return this;
    }

    public v0 headers(Z z0) {
        A.checkNotNullParameter(z0, "headers");
        this.c = z0.newBuilder();
        return this;
    }

    public v0 method(String s, B0 b00) {
        A.checkNotNullParameter(s, "method");
        if(s.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true");
        }
        if(b00 == null) {
            if(h.requiresRequestBody(s)) {
                throw new IllegalArgumentException(("method " + s + " must have a request body.").toString());
            }
        }
        else if(!h.permitsRequestBody(s)) {
            throw new IllegalArgumentException(("method " + s + " must not have a request body.").toString());
        }
        this.b = s;
        this.d = b00;
        return this;
    }

    public v0 patch(B0 b00) {
        A.checkNotNullParameter(b00, "body");
        return this.method("PATCH", b00);
    }

    public v0 post(B0 b00) {
        A.checkNotNullParameter(b00, "body");
        return this.method("POST", b00);
    }

    public v0 put(B0 b00) {
        A.checkNotNullParameter(b00, "body");
        return this.method("PUT", b00);
    }

    public v0 removeHeader(String s) {
        A.checkNotNullParameter(s, "name");
        this.c.removeAll(s);
        return this;
    }

    public final void setBody$okhttp(B0 b00) {
        this.d = b00;
    }

    public final void setHeaders$okhttp(X x0) {
        A.checkNotNullParameter(x0, "<set-?>");
        this.c = x0;
    }

    public final void setMethod$okhttp(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.b = s;
    }

    public final void setTags$okhttp(Map map0) {
        A.checkNotNullParameter(map0, "<set-?>");
        this.e = map0;
    }

    public final void setUrl$okhttp(d0 d00) {
        this.a = d00;
    }

    public v0 tag(Class class0, Object object0) {
        A.checkNotNullParameter(class0, "type");
        if(object0 == null) {
            this.e.remove(class0);
            return this;
        }
        if(this.e.isEmpty()) {
            this.e = new LinkedHashMap();
        }
        Map map0 = this.e;
        Object object1 = class0.cast(object0);
        A.checkNotNull(object1);
        map0.put(class0, object1);
        return this;
    }

    public v0 tag(Object object0) {
        return this.tag(Object.class, object0);
    }

    public v0 url(String s) {
        A.checkNotNullParameter(s, "url");
        if(N.startsWith(s, "ws:", true)) {
            String s1 = s.substring(3);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String).substring(startIndex)");
            return this.url(d0.Companion.get("http:" + s1));
        }
        if(N.startsWith(s, "wss:", true)) {
            String s2 = s.substring(4);
            A.checkNotNullExpressionValue(s2, "this as java.lang.String).substring(startIndex)");
            s = "https:" + s2;
        }
        return this.url(d0.Companion.get(s));
    }

    public v0 url(URL uRL0) {
        A.checkNotNullParameter(uRL0, "url");
        String s = uRL0.toString();
        A.checkNotNullExpressionValue(s, "url.toString()");
        return this.url(d0.Companion.get(s));
    }

    public v0 url(d0 d00) {
        A.checkNotNullParameter(d00, "url");
        this.a = d00;
        return this;
    }
}

