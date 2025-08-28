package com.kakao.emoticon.net;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class b {
    public static final a Companion = null;
    public static final int NETWORK_ERROR = -600;
    public final int a;
    public final String b;

    static {
        b.Companion = new a(null);
    }

    public b(int v, String s) {
        A.checkNotNullParameter(s, "message");
        super();
        this.a = v;
        this.b = s;
    }

    public final int getCode() {
        return this.a;
    }

    public final String getMessage() {
        return this.b;
    }

    @Override
    public String toString() {
        return j0.n(2, "status code %d message %s", "java.lang.String.format(format, *args)", new Object[]{this.a, this.b});
    }
}

