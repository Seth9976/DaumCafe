package retrofit2;

import java.util.Objects;
import okhttp3.C0;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.Protocol;
import okhttp3.Z;
import okhttp3.v0;

public final class d0 {
    public final D0 a;
    public final Object b;
    public final H0 c;

    public d0(D0 d00, Object object0, H0 h00) {
        super();
        this.a = d00;
        this.b = object0;
        this.c = h00;
    }

    public Object body() {
        return this.b;
    }

    public int code() {
        return this.a.code();
    }

    public static d0 error(int v, H0 h00) {
        Objects.requireNonNull(h00, "body == null");
        if(v < 400) {
            throw new IllegalArgumentException("code < 400: " + v);
        }
        return d0.error(h00, new C0().body(new G(h00.contentType(), h00.contentLength())).code(v).message("Response.error()").protocol(Protocol.HTTP_1_1).request(new v0().url("http://localhost/").build()).build());
    }

    public static d0 error(H0 h00, D0 d00) {
        Objects.requireNonNull(h00, "body == null");
        Objects.requireNonNull(d00, "rawResponse == null");
        if(d00.isSuccessful()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new d0(d00, null, h00);
    }

    public H0 errorBody() {
        return this.c;
    }

    public Z headers() {
        return this.a.headers();
    }

    public boolean isSuccessful() {
        return this.a.isSuccessful();
    }

    public String message() {
        return this.a.message();
    }

    public D0 raw() {
        return this.a;
    }

    public static d0 success(int v, Object object0) {
        if(v < 200 || v >= 300) {
            throw new IllegalArgumentException("code < 200 or >= 300: " + v);
        }
        return d0.success(object0, new C0().code(v).message("Response.success()").protocol(Protocol.HTTP_1_1).request(new v0().url("http://localhost/").build()).build());
    }

    public static d0 success(Object object0) {
        return d0.success(object0, new C0().code(200).message("OK").protocol(Protocol.HTTP_1_1).request(new v0().url("http://localhost/").build()).build());
    }

    public static d0 success(Object object0, D0 d00) {
        Objects.requireNonNull(d00, "rawResponse == null");
        if(!d00.isSuccessful()) {
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        return new d0(d00, object0, null);
    }

    public static d0 success(Object object0, Z z0) {
        Objects.requireNonNull(z0, "headers == null");
        return d0.success(object0, new C0().code(200).message("OK").protocol(Protocol.HTTP_1_1).headers(z0).request(new v0().url("http://localhost/").build()).build());
    }

    @Override
    public String toString() {
        return this.a.toString();
    }
}

