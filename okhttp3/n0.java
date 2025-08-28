package okhttp3;

import kotlin.f;
import kotlin.jvm.internal.s;

public final class n0 {
    public static final m0 Companion;
    public final Z a;
    public final B0 b;

    @f
    public final B0 -deprecated_body() {
        return this.b;
    }

    @f
    public final Z -deprecated_headers() {
        return this.a;
    }

    static {
        n0.Companion = new m0(null);
    }

    public n0(Z z0, B0 b00, s s0) {
        super();
        this.a = z0;
        this.b = b00;
    }

    public final B0 body() {
        return this.b;
    }

    public static final n0 create(B0 b00) {
        return n0.Companion.create(b00);
    }

    public static final n0 create(Z z0, B0 b00) {
        return n0.Companion.create(z0, b00);
    }

    public static final n0 createFormData(String s, String s1) {
        return n0.Companion.createFormData(s, s1);
    }

    public static final n0 createFormData(String s, String s1, B0 b00) {
        return n0.Companion.createFormData(s, s1, b00);
    }

    public final Z headers() {
        return this.a;
    }
}

