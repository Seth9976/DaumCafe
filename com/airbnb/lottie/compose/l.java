package com.airbnb.lottie.compose;

import android.net.Uri;
import kotlin.jvm.internal.A;

public final class l implements q {
    public final Uri a;

    public l(Uri uri0) {
        super();
        this.a = uri0;
    }

    public static final l box-impl(Uri uri0) {
        return new l(uri0);
    }

    public static Uri constructor-impl(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        return uri0;
    }

    @Override
    public boolean equals(Object object0) {
        return l.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(Uri uri0, Object object0) {
        return object0 instanceof l ? A.areEqual(uri0, ((l)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(Uri uri0, Uri uri1) {
        return A.areEqual(uri0, uri1);
    }

    public final Uri getUri() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return l.hashCode-impl(this.a);
    }

    public static int hashCode-impl(Uri uri0) {
        return uri0.hashCode();
    }

    @Override
    public String toString() {
        return "ContentProvider(uri=" + this.a + ")";
    }

    public static String toString-impl(Uri uri0) [...] // Inlined contents

    public final Uri unbox-impl() {
        return this.a;
    }
}

