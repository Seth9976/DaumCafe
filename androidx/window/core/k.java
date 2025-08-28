package androidx.window.core;

import B.e;
import java.math.BigInteger;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlin.text.T;

public final class k implements Comparable {
    public static final j Companion;
    public final int b;
    public final int c;
    public final int d;
    public final String e;
    public final l f;
    public static final k g;
    public static final k h;
    public static final k i;
    public static final k j;

    static {
        k.Companion = new j(null);
        k.g = new k(0, 0, 0, "");
        k.h = new k(0, 1, 0, "");
        k k0 = new k(1, 0, 0, "");
        k.i = k0;
        k.j = k0;
    }

    public k(int v, int v1, int v2, String s) {
        super();
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = s;
        this.f = n.lazy(new Version.bigInteger.2(this));
    }

    public k(int v, int v1, int v2, String s, s s1) {
        this(v, v1, v2, s);
    }

    public static final k access$getCURRENT$cp() {
        return k.j;
    }

    public static final k access$getUNKNOWN$cp() {
        return k.g;
    }

    public static final k access$getVERSION_0_1$cp() {
        return k.h;
    }

    public static final k access$getVERSION_1_0$cp() {
        return k.i;
    }

    public int compareTo(k k0) {
        A.checkNotNullParameter(k0, "other");
        Object object0 = this.f.getValue();
        A.checkNotNullExpressionValue(object0, "<get-bigInteger>(...)");
        Object object1 = k0.f.getValue();
        A.checkNotNullExpressionValue(object1, "<get-bigInteger>(...)");
        return ((BigInteger)object0).compareTo(((BigInteger)object1));
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((k)object0));
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof k ? this.b == ((k)object0).b && this.c == ((k)object0).c && this.d == ((k)object0).d : false;
    }

    public final String getDescription() {
        return this.e;
    }

    public final int getMajor() {
        return this.b;
    }

    public final int getMinor() {
        return this.c;
    }

    public final int getPatch() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return ((this.b + 0x20F) * 0x1F + this.c) * 0x1F + this.d;
    }

    public static final k parse(String s) {
        return k.Companion.parse(s);
    }

    @Override
    public String toString() {
        String s = T.isBlank(this.e) ? "" : "-" + this.e;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.b);
        stringBuilder0.append('.');
        stringBuilder0.append(this.c);
        stringBuilder0.append('.');
        return e.l(this.d, s, stringBuilder0);
    }
}

