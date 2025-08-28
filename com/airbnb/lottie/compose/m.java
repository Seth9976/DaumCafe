package com.airbnb.lottie.compose;

import kotlin.jvm.internal.A;

public final class m implements q {
    public final String a;

    public m(String s) {
        super();
        this.a = s;
    }

    public static final m box-impl(String s) {
        return new m(s);
    }

    public static String constructor-impl(String s) {
        A.checkNotNullParameter(s, "fileName");
        return s;
    }

    @Override
    public boolean equals(Object object0) {
        return m.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(String s, Object object0) {
        return object0 instanceof m ? A.areEqual(s, ((m)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(String s, String s1) {
        return A.areEqual(s, s1);
    }

    public final String getFileName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return m.hashCode-impl(this.a);
    }

    public static int hashCode-impl(String s) {
        return s.hashCode();
    }

    @Override
    public String toString() {
        return m.toString-impl(this.a);
    }

    public static String toString-impl(String s) {
        return "File(fileName=" + s + ")";
    }

    public final String unbox-impl() {
        return this.a;
    }
}

