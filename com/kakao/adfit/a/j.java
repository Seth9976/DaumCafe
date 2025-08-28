package com.kakao.adfit.a;

import java.util.List;
import kotlin.jvm.internal.A;

public final class j {
    private final String a;
    private final String b;
    private final List c;
    private final n d;
    private final boolean e;

    public j(String s, String s1, List list0, n n0, boolean z) {
        A.checkNotNullParameter(s, "string");
        A.checkNotNullParameter(s1, "id");
        A.checkNotNullParameter(list0, "ads");
        super();
        this.a = s;
        this.b = s1;
        this.c = list0;
        this.d = n0;
        this.e = z;
    }

    public final List a() {
        return this.c;
    }

    public final boolean b() {
        return this.e;
    }

    public final String c() {
        return this.b;
    }

    public final n d() {
        return this.d;
    }

    public final String e() {
        return this.a;
    }
}

