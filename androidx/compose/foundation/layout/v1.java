package androidx.compose.foundation.layout;

import kotlin.jvm.internal.A;

public final class v1 {
    public static final u1 Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int k;
    public static final int l;
    public static final int m;

    static {
        v1.Companion = new u1(null);
        v1.b = 8;
        v1.c = 4;
        v1.d = 2;
        v1.e = 1;
        v1.f = 9;
        v1.g = 6;
        v1.h = 16;
        v1.i = 0x20;
        v1.j = 10;
        v1.k = 5;
        v1.l = 15;
        v1.m = 0x30;
    }

    public v1(int v) {
        super();
        this.a = v;
    }

    public static final void a(StringBuilder stringBuilder0, String s) {
        if(stringBuilder0.length() > 0) {
            stringBuilder0.append('+');
        }
        stringBuilder0.append(s);
    }

    public static final int access$getAllowLeftInLtr$cp() {
        return v1.b;
    }

    public static final int access$getAllowLeftInRtl$cp() {
        return v1.d;
    }

    public static final int access$getAllowRightInLtr$cp() {
        return v1.c;
    }

    public static final int access$getAllowRightInRtl$cp() {
        return v1.e;
    }

    public static final int access$getBottom$cp() {
        return v1.i;
    }

    public static final int access$getEnd$cp() {
        return v1.g;
    }

    public static final int access$getHorizontal$cp() {
        return v1.l;
    }

    public static final int access$getLeft$cp() {
        return v1.j;
    }

    public static final int access$getRight$cp() {
        return v1.k;
    }

    public static final int access$getStart$cp() {
        return v1.f;
    }

    public static final int access$getTop$cp() {
        return v1.h;
    }

    public static final int access$getVertical$cp() {
        return v1.m;
    }

    public static final v1 box-impl(int v) {
        return new v1(v);
    }

    @Override
    public boolean equals(Object object0) {
        return v1.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof v1 ? v == ((v1)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public static final boolean hasAny-bkgdKaI$foundation_layout_release(int v, int v1) {
        return (v & v1) != 0;
    }

    @Override
    public int hashCode() {
        return v1.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    public static final int plus-gK_yJZ4(int v, int v1) [...] // Inlined contents

    @Override
    public String toString() {
        return v1.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        StringBuilder stringBuilder0 = new StringBuilder("WindowInsetsSides(");
        StringBuilder stringBuilder1 = new StringBuilder();
        if((v & v1.f) == v1.f) {
            v1.a(stringBuilder1, "Start");
        }
        if((v & v1.j) == v1.j) {
            v1.a(stringBuilder1, "Left");
        }
        if((v & v1.h) == v1.h) {
            v1.a(stringBuilder1, "Top");
        }
        if((v & v1.g) == v1.g) {
            v1.a(stringBuilder1, "End");
        }
        if((v & v1.k) == v1.k) {
            v1.a(stringBuilder1, "Right");
        }
        if((v & v1.i) == v1.i) {
            v1.a(stringBuilder1, "Bottom");
        }
        String s = stringBuilder1.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        stringBuilder0.append(s);
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }

    public final int unbox-impl() {
        return this.a;
    }
}

