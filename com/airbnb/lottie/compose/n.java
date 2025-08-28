package com.airbnb.lottie.compose;

import kotlin.jvm.internal.A;

public final class n implements q {
    public final String a;

    public n(String s) {
        super();
        this.a = s;
    }

    public static final n box-impl(String s) {
        return new n(s);
    }

    public static String constructor-impl(String s) {
        A.checkNotNullParameter(s, "jsonString");
        return s;
    }

    @Override
    public boolean equals(Object object0) {
        return n.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(String s, Object object0) {
        return object0 instanceof n ? A.areEqual(s, ((n)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(String s, String s1) {
        return A.areEqual(s, s1);
    }

    public final String getJsonString() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return n.hashCode-impl(this.a);
    }

    public static int hashCode-impl(String s) {
        return s.hashCode();
    }

    @Override
    public String toString() {
        return n.toString-impl(this.a);
    }

    public static String toString-impl(String s) {
        return "JsonString(jsonString=" + s + ")";
    }

    public final String unbox-impl() {
        return this.a;
    }
}

