package me.saket.telephoto.subsamplingimage;

import kotlin.jvm.internal.A;

public final class b {
    public final String a;

    public b(String s) {
        super();
        this.a = s;
    }

    public static final b box-impl(String s) {
        return new b(s);
    }

    public static String constructor-impl(String s) {
        A.checkNotNullParameter(s, "path");
        return s;
    }

    @Override
    public boolean equals(Object object0) {
        return b.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(String s, Object object0) {
        return object0 instanceof b ? A.areEqual(s, ((b)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(String s, String s1) {
        return A.areEqual(s, s1);
    }

    public final String getPath() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return b.hashCode-impl(this.a);
    }

    public static int hashCode-impl(String s) {
        return s.hashCode();
    }

    @Override
    public String toString() {
        return b.toString-impl(this.a);
    }

    public static String toString-impl(String s) {
        return "AssetPath(path=" + s + ")";
    }

    public final String unbox-impl() {
        return this.a;
    }
}

