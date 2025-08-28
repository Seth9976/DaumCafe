package com.google.firebase.sessions;

import U7.a;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.s;
import kotlin.text.N;

public final class SessionGenerator {
    public static final H Companion;
    public final W a;
    public final a b;
    public final String c;
    public int d;
    public B e;

    static {
        SessionGenerator.Companion = new H(null);
    }

    public SessionGenerator(W w0, a a0) {
        A.checkNotNullParameter(w0, "timeProvider");
        A.checkNotNullParameter(a0, "uuidGenerator");
        super();
        this.a = w0;
        this.b = a0;
        this.c = this.a();
        this.d = -1;
    }

    public SessionGenerator(W w0, a a0, int v, s s0) {
        if((v & 2) != 0) {
            a0 = com.google.firebase.sessions.SessionGenerator.1.INSTANCE;
        }
        this(w0, a0);

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 0x30)
        final class com.google.firebase.sessions.SessionGenerator.1 extends FunctionReferenceImpl implements a {
            public static final com.google.firebase.sessions.SessionGenerator.1 INSTANCE;

            static {
                com.google.firebase.sessions.SessionGenerator.1.INSTANCE = new com.google.firebase.sessions.SessionGenerator.1();
            }

            public com.google.firebase.sessions.SessionGenerator.1() {
                super(0, UUID.class, "randomUUID", "randomUUID()Ljava/util/UUID;", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final UUID invoke() {
                return UUID.randomUUID();
            }
        }

    }

    public final String a() {
        String s = ((UUID)this.b.invoke()).toString();
        A.checkNotNullExpressionValue(s, "uuidGenerator().toString()");
        String s1 = N.replace$default(s, "-", "", false, 4, null).toLowerCase(Locale.ROOT);
        A.checkNotNullExpressionValue(s1, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return s1;
    }

    public final B generateNewSession() {
        int v = this.d + 1;
        this.d = v;
        this.e = new B((v == 0 ? this.c : this.a()), this.c, this.d, ((X)this.a).currentTimeUs());
        return this.getCurrentSession();
    }

    public final B getCurrentSession() {
        B b0 = this.e;
        if(b0 != null) {
            return b0;
        }
        A.throwUninitializedPropertyAccessException("currentSession");
        return null;
    }

    public final boolean getHasGenerateSession() {
        return this.e != null;
    }
}

