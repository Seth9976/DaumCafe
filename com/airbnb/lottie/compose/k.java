package com.airbnb.lottie.compose;

import kotlin.jvm.internal.A;

public final class k implements q {
    public final String a;

    public k(String s) {
        super();
        this.a = s;
    }

    public static final k box-impl(String s) {
        return new k(s);
    }

    public static String constructor-impl(String s) {
        A.checkNotNullParameter(s, "assetName");
        return s;
    }

    @Override
    public boolean equals(Object object0) {
        return k.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(String s, Object object0) {
        return object0 instanceof k ? A.areEqual(s, ((k)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(String s, String s1) {
        return A.areEqual(s, s1);
    }

    public final String getAssetName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return k.hashCode-impl(this.a);
    }

    public static int hashCode-impl(String s) {
        return s.hashCode();
    }

    @Override
    public String toString() {
        return k.toString-impl(this.a);
    }

    public static String toString-impl(String s) {
        return "Asset(assetName=" + s + ")";
    }

    public final String unbox-impl() {
        return this.a;
    }
}

