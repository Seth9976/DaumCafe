package l6;

import Y5.e;
import java.io.OutputStream;
import k6.z;

public final class d {
    public final b a;
    public static final d b;

    static {
        d.b = new c().build();
    }

    public d(b b0) {
        super();
        this.a = b0;
    }

    public static d getDefaultInstance() {
        return d.b;
    }

    public b getMessagingClientEvent() {
        return this.a == null ? b.getDefaultInstance() : this.a;
    }

    @e(tag = 1)
    public b getMessagingClientEventInternal() {
        return this.a;
    }

    public static c newBuilder() {
        return new c();
    }

    public byte[] toByteArray() {
        return z.encode(this);
    }

    public void writeTo(OutputStream outputStream0) {
        z.encode(this, outputStream0);
    }
}

