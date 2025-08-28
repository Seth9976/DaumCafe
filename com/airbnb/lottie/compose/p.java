package com.airbnb.lottie.compose;

import kotlin.jvm.internal.A;

public final class p implements q {
    public final String a;

    public p(String s) {
        super();
        this.a = s;
    }

    public static final p box-impl(String s) {
        return new p(s);
    }

    public static String constructor-impl(String s) {
        A.checkNotNullParameter(s, "url");
        return s;
    }

    @Override
    public boolean equals(Object object0) {
        return p.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(String s, Object object0) {
        return object0 instanceof p ? A.areEqual(s, ((p)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(String s, String s1) {
        return A.areEqual(s, s1);
    }

    public final String getUrl() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return p.hashCode-impl(this.a);
    }

    public static int hashCode-impl(String s) {
        return s.hashCode();
    }

    @Override
    public String toString() {
        return p.toString-impl(this.a);
    }

    public static String toString-impl(String s) {
        return "Url(url=" + s + ")";
    }

    public final String unbox-impl() {
        return this.a;
    }
}

