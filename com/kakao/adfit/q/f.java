package com.kakao.adfit.q;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

public final class f {
    private final int a;
    private final List b;
    private final int c;
    private final InputStream d;
    private final byte[] e;

    public f(int v, List list0) {
        this(v, list0, -1, null);
    }

    public f(int v, List list0, int v1, InputStream inputStream0) {
        super();
        this.a = v;
        this.b = list0;
        this.c = v1;
        this.d = inputStream0;
        this.e = null;
    }

    public final InputStream a() {
        InputStream inputStream0 = this.d;
        if(inputStream0 != null) {
            return inputStream0;
        }
        return this.e != null ? new ByteArrayInputStream(this.e) : null;
    }

    public final int b() {
        return this.c;
    }

    public final List c() {
        return Collections.unmodifiableList(this.b);
    }

    public final int d() {
        return this.a;
    }
}

