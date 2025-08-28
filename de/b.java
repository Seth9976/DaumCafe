package de;

import kotlin.jvm.internal.A;
import okhttp3.X;
import okhttp3.Z;
import okio.n;

public final class b {
    public static final a Companion;
    public final n a;
    public long b;

    static {
        b.Companion = new a(null);
    }

    public b(n n0) {
        A.checkNotNullParameter(n0, "source");
        super();
        this.a = n0;
        this.b = 0x40000L;
    }

    public final n getSource() {
        return this.a;
    }

    public final Z readHeaders() {
        X x0 = new X();
        while(true) {
            String s = this.readLine();
            if(s.length() == 0) {
                break;
            }
            x0.addLenient$okhttp(s);
        }
        return x0.build();
    }

    public final String readLine() {
        String s = this.a.readUtf8LineStrict(this.b);
        this.b -= (long)s.length();
        return s;
    }
}

